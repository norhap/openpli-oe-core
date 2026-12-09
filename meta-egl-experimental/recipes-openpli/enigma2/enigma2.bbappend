# Isolated cross-build of the experimental branch; no EGL output is selected.
COMPATIBLE_MACHINE = "^(vuduo4kse|vuultimo4k)$"
ENIGMA2_BRANCH = "egl"
EGL_ENIGMA2_SRCREV ?= "0d4de00fa1eca6d65809861bb9eceea2352b44f7"
SRCREV:pn-enigma2 = "${EGL_ENIGMA2_SRCREV}"

# The Wrynose About.py patch targets a different Enigma2 and cannot apply here.
SRC_URI = "git://github.com/norhap/enigma2.git;protocol=https;branch=${ENIGMA2_BRANCH}"

DEPENDS:append = " harfbuzz libwebp curl virtual/egl virtual/libgles2"
EXTRA_OECONF:append = " --enable-gles-shaders --enable-vuplus-egl-provider --disable-egl-native-tests"
