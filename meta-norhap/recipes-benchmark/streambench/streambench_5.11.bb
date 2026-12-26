DESCRIPTION = "The STREAM benchmark is a simple synthetic benchmark program that measures sustainable memory bandwidth (in MB/s) and the corresponding computation rate for simple vector kernels."
HOMEPAGE = "https://github.com/jeffhammond/STREAM"
LICENSE = "PD"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/PD;md5=b3597d12946881e13cb3b548d1173851"

INSANE_SKIP:${PN} += "ldflags"

SRC_URI = "file://stream-openvision.zip"

S = "${UNPACKDIR}/stream-openvision"

do_compile() {
         ${CC} stream.c -o streambench
}

do_install() {
	install -d ${D}${bindir}
	install -m755 streambench ${D}${bindir}/
}

FILES:${PN} = "${bindir}"
