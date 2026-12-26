CAMNAME = "mgcamd_1.35a"

require mgcamd-arm.inc

PR = "r0"
PV = "1.35a"

DEPENDS += "zlib"
RDEPENDS:${PN} += "libcrypto-compat libxcrypt-compat"
INSANE_SKIP:${PN} += "file-rdeps ldflags"

RCONFLICTS:${PN} = "enigma2-plugins-softcams-mgcamd135a"
RREPLACES:${PN} = "enigma2-plugins-softcams-mgcamd"
