SUMMARY = "norhap bootlogo"
SECTION = "base"
PRIORITY = "required"
LICENSE = "CC-BY-NC-ND-4.0"
LIC_FILES_CHKSUM = "file://${OPENPLI_BASE}/meta-openpli/licenses/CC-BY-NC-ND-4.0;md5=8009795292660aa9c8da059e5b1581c1"

PACKAGE_ARCH = "${MACHINE_ARCH}"

RDEPENDS:${PN} += "showiframe ${@bb.utils.contains_any("MACHINE", "vuultimo4k vuduo4kse vuduo4klite vuuno4kse", "displayvfd", "", d)}"

S = "${UNPACKDIR}"

INITSCRIPT_NAME = "bootlogo"
INITSCRIPT_PARAMS = "start ${@bb.utils.contains_any("MACHINE", "vuultimo4k vuduo4kse vuduo4klite vuuno4kse", "70", "06", d)} S ."

inherit update-rc.d

# This needs a small explanation; when the machine has 'switchoff' support, it switches itself off, so no need for mvi
SWITCHOFFMVI = "${@bb.utils.contains("MACHINE_FEATURES", "switchoff", "" , "switchoff.mvi", d)}"

OVSPLASH_CHECK = "${@bb.utils.contains("MACHINE_FEATURES", "bootsplash", "file://splash576.bmp", "", d)}"

DATADIR_ENIGMA2 = "${datadir}/enigma2"

SRC_URI = " \
	file://logo.sh \
	file://backdrop.mvi \
	file://bootlogo.mvi \
	file://switchoff.mvi \
	file://bootlogo.sh \
	file://logo-black-image.png \
	file://logo-black-square.png \
	file://logo-black.png \
	file://logo-white-image.png \
	file://logo-white-square.png \
	file://logo-white.png \
	${@bb.utils.contains("MACHINE_FEATURES", "hisilogo", "file://logo.img", "", d)} \
	${@bb.utils.contains("MACHINE_FEATURES", "splash480", "file://splash480.bmp", "${OVSPLASH_CHECK}", d)} \
	${@bb.utils.contains("MACHINE_FEATURES", "gigabluelcd220", "file://lcdsplash220.bmp", "", d)} \
	${@bb.utils.contains("MACHINE_FEATURES", "gigabluelcd400", "file://lcdsplash400.bmp", "", d)} \
	${@bb.utils.contains("MACHINE", "vuultimo4k", "file://800.png", "", d)} \
	${@bb.utils.contains("MACHINE", "vuuno4kse", "file://400.png", "", d)} \
	${@bb.utils.contains_any("MACHINE", "vuduo4kse vuduo4klite", "file://480.png", "", d)} \
	"

SRC_URI:append_vuduo2 = " file://lcdbootlogo.png file://bootlogo.py"

MVI = "backdrop.mvi ${SWITCHOFFMVI}"

PNG = "logo-black-image.png logo-black-square.png logo-black.png logo-white-image.png logo-white-square.png logo-white.png"

do_configure:prepend(){
	chmod -R 755 ${S}/logo.sh
	if [ "${TARGET_ARCH}" = "arm" -o "${TARGET_ARCH}" = "aarch64" ]; then
		${S}/logo.sh hd1080 type2
	else
		${S}/logo.sh hd720 type1
	fi
}

do_install(){
	install -d ${D}${DATADIR_ENIGMA2}
	for i in ${MVI}; do
		install ${S}/$i ${D}${DATADIR_ENIGMA2}/
	done
	if [ -f bootlogo.mvi ]; then
		install ${S}/bootlogo.mvi ${D}${DATADIR_ENIGMA2}/
	fi
	install -d ${D}${DATADIR_ENIGMA2}/logo
	for i in ${PNG}; do
		install ${S}/$i ${D}${DATADIR_ENIGMA2}/logo
	done
	install -d ${D}/${sysconfdir}/init.d
	install -m 0755 ${S}/bootlogo.sh ${D}/${sysconfdir}/init.d/bootlogo

	if [ ${MACHINE} == "vuuno4kse" ]; then
		install -m 0644 ${S}/400.png ${D}${datadir}/lcd.png
	elif [ ${MACHINE} == "vuultimo4k" ]; then
		install -m 0644 ${S}/800.png ${D}${datadir}/lcd.png
	elif [ "${MACHINE}" = "vuduo4kse" ] || [ "${MACHINE}" = "vuduo4klite" ]; then
		install -m 0644 ${S}/480.png ${D}${datadir}/lcd.png	
	fi		
}

do_install:append_vuduo2() {
	install -m 0644 lcdbootlogo.png ${D}${datadir}/
	install -m 0644 bootlogo.py ${D}${sysconfdir}/init.d/
}

inherit logodeploy

FILES:${PN} = "${datadir} ${sysconfdir}/init.d"
