# Stuff applying to all wicardd on image
SUMMARY:${PN} = "mgcamd ${PKGV}"
DESCRIPTION:${PN} = "An outdated binary only softcam"

ALLOW_EMPTY:${PN} = "1"

INSANE_SKIP:${PN} += "already-stripped"

require conf/license/openpli-gplv2.inc

FILESEXTRAPATHS:prepend := "${THISDIR}/enigma2-plugin-softcams-mgcamd:"

SRC_URI = " \
            file://mgcamd_${PV}_${CAM_ARCH} \
            file://init.${CAMNAME} \
"

S = "${UNPACKDIR}"

require softcam-mgcamd.inc

FILES:${PN} = "${prefix}/keys ${bindir} ${sysconfdir} /usr/local/lib"

CONFFILES:${PN} ?= "/usr/keys"
PATHSOFTCAMS = "/usr/softcams"

PACKAGE_ARCH = "${DEFAULTTUNE}"
CAM_ARCH_aarch64 = "arm"
CAM_ARCH = "arm"
CAM_ARCH_mipsel = "mipsel"
CAM_ARCH_sh4 = "sh4"

do_install() {
    install -d ${D}${bindir}
    install -d ${D}/usr/keys
    mkdir -p ${D}/usr/local/lib
    install -m 0755 mgcamd_${PV}_${CAM_ARCH} ${D}${bindir}/${CAMNAME}
}

pkg_postinst:${PN}:prepend () {
	mkdir -p "$D${PATHSOFTCAMS}"
	ln -s "${bindir}/${CAMNAME}" "$D${PATHSOFTCAMS}/${CAMNAME}"
	if [ ! -e "$D/lib/ld-linux.so.3" ] && [ -e "$D/lib/ld-linux-armhf.so.3" ]; then
		ln -s /lib/ld-*.*.so /lib/ld-linux.so.3 2>/dev/null
	fi
}

pkg_prerm:${PN}:prepend () {
	rm -f "$D${PATHSOFTCAMS}/${CAMNAME}"
}

RDEPENDS:${PN} += "libcrypto-compat libxcrypt-compat zlib"

INHIBIT_PACKAGE_STRIP = "1"
INSANE_SKIP:${PN} = "already-stripped build-deps ldflags"
INSANE_SKIP:${PN}_aarch64 = "already-stripped arch build-deps ldflags file-rdeps"
