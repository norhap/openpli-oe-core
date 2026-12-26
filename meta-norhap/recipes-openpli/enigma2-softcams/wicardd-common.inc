# Stuff applying to all wicardd on image
SUMMARY:${PN} = "wicardd ${PKGV}"
DESCRIPTION:${PN} = "An outdated binary only softcam"

PR = "r0"

require conf/license/openpli-gplv2.inc

FILESEXTRAPATHS:prepend := "${THISDIR}/enigma2-plugin-softcams-wicardd:"

SRC_URI = " \
            file://wicardd_${PV}_${CAM_ARCH} \
            file://wicardd.conf \
            file://init.${CAMNAME} \
"

require softcam.inc

CONFFILES:${PN} ?= "/etc/tuxbox/config/${CAMNAME}"

S = "${UNPACKDIR}"

PACKAGE_ARCH = "${DEFAULTTUNE}"
CAM_ARCH_aarch64 = "arm"
CAM_ARCH = "arm"
CAM_ARCH_mipsel = "mipsel"
CAM_ARCH_sh4 = "sh4"

do_install() {
    install -d ${D}${bindir}
    install -d ${D}${sysconfdir}/tuxbox/config/${CAMNAME}
    install -d ${D}${sysconfdir}/init.d
    cp ${UNPACKDIR}/init.${CAMNAME} ${D}${sysconfdir}/init.d/softcam.${CAMNAME}
    install -m 0755 ${UNPACKDIR}/wicardd_${PV}_${CAM_ARCH} ${D}${bindir}/${CAMNAME}
    install -m 0644 ${UNPACKDIR}/wicardd.conf ${D}${sysconfdir}/tuxbox/config/${CAMNAME}/wicardd.conf
}

ASSUME_SHLIBS_aarch64 += "libdl.so.2:glibc"

INHIBIT_PACKAGE_STRIP = "1"
INSANE_SKIP:${PN} = "already-stripped build-deps ldflags"
INSANE_SKIP:${PN}:aarch64 = "already-stripped arch build-deps ldflags file-rdeps"
