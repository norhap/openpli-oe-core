SUMMARY = "Open Vision ${LOGONAME} boot video ${LOGORES}"

LICENSE = "GPL-2.0-only"

RDEPENDS:${PN} += "exteplayer3"

INHIBIT_PACKAGE_STRIP = "1"

SRC_URI = "https://raw.githubusercontent.com/OpenVisionE2/ov-logo/master/mp4/logo-${LOGONAME}-${LOGORES}.mp4"

do_install(){
	install -d ${D}${enigma_skins}
	rm -f ${D}${enigma_skins}/bootlogo.mp4
	install -m 0644 ${S}/logo-${LOGONAME}-${LOGORES}.mp4 ${D}${enigma_skins}/bootlogo.mp4
}

FILES:${PN} = "${datadir}"

do_compile[noexec] = "1"
do_prepare_recipe_sysroot[noexec] = "1"
do_populate_sysroot[noexec] = "1"
