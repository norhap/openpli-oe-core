SUMMARY = "meta file for enigma2 locales"
PACKAGE_ARCH = "${MACHINE_ARCH}"

require conf/license/license-gplv2.inc

RRECOMMENDS:${PN} = "\
    ${@bb.utils.contains("MACHINE_FEATURES", "smallflash", "enigma2-locale-es enigma2-locale-en", " \
    enigma2-locale-en \
    enigma2-locale-es \
    ", d)}"

PR = "r0"

ALLOW_EMPTY:${PN} = "1"
