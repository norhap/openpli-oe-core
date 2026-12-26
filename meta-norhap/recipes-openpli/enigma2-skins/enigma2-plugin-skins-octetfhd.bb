SUMMARY = "Enigma2 Skin OctEtFHD"
SECTION = "base"
PRIORITY = "required"
LICENSE = "proprietary"
MAINTAINER = "norhap"

require conf/license/license-gplv2.inc

inherit gittag allarch python3-compileall

SRCREV = "${AUTOREV}"
PV = "1.0+git${SRCPV}"
PKGV = "1.0+git${GITPKGV}"
VER = "1.0"
PR = "r1"

SRC_URI = "git://github.com/norhap/OctEtFHD-skin.git;protocol=https;branch=master"

FILES:${PN} = "${prefix}/"

do_compile() {
	python3 -O -m compileall ${S}${libdir}/enigma2/python/Components/
}

do_install() {
	install -d ${D}${prefix}
	cp -r ${S}${prefix}/* ${D}${prefix}/
}
