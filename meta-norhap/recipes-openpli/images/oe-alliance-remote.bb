DESCRIPTION = "OE-Alliance remote control and box image files for Enimga2 and OpenWebIF."
MAINTAINER = "OE-Alliance"
require conf/license/license-gplv2.inc
PACKAGE_ARCH = "${MACHINE}"

inherit gitpkgv

SRCREV = "${AUTOREV}"

SRCREV = "${AUTOREV}"
PV = "3.0+git${SRCPV}"
PKGV = "3.0+git${GITPKGV}"
PR = "r1"

do_configure[nostamp] = "1"

do_something[vardepsexclude] = "DATETIME"

SRC_URI = "git://github.com/oe-alliance/remotes;protocol=https;branch=master"

REMOTE_BOX_IMAGE = "${MACHINE}.png"
REMOTE_BOX_IMAGE:h17 = "zgemmah17combo.png"

do_install() {
	install -d ${D}${datadir}/enigma2
	install -d ${D}${datadir}/enigma2/hardware	
	install -m 0644 ${S}/boxes/${REMOTE_BOX_IMAGE} ${D}${datadir}/enigma2/hardware/${MACHINE}_front.png
	for i in remotes.xml; do
		install -m 0644 ${S}/$i ${D}${datadir}/enigma2/$i
	done
	if [ ${MACHINE_BRAND} == "Vu+" ] ; then
		for i in vu.xml; do
			install -m 0644 ${S}/hardware/vu.xml ${D}${datadir}/enigma2/hardware/hardware.xml
		done

	else
                printf '<hardware>\n\t<remotes>\n\t\t<remote rcName="%s" rcType="%s" name="Default" />\n\t</remotes>\n</hardware>' '${RCNAME}' '${RCTYPE}' > ${D}${datadir}/enigma2/hardware/hardware.xml
	fi
}

FILES:${PN} = "${datadir}/enigma2 ${datadir}/enigma2/hardware"

deltask do_populate_sysroot
