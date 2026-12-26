CAMNAME = "mgcamd"

require mgcamd-arm.inc

PR = "r0"
PV = "1.38"

DEPENDS += "zlib"
RDEPENDS:${PN} += "libcrypto-compat libxcrypt-compat"
INSANE_SKIP:${PN} += "file-rdeps ldflags"
INSANE_SKIP = "32bit-time"
RCONFLICTS:${PN} = "enigma2-plugins-softcams-mgcamd138"
RREPLACES:${PN} = "enigma2-plugins-softcams-mgcamd"
