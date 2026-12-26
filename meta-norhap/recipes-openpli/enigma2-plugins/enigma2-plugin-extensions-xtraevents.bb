SUMMARY = "xtraEvent plugin by digiteng to show extra events for enigma2 skins."
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://LICENSE;md5=1ebbd3e34237af26da5dc08a4e440464"

RDEPENDS:${PN} += "\
	python3-image \
	python3-requests \
	"
	
SRCREV = "${AUTOREV}"
PV = "5.2+git${SRCPV}"
PKGV = "5.2+git${GITPKGV}"

SRC_URI = "git://github.com/fogoegami/454546;protocol=https;branch=master"

S = "${UNPACKDIR}/${BP}"

inherit gitpkgv allarch python3-compileall python3targetconfig

FILES:${PN} = "${prefix}/"

do_install() {
	install -d ${D}${prefix}
	cp -r ${S}${prefix}/* ${D}${prefix}/
}
