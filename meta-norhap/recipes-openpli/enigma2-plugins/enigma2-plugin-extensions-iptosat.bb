SUMMARY = "IP to SAT plugin by zkhadiri sync channels SAT with IPTV."
LICENSE = "proprietary"
MAINTAINER = "norhap"

require conf/license/license-gplv2.inc
LIC_FILES_CHKSUM = "file://LICENSE;md5=1ebbd3e34237af26da5dc08a4e440464"

FILESEXTRAPATHS:prepend := "${THISDIR}/enigma2-plugin-extensions-iptosat:"
CONFFILES:enigma2-plugin-extensions-iptosat += "${sysconfdir}/enigma2"

SRC_URI = "git://github.com/norhap/IPtoSAT.git;protocol=https;branch=main"

inherit gitpkgv allarch python3-compileall
SRCREV = "${AUTOREV}"
PV = "3.0+git${SRCPV}"
PKGV = "3.0+git${GITPKGV}"

FILES:${PN} = "${libdir} ${sysconfdir}/enigma2"
RRECOMMENDS:${PN} = "exteplayer3skyjet18 gstplayer"

do_compile[noexec] = "1"

do_install() {
install -d ${D}${sysconfdir}/enigma2
install -d ${D}${libdir}/enigma2/python/Plugins/Extensions/IPToSAT
cp -rf ${S}/src/IPtoSAT/* ${D}${libdir}/enigma2/python/Plugins/Extensions/IPToSAT/
cp -rf ${S}/src/etc/enigma2/* ${D}${sysconfdir}/enigma2/
}

deltask do_populate_sysroot
