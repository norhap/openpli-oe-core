DESCRIPTION = "CCcam ${PV} softcam"
# Stuff applying to all wicardd on image
SUMMARY:${PN} = "CCcam ${PV} softcam"
DESCRIPTION:${PN} = "An outdated binary only softcam"

CAM_ARCH = "${DEFAULTTUNE}"

require conf/license/openpli-gplv2.inc

FILESEXTRAPATHS:prepend := "${THISDIR}/enigma2-plugin-softcams-cccam239:"

SRC_URI = " \
            file://CCcam_${PV}_${CAM_ARCH} \
            file://CCcam.cfg \
            "

S = "${UNPACKDIR}"

require softcam.inc

RDEPENDS:${PN} += "libcrypto-compat libxcrypt-compat"

INHIBIT_PACKAGE_STRIP = "1"

CONFFILES = "${sysconfdir}/CCcam.cfg"

do_install() {
    install -d ${D}${bindir}
    install -d ${D}${sysconfdir}
    install -m 0755 ${UNPACKDIR}/CCcam_${PV}_${CAM_ARCH} ${D}${bindir}/${CAMNAME}
    install -m 0644 ${UNPACKDIR}/CCcam.cfg ${D}${sysconfdir}/CCcam.cfg
}

INSANE_SKIP:${PN} = "file-rdeps already-stripped"

INSANE_SKIP:${PN} += "ldflags"

TARGET_CC_ARCH += "${LDFLAGS}"
