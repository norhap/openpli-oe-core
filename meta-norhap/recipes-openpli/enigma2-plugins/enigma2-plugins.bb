DESCRIPTION = "Additional plugins for Enigma2"
MAINTAINER = "norhap team <info@openpli.org>"

LICENSE = "Proprietary"
LIC_FILES_CHKSUM = "file://COPYING;md5=8e37f34d0e40d32ea2bc90ee812c9131"

PACKAGES_DYNAMIC = "enigma2-plugin-(?!pli-).*"

# This prevents QA warnings because bitbake cannot see the dependencies
# after parsing the recipe due to the PACKAGES_DYNAMIC stuff. It tells
# the system what to build when installing these into an image.
PACKAGES += "enigma2-plugin-skincomponents-weathercomponent"

RDEPENDS:enigma2-plugin-systemplugins-satipclient = "satipclient"

RRECOMMENDS:enigma2-plugin-systemplugins-blindscan = "virtual/blindscan-dvbs"

PROVIDES += "\
	${@bb.utils.contains("MACHINE_FEATURES", "transcoding","enigma2-plugin-systemplugins-transcodingsetup","",d)} \
	"

inherit gitpkgv python3targetconfig python3native pkgconfig gettext

PV = "z-git${SRCPV}"
PKGV = "z-git${GITPKGV}"

GITHUB_URI ?= "git://github.com"
SRC_URI = "${GITHUB_URI}/norhap/${BPN}.git;protocol=https;branch=python3"

EXTRA_OECONF = " \
	BUILD_SYS=${BUILD_SYS} \
	HOST_SYS=${HOST_SYS} \
	STAGING_INCDIR=${STAGING_INCDIR} \
	STAGING_LIBDIR=${STAGING_LIBDIR} \
	--without-debug \
"

# Main package should be empty
      
# But something makes the packages think they depend on it, so just
# deliver an empty hulk for them.
ALLOW_EMPTY:${PN} = "1"

FILES:enigma2-plugin-extensions-lcd4linux += "${libdir}/enigma2/python/Components/Renderer/PixmapLcd4linux.pyc"	

FILES:enigma2-plugin-skincomponents-weathercomponent += "${libdir}/enigma2/python/Components/WeatherMSN.pyc ${libdir}/enigma2/python/Components/Converter/MSNWeather.pyc ${libdir}/enigma2/python/Components/Sources/MSNWeather.pyc ${libdir}/enigma2/python/Components/Renderer/MSNWeatherPixmap.pyc"

FILES:${PN}-src = "\
  ${libdir}/enigma2/python/Components/WeatherMSN.py \
  ${libdir}/enigma2/python/Components/Converter/MSNWeather.py \
  ${libdir}/enigma2/python/Components/Sources/MSNWeather.py \
  ${libdir}/enigma2/python/Components/Renderer/MSNWeatherPixmap.py \
  "

FILES:enigma2-plugin-extensions-moviecut-src += "${libdir}/enigma2/python/Plugins/Extensions/MovieCut/*.py"

FILES:enigma2-plugin-extensions-lcd4linux-src += "${libdir}/enigma2/python/Components/Renderer/PixmapLcd4linux.py"

FILES:enigma2-plugin-extensions-movietagger += "${sysconfdir}/enigma2/movietags"
CONFFILES:enigma2-plugin-extensions-movietagger += "${sysconfdir}/enigma2/movietags"

FILES:enigma2-plugin-extensions-babelzapper += "${sysconfdir}/babelzapper"

FILES:enigma2-plugin-extensions-netcaster += "${sysconfdir}/NETcaster.conf"
CONFFILES:enigma2-plugin-extensions-netcaster += "${sysconfdir}/NETcaster.conf"

FILES:${PN}-meta = "${datadir}/meta"
PACKAGES += "${PN}-meta ${PN}-build-dependencies"

CFLAGS += "-I${STAGING_INCDIR}/tirpc"
LDFLAGS += "-ltirpc"
CXXFLAGS = " -std=c++11"

inherit autotools-brokensep

DEPENDS = " \
	bluez5 \
	btinit \
	streamripper \
	python3-daap \
	python3-dateutil \
	python3-mutagen \
	python3-pexpect \
	python3-pyopenssl \
	python3-pyusb \
	python3-requests \
	python3-simplejson \
	python3-six-native \
	python3-treq \
	python3-twisted \
	python3-icalendar \
	libcddb \
	dvdbackup \
	libtirpc \
	nmap \
	pydpflib \
	png-util \
	"

python populate_packages:prepend () {
    enigma2_plugindir = bb.data.expand('${libdir}/enigma2/python/Plugins', d)

    do_split_packages(d, enigma2_plugindir, '^(\w+/\w+)/[a-zA-Z0-9_]+.*$', 'enigma2-plugin-%s', '%s', recursive=True, match_path=True, prepend=True)
    do_split_packages(d, enigma2_plugindir, '^(\w+/\w+)/.*\.la$', 'enigma2-plugin-%s-dev', '%s (development)', recursive=True, match_path=True, prepend=True)
    do_split_packages(d, enigma2_plugindir, '^(\w+/\w+)/.*\.a$', 'enigma2-plugin-%s-staticdev', '%s (static development)', recursive=True, match_path=True, prepend=True)
    do_split_packages(d, enigma2_plugindir, '^(\w+/\w+)/.*\.py$', 'enigma2-plugin-%s-src', '%s (source files)', recursive=True, match_path=True, prepend=True)
    do_split_packages(d, enigma2_plugindir, '^(\w+/\w+)/.*\/.*\.po$', 'enigma2-plugin-%s-po', '%s (translations)', recursive=True, match_path=True, prepend=True)

    def getControlLines(mydir, d, package):
        packagename = package[-1]
        import os
        try:
            #ac3lipsync is renamed since 20091121 to audiosync.. but rename in cvs is not possible without lost of revision history..
            #so the foldername is still ac3lipsync
            if packagename == 'audiosync':
                packagename = 'ac3lipsync'
            src = open(mydir + packagename + "/CONTROL/control").read()
        except IOError:
            if 'ac3lipsync' not in packagename:
                bb.warn("CONTROL/control not found for: " + packagename)
            return
        for line in src.split("\n"):
            full_package = package[0] + '-' + package[1] + '-' + package[2] + '-' + package[3]
            if line.startswith('Depends: '):
                # some plugins still reference twisted-* dependencies, these packages are now called python3-twisted-*
                rdepends = []
                for depend in line[9:].split(','):
                    depend = depend.strip()
                    if depend.startswith('twisted-'):
                        rdepends.append(depend.replace('twisted-', 'python3-twisted-'))
                    elif depend == 'python-re' or depend == 'python-lang' or depend == 'python-textutils':
                        pass
                    elif depend.startswith('python-'):
                        rdepends.append(depend.replace('python-', 'python3-'))
                    elif depend.startswith('gst-plugins-'):
                        rdepends.append(depend.replace('gst-plugins-', 'gstreamer1.0-'))
                    elif depend.startswith('enigma2') and not depend.startswith('enigma2-'):
                        pass # Ignore silly depends on enigma2 with all kinds of misspellings
                    else:
                        rdepends.append(depend)
                rdepends = ' '.join(rdepends)
                d.setVar('RDEPENDS:' + full_package, rdepends)
            elif line.startswith('Recommends: '):
                d.setVar('RRECOMMENDS:' + full_package, line[12:])
            elif line.startswith('Description: '):
                d.setVar('DESCRIPTION:' + full_package, line[13:])
            elif line.startswith('Replaces: '):
                d.setVar('RREPLACES:' + full_package, ' '.join(line[10:].split(', ')))
            elif line.startswith('Conflicts: '):
                d.setVar('RCONFLICTS:' + full_package, ' '.join(line[11:].split(', ')))
            elif line.startswith('Maintainer: '):
                d.setVar('MAINTAINER_' + full_package, line[12:])

    mydir = d.getVar('S', True) + "/"
    for package in d.getVar('PACKAGES', d, 1).split():
        parts = package.split('-')
        if parts[-1] in ('plugins', 'meta', 'dependencies', 'src', 'dbg', 'staticdev', 'dev', 'doc', 'locale', 'po', 'transcodingsetup', 'remotecontrolcode', 'recinfobar'):
            continue
        getControlLines(mydir, d, parts)
}


python populate:packages:prepend() {
    enigma2_plugindir = bb.data.expand('${libdir}/enigma2/python/Plugins', d)
    do_split_packages(d, enigma2_plugindir, '^(\w+/\w+)/.*\.la$', 'enigma2-plugin-%s-dev', '%s (development)', recursive=True, match_path=True, prepend=True)
    do_split_packages(d, enigma2_plugindir, '^(\w+/\w+)/.*\.a$', 'enigma2-plugin-%s-staticdev', '%s (static development)', recursive=True, match_path=True, prepend=True)
    do_split_packages(d, enigma2_plugindir, '^(\w+/\w+)/(.*/)?\.debug/.*$', 'enigma2-plugin-%s-dbg', '%s (debug)', recursive=True, match_path=True, prepend=True)
}

# Nothing of this recipe should end up in sysroot, so blank it away.
sysroot_stage_all() {
    :
}

do_package_qa() {
}
