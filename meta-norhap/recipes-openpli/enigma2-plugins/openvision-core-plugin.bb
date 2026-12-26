SUMMARY = "Open Vision core plugin"

require conf/license/license-gplv2.inc

PACKAGE_ARCH = "${MACHINE_ARCH}"

DEPENDS = "enigma2 python3-process gettext-native"
RDEPENDS:enigma2-plugin-systemplugins-visioncore = "python3 python3-six python3-process python3-compression p7zip zip procps python3-beautifulsoup4 bzip2 nfs-utils nfs-utils-client"

PROVIDES += "openvision-core-plugin"
RPROVIDES:enigma2-plugin-systemplugins-visioncore += "openvision-core-plugin"

inherit autotools-brokensep gitpkgv python3targetconfig python3native

inherit gitpkgv
SRCREV = "${AUTOREV}"
PV = "1+git${SRCPV}"
PKGV = "1+git${GITPKGV}"

SRC_URI = "git://github.com/norhap/openvision-core-plugin.git;branch=scarthgap;protocol=https"

FILES:${PN}-src += "\
	${libdir}/enigma2/python/Plugins/SystemPlugins/Vision/*.py \
	"

EXTRA_OECONF = "\
    BUILD_SYS=${BUILD_SYS} \
    HOST_SYS=${HOST_SYS} \
    STAGING_INCDIR=${STAGING_INCDIR} \
    STAGING_LIBDIR=${STAGING_LIBDIR} \
    "

PACKAGES =+ "enigma2-plugin-systemplugins-visioncore"
RDEPENDS:{PN}-src = "${PN}"
PACKAGES =+ "enigma2-plugin-systemplugins-visioncore-po"
CONFFILES:enigma2-plugin-systemplugins-visioncore += "${sysconfdir}/exports"
FILES:enigma2-plugin-systemplugins-visioncore = "${sysconfdir} ${libdir}"

FILES:enigma2-plugin-systemplugins-visioncore-po = "${libdir}/enigma2/python/Plugins/SystemPlugins/Vision/locale/*.po"

do_install:append() {
    if [ -f ${DEPLOY_DIR_IMAGE}/burn.bat ]; then
        install -m 755 ${DEPLOY_DIR_IMAGE}/burn.bat ${D}${libdir}/enigma2/python/Plugins/SystemPlugins/Vision/burn.bat
    fi
}
