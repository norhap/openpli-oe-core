SUMMARY = "Dhrystone CPU benchmark for norhap"
PV = "2.3.1"
require conf/license/openpli-gplv2.inc

SRC_URI = "file://dhry-norhap.tar.gz"

S = "${UNPACKDIR}"

do_install() {
	install -d ${D}/usr/bin
	cp ${UNPACKDIR}/usr/bin/dhry ${D}/usr/bin/
}
