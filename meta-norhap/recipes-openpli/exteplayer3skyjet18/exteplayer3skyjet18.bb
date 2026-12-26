SUMMARY = "ExtEplayer3 skyjet18 FFmpeg 9.0.3"
PV = "189"

require conf/license/openpli-gplv2.inc

SRC_URI = "file://exteplayer3_189_ffmpeg9_armv7ahf.ipk;unpack=0"
S = "${UNPACKDIR}"

do_compile[noexec] = "1"

do_install() {
    ar p ${UNPACKDIR}/exteplayer3_189_ffmpeg9_armv7ahf.ipk data.tar.gz | tar -xzf - -C ${D} --no-same-owner
}

FILES:${PN} = "/usr/bin/exteplayer3 /usr/lib/exteplayer3_deps"

RREPLACES:${PN} = "exteplayer3 ffmpeg"
RCONFLICTS:${PN} = "exteplayer3 ffmpeg"
RPROVIDES:${PN} = "exteplayer3 ffmpeg"

EXCLUDE_FROM_SHLIBS = "1"
INSANE_SKIP:${PN} = "already-stripped"
do_package_qa[noexec] = "1"
PACKAGE_ARCH = "${MACHINE_ARCH}"
