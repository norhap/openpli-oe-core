DESCRIPTION = "PlutoTV for E2"
require conf/license/license-gplv2.inc

DEPENDS = "python3-requests gettext-native"
RREPLACES:${PN} = "enigma2-plugin-extensions-pluto"
inherit gitpkgv allarch python3-compileall setuptools3-openplugins

SRC_URI = "git://github.com/norhap/PlutoTV.git;protocol=https;branch=main"

SRCREV = "${AUTOREV}"
PV = "3.0+git${SRCPV}"
PKGV = "3.0+git${GITPKGV}"

FILES:${PN}-src += "\
	${libdir}/enigma2/python/Plugins/Extensions/PlutoTV/*.py \
	${libdir}/enigma2/python/Plugins/Extensions/PlutoTV/setup_translate.pyc \	
	${libdir}/enigma2/python/Plugins/Extensions/PlutoTV/*/*.py \
	${libdir}/enigma2/python/Plugins/Extensions/PlutoTV/*/*.pyc \	
	${libdir}/enigma2/python/Plugins/Extensions/PlutoTV/*/*.sh \
	${libdir}/enigma2/python/Plugins/Extensions/PlutoTV/*/*.po \
	${libdir}/enigma2/python/Plugins/Extensions/PlutoTV/*/*.pot \	
	"	

SRCREV = "${AUTOREV}"
PV = "3.0+git${SRCPV}"
PKGV = "3.0+git${GITPKGV}"

do_compile[noexec] = "1"

do_install() {
install -d ${D}${libdir}/enigma2/python/Plugins/Extensions/PlutoTV
cp -rf ${S}/src/PlutoTV/* ${D}${libdir}/enigma2/python/Plugins/Extensions/PlutoTV/
cp -rf ${S}/src/*.py ${D}${libdir}/enigma2/python/Plugins/Extensions/PlutoTV/
}
