DESCRIPTION = "timezoneXML"
MAINTAINER = "norhap"

require conf/license/openpli-gplv2.inc

inherit gitpkgv allarch

SRCREV = "${AUTOREV}"
PV = "1+git${SRCPV}"
PKGV = "1+git${GITPKGV}"

SRC_URI = "git://github.com/norhap/openvision-xml.git;protocol=https;branch=master"

FILES:${PN} = "\
    ${sysconfdir}/timezone.xml \
    ${sysconfdir}/tuxbox/timezone.xml \
    ${datadir}/enigma2/imagefeeds.xml \
    "

do_install() {
	install -d ${D}${sysconfdir}/tuxbox
	for i in timezone.xml; do
		install -m 0644 ${S}/xml/$i ${D}${sysconfdir}/tuxbox/$i
		ln -sf ${sysconfdir}/tuxbox/$i ${D}${sysconfdir}/;
	done;
	install -d ${D}${datadir}/enigma2
	for i in imagefeeds.xml; do
		install -m 0644 ${S}/xml/$i ${D}${datadir}/enigma2/$i;
	done;
}

deltask do_populate_sysroot
