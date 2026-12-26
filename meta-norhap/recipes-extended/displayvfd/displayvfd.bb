SUMMARY = "VuPlus display VFD"
MAINTAINER = "OE-A"
LICENSE = "CC-BY-NC-ND-4.0"
LIC_FILES_CHKSUM = "file://${OPENPLI_BASE}/meta-openpli/licenses/CC-BY-NC-ND-4.0;md5=8009795292660aa9c8da059e5b1581c1"
DEPENDS = "libpng"

RCONFLICTS:${PN} = "vuplus-displayvfd"
RREPLACES:${PN}  = "vuplus-displayvfd"

inherit gitpkgv autotools pkgconfig

SRCREV = "${AUTOREV}"
PV = "1.0+git${SRCPV}"
PKGV = "1.0+git${GITPKGV}"

SRC_URI = "git://github.com/oe-alliance/displayvfd.git;protocol=https;branch=main"

CXXFLAGS += "-I${STAGING_INCDIR}"
LDFLAGS += "-lpng"

do_install() {
	install -d ${D}${bindir}
	install -m 0755 displayvfd ${D}${bindir}
}

FILES:${PN} = "${bindir}"
