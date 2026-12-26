DESCRIPTION = "meta file for enigma2 softcam packages"

require conf/license/openpli-gplv2.inc

PROVIDES = "softcams"

# mipsel only binary softcams (mips32el and mips32el-nf arch)
DEPENDS:append:mipsel = "\
	enigma2-plugin-softcams-cccam209 \
	enigma2-plugin-softcams-cccam221 \
	enigma2-plugin-softcams-cccam230 \
	enigma2-plugin-softcams-cccam239 \
	enigma2-plugin-softcams-rqcamd \
	enigma2-plugin-softcams-mgcamd145c \
	"

# armv7a only binary softcams (armv7ahf arch)
DEPENDS:append:armv7a = " \
        enigma2-plugin-softcams-wicardd \
        enigma2-plugin-softcams-mgcamd \
	enigma2-plugin-softcams-cccam232 \
	enigma2-plugin-softcams-cccam239 \
	"
# armv7ve only binary softcams (cortexa15hf arch)
DEPENDS:append:armv7ve = " \
        enigma2-plugin-softcams-wicardd \
        enigma2-plugin-softcams-mgcamd \
	enigma2-plugin-softcams-cccam232 \
	enigma2-plugin-softcams-cccam239 \
	"

# aarch64 only binary softcams (aarch64 arch)
DEPENDS:append:aarch64 = " \
	enigma2-plugin-softcams-mgcamd135a \
	"

# softcams with source available
DEPENDS += " \
	enigma2-plugin-softcams-oscam \
	enigma2-plugin-softcams-ncam \	
	enigma2-plugin-softcams-oscam-emu \
	"
