MODULE = "ServiceHisilicon"
DESCRIPTION = "hisilicon service for enigma2"
AUTHOR = "zgemma-star"
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://COPYING;md5=b234ee4d69f5fce4486a80fdaf4a4263"

PACKAGE_ARCH = "${MACHINE_ARCH}"

DEPENDS = "enigma2 python3"
RDEPENDS:${PN} = "enigma2"

SRC_URI = "git://github.com/norhap/servicehisilicon.git;branch=sigc3;protocol=https"

inherit autotools gitpkgv python3native pkgconfig python3targetconfig gettext

SRCREV = "${AUTOREV}"
PV = "git${SRCPV}"
PKGV = "git${GITPKGV}"

EXTRA_OECONF = "\
	BUILD_SYS=${BUILD_SYS} \
	HOST_SYS=${HOST_SYS} \
	STAGING_INCDIR=${STAGING_INCDIR} \
	STAGING_LIBDIR=${STAGING_LIBDIR} \
	"
FILES:${PN} = "\
	${libdir}/enigma2/python/Plugins/SystemPlugins/ServiceHisilicon/*.pyc \
	${libdir}/enigma2/python/Plugins/SystemPlugins/ServiceHisilicon/servicehisilicon.so \
	${libdir}/enigma2/python/Plugins/SystemPlugins/ServiceHisilicon/servicehisilicon.png \
	${libdir}/enigma2/python/Plugins/SystemPlugins/ServiceHisilicon/locale/es/LC_MESSAGES/ServiceHisilicon.mo \	
	"

FILES:${PN}-dev = "\
	${libdir}/enigma2/python/Plugins/SystemPlugins/ServiceHisilicon/servicehisilicon.la \
	${libdir}/enigma2/python/Plugins/SystemPlugins/ServiceHisilicon/*.py \
	"
	
RCONFLICTS:${PN} = "enigma2-plugin-systemplugins-servicemp3"
RREPLACES:${PN} = "enigma2-plugin-systemplugins-servicemp3"	
