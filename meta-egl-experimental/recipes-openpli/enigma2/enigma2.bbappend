# Isolated cross-build of the experimental branch; no EGL output is selected.
COMPATIBLE_MACHINE = "^(vuduo4kse|vuultimo4k)$"
ENIGMA2_BRANCH = "egl"
EGL_ENIGMA2_SRCREV ?= "b32fe7a4644ec17cd29338e360a6d53d8e542737"
SRCREV:pn-enigma2 = "${EGL_ENIGMA2_SRCREV}"

# The Wrynose About.py patch targets a different Enigma2 and cannot apply here.
SRC_URI = "git://github.com/norhap/enigma2.git;protocol=https;branch=${ENIGMA2_BRANCH}"

DEPENDS:append = " harfbuzz libwebp curl gstreamer1.0 gstreamer1.0-plugins-base virtual/egl virtual/libgles2"
EXTRA_OECONF:append = " --with-gstversion=1.0 --enable-gles-shaders --enable-vuplus-egl-provider --disable-egl-native-tests"
