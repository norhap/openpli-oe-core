SUMMARY = "GUI frontend for Open Source Linux based receivers"
DESCRIPTION = "Enigma2 is a framebuffer based frontend for DVB functions on Linux settop boxes"
MAINTAINER = "OpenPLi team <info@openpli.org>"
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://LICENSE;md5=b234ee4d69f5fce4486a80fdaf4a4263"

DEPENDS = " \
	avahi \
	curl \
	freetype \
	gstreamer1.0-plugins-base gstreamer1.0 \	
	gettext-native \
	jpeg \
	libdreamdvd libdvbsi++ fribidi libmad libpng libwebp libsigc++-3 giflib libxml2 \
	openssl libudfread \
	python3-treq python3-twisted python3-wifi \
	python3-pillow \
	swig-native \
	tuxtxt-enigma2 \
	"

# SoftcamSetup, SkinSelector and Systemtime is integrated now
RREPLACES:${PN} = "enigma2-plugin-pli-softcamsetup enigma2-plugin-systemplugins-skinselector enigma2-plugin-systemplugins-systemtime"
RCONFLICTS:${PN} = "enigma2-plugin-pli-softcamsetup enigma2-plugin-systemplugins-skinselector enigma2-plugin-systemplugins-systemtime"

RDEPENDS:${PN}:append:libc-glibc = " glibc-gconv-iso8859-15"

RRECOMMENDS:${PN} = " \
	ofgwrite \
	"

RRECOMMENDS:${PN}:append:libc-glibc = " glibc-gconv-utf-16"

PYTHON_RDEPS = " \
    python3-codecs \
    python3-core \
    python3-crypt \
    python3-fcntl \
    python3-logging \
    python3-mmap \
    python3-netclient \
    python3-netifaces \
    python3-netserver \
    python3-numbers \
    python3-pickle \
    python3-shell \
    python3-threading \
    python3-twisted-core \
    python3-twisted-web \
    python3-xml \
    python3-zopeinterface \
"

GST_BASE_RDEPS = "\
    gstreamer1.0-plugins-base-alsa \
    gstreamer1.0-plugins-base-app \
    gstreamer1.0-plugins-base-audioconvert \
    gstreamer1.0-plugins-base-audioresample \
    gstreamer1.0-plugins-base-audiorate \
    gstreamer1.0-plugins-base-videoconvertscale \
    gstreamer1.0-plugins-base-ogg \
    gstreamer1.0-plugins-base-playback \
    gstreamer1.0-plugins-base-subparse \
    gstreamer1.0-plugins-base-typefindfunctions \
    gstreamer1.0-plugins-base-vorbis \
    gstreamer1.0-plugins-base-rawparse \
"

GST_GOOD_RDEPS = "\
    gstreamer1.0-plugins-good-amrnb \
    gstreamer1.0-plugins-good-amrwbdec \
    gstreamer1.0-plugins-good-apetag \
    gstreamer1.0-plugins-good-audioparsers \
    gstreamer1.0-plugins-good-autodetect \
    gstreamer1.0-plugins-good-avi \
    gstreamer1.0-plugins-good-flac \
    gstreamer1.0-plugins-good-flv \
    gstreamer1.0-plugins-good-icydemux \
    gstreamer1.0-plugins-good-id3demux \
    gstreamer1.0-plugins-good-isomp4 \
    gstreamer1.0-plugins-good-matroska \
    gstreamer1.0-plugins-good-rtp \
    gstreamer1.0-plugins-good-rtpmanager \
    gstreamer1.0-plugins-good-rtsp \
    gstreamer1.0-plugins-good-soup \
    gstreamer1.0-plugins-good-udp \
    gstreamer1.0-plugins-good-wavparse \
    gstreamer1.0-plugins-good-wavpack \
"

GST_BAD_RDEPS = "\
    gstreamer1.0-plugins-bad-dash \
    gstreamer1.0-plugins-bad-mpegpsdemux \
    gstreamer1.0-plugins-bad-mpegtsdemux \
    gstreamer1.0-plugins-bad-rtmp \
    gstreamer1.0-plugins-bad-smoothstreaming \
    gstreamer1.0-plugins-bad-faad \
    gstreamer1.0-plugins-bad-hls \
    gstreamer1.0-plugins-bad-videoparsersbad \
    gstreamer1.0-plugins-bad-autoconvert \
    gstreamer1.0-plugins-bad-subenc \
"

GST_UGLY_RDEPS = "\
    gstreamer1.0-plugins-ugly-asf \
    gstreamer1.0-plugins-ugly-cdio \
    gstreamer1.0-plugins-ugly-dvdsub \
"

RDEPENDS:${PN} = "\
    alsa-conf \
    enigma2-fonts \
    ethtool \
    ${PYTHON_RDEPS} \
    glib-networking \
    gstreamer1.0-plugin-subsink \
    gstreamer1.0-dvbmediasink \
    gstreamer1.0-libav \
    ${GST_BASE_RDEPS} \
    ${GST_GOOD_RDEPS} \
    ${GST_BAD_RDEPS} \
    ${GST_UGLY_RDEPS} \
    libsoup-2.4 \
"

GST_BAD_OPUS = " \
    ${@bb.utils.contains("TARGET_ARCH", "arm", " gstreamer1.0-plugins-base-opus gstreamer1.0-plugins-bad-opusparse", "", d)} \
    ${@bb.utils.contains("TARGET_ARCH", "aarch64", " gstreamer1.0-plugins-base-opus gstreamer1.0-plugins-bad-opusparse", "", d)} \
"

# DVD and iso playback is integrated, we need the libraries
RDEPENDS:${PN} += "libdreamdvd libudfread"
RRECOMMENDS:${PN} += "libdvdcss"

# We depend on the font which we use for TXT subtitles (defined in skin_subtitles.xml)
RDEPENDS:${PN} += "font-valis-enigma"

RDEPENDS:${PN} += "${@bb.utils.contains("MACHINE_FEATURES", "blindscan-dvbc", "virtual-blindscan-dvbc" , "", d)}"

DEMUXTOOL ?= "replex"

DESCRIPTION:append_enigma2-plugin-extensions-cutlisteditor = "enables you to cut your movies."
DESCRIPTION:append_enigma2-plugin-extensions-graphmultiepg = "shows a graphical timeline EPG."
DESCRIPTION:append_enigma2-plugin-extensions-pictureplayer = "displays photos on the TV."
DESCRIPTION:append_enigma2-plugin-systemplugins-positionersetup = "helps you installing a motorized dish."
DESCRIPTION:append_enigma2-plugin-systemplugins-satfinder = "helps you to align your dish."
DESCRIPTION:append_enigma2-plugin-systemplugins-videomode = "selects advanced video modes"
DESCRIPTION:append_enigma2-plugin-systemplugins-wirelesslan = "helps you configuring your wireless lan"
DESCRIPTION:append_enigma2-plugin-systemplugins-networkwizard = "provides easy step by step network configuration"

RDEPENDS:enigma2-plugin-extensions-cutlisteditor = "aio-grab"
RDEPENDS:enigma2-plugin-systemplugins-nfiflash = "python3-twisted-web"
RDEPENDS:enigma2-plugin-systemplugins-softwaremanager = "python3-treq"
RDEPENDS:enigma2-plugin-systemplugins-wirelesslan = "wpa-supplicant wireless-tools python3-wifi"

# Note that these tools lack recipes
# Fake package that doesn't actually get built, but allows OE to detect
# the RDEPENDS for the plugins above, preventing [build-deps] warnings.
RDEPENDS:${PN}-build-dependencies = "\
	aio-grab \
	dvd+rw-tools dvdauthor mjpegtools cdrkit ${DEMUXTOOL} \
	python3-pillow \
	wpa-supplicant wireless-tools python3-wifi \
	python3-twisted-web \
	"
RRECOMMENDS:${PN}-build-dependencies = "\
	kernel-module-udf \
	"
	
RREPLACES:enigma2-plugin-systemplugins-lcnscanner = "enigma2-plugin-systemplugins-terrestrialscan"
RCONFLICTS:enigma2-plugin-systemplugins-lcnscanner = "enigma2-plugin-systemplugins-terrestrialscan"
	
inherit gitpkgv setuptools3 pkgconfig python3targetconfig

PV = "${PYTHON_BASEVERSION}+git"
PKGV = "${PYTHON_BASEVERSION}+git${GITPKGV}"

ENIGMA2_BRANCH ?= "develop"

# make the origin overridable from OE config, for local mirroring
SRC_ORIGIN ?= "git://github.com/norhap/enigma2.git;protocol=https"
SRC_URI := " ${SRC_ORIGIN};branch=${ENIGMA2_BRANCH}" 

LDFLAGS:prepend = " -lxml2 "

PACKAGES += "${PN}-meta ${PN}-build-dependencies enigma2-fonts"

PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit autotools pkgconfig

PKGV:enigma2-fonts = "2020.10.17"

def get_crashaddr(d):
    if d.getVar('CRASHADDR', True):
        return '--with-crashlogemail="${CRASHADDR}"'
    else:
        return ''

EXTRA_OECONF = "\
        --with-brandname="${MACHINE_BRAND}" \      
        --with-e2rev="${GITPKGV}" \
	--with-libsdl=no --with-boxtype="${MACHINE}" \
	--with-platform=${PLATFORM} \	
	--enable-dependency-tracking \
	--with-gstversion=1.0 \	
	ac_cv_prog_c_openmp=-fopenmp \
	${@get_crashaddr(d)} \
	${@bb.utils.contains("MACHINE_FEATURES", "fcc", "--with-fcc" , "", d)} \
	${@bb.utils.contains("MACHINE_FEATURES", "textlcd", "--with-textlcd" , "", d)} \
	${@bb.utils.contains("MACHINE_FEATURES", "7segment", "--with-7segment" , "", d)} \
	${@bb.utils.contains("MACHINE_FEATURES", "7seg", "--with-7segment" , "", d)} \
	BUILD_SYS=${BUILD_SYS} \
	HOST_SYS=${HOST_SYS} \
	STAGING_INCDIR=${STAGING_INCDIR} \
	STAGING_LIBDIR=${STAGING_LIBDIR} \
    ${@bb.utils.contains("MACHINE_FEATURES", "bwlcd128", "--with-bwlcd128" , "", d)} \
    ${@bb.utils.contains("MACHINE_FEATURES", "bwlcd140", "--with-bwlcd140" , "", d)} \
    ${@bb.utils.contains("MACHINE_FEATURES", "bwlcd255", "--with-bwlcd255" , "", d)} \
    ${@bb.utils.contains("MACHINE_FEATURES", "colorlcd220", "--with-colorlcd220" , "", d)} \
    ${@bb.utils.contains("MACHINE_FEATURES", "colorlcd390", "--with-colorlcd390" , "", d)} \
    ${@bb.utils.contains("MACHINE_FEATURES", "colorlcd400", "--with-colorlcd400" , "", d)} \
    ${@bb.utils.contains("MACHINE_FEATURES", "colorlcd480", "--with-colorlcd480" , "", d)} \
    ${@bb.utils.contains("MACHINE_FEATURES", "colorlcd720", "--with-colorlcd720" , "", d)} \
    ${@bb.utils.contains("MACHINE_FEATURES", "colorlcd800", "--with-colorlcd800" , "", d)} \
    "

do_install:append() {
	install -d ${D}${datadir}/keymaps
	install -m 0644 ${S}/data/rc_models/${RCNAME}.png ${D}${datadir}/enigma2/rc_models/
	install -m 0644 ${S}/data/rc_models/${RCNAME}.xml ${D}${datadir}/enigma2/rc_models/
	install -d ${D}${libdir}
}

# pass the enigma branch to automake
EXTRA_OEMAKE = "\
	ENIGMA2_BRANCH=${ENIGMA2_BRANCH} \
	"

FILES:enigma2-fonts = "${datadir}/fonts"

FILES:${PN} += "${datadir}/keymaps"

FILES:${PN}-meta = "${datadir}/meta"

# some plugins contain so's, their stripped symbols should not end up in the enigma2 package
FILES:${PN}-dbg += "\
	${libdir}/enigma2/python/Plugins/*/*/.debug \
	"
FILES:${PN}-src += "\
	${libdir}/enigma2/python/BoxBrandingTest.py \
	${libdir}/enigma2/python/e2reactor.py \
	${libdir}/enigma2/python/enigma.py \
	${libdir}/enigma2/python/GlobalActions.py \
	${libdir}/enigma2/python/keyids.py \
	${libdir}/enigma2/python/keymapparser.py \
	${libdir}/enigma2/python/Navigation.py \
	${libdir}/enigma2/python/NavigationInstance.py \
	${libdir}/enigma2/python/PowerTimer.py \
	${libdir}/enigma2/python/RecordTimer.py \
	${libdir}/enigma2/python/ServiceReference.py \
	${libdir}/enigma2/python/SleepTimer.py \
	${libdir}/enigma2/python/skin.py \
	${libdir}/enigma2/python/timer.py \
	${libdir}/enigma2/python/*/*.py \
	${libdir}/enigma2/python/*/*/*.py \
	${libdir}/enigma2/python/*/*/*/*.py \
	"

python populate_packages:prepend() {
    enigma2_plugindir = bb.data.expand('${libdir}/enigma2/python/Plugins', d)
    do_split_packages(d, enigma2_plugindir, '^(\w+/\w+)/[a-zA-Z0-9_]+.*$', 'enigma2-plugin-%s', '%s', recursive=True, match_path=True, prepend=True, extra_depends='')
    do_split_packages(d, enigma2_plugindir, '^(\w+/\w+)/.*\.la$', 'enigma2-plugin-%s-dev', '%s (norhap-development)', recursive=True, match_path=True, prepend=True, extra_depends='')
    do_split_packages(d, enigma2_plugindir, '^(\w+/\w+)/.*\.a$', 'enigma2-plugin-%s-staticdev', '%s (static norhap-development)', recursive=True, match_path=True, prepend=True, extra_depends='')
    do_split_packages(d, enigma2_plugindir, '^(\w+/\w+)/(.*/)?\.debug/.*$', 'enigma2-plugin-%s-dbg', '%s (debug)', recursive=True, match_path=True, prepend=True, extra_depends='')
    enigma2_podir = bb.data.expand('${datadir}/enigma2/po', d)
    do_split_packages(d, enigma2_podir, '^(\w+)/[a-zA-Z0-9_/]+.*$', 'enigma2-locale-%s', '%s', recursive=True, match_path=True, prepend=True, extra_depends="enigma2")
}
