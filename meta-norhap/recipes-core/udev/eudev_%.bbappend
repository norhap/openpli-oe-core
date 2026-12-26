FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI += " file://99-dab-rtlsdr.rules"

do_install:append() {
	install -m 0644 ${UNPACKDIR}/99-dab-rtlsdr.rules ${D}${sysconfdir}/udev/rules.d/99-dab-rtlsdr.rules	
}
