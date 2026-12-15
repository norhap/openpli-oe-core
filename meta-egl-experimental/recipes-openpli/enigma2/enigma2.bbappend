# Isolated cross-build of the experimental branch; no EGL output is selected.
COMPATIBLE_MACHINE = "^(vuduo4kse|vuultimo4k)$"
ENIGMA2_BRANCH = "egl"
EGL_ENIGMA2_SRCREV ?= "0d4de00fa1eca6d65809861bb9eceea2352b44f7"
SRCREV:pn-enigma2 = "${EGL_ENIGMA2_SRCREV}"

# The Wrynose About.py patch targets a different Enigma2 and cannot apply here.
SRC_URI = "git://github.com/norhap/enigma2.git;protocol=https;branch=${ENIGMA2_BRANCH}"

DEPENDS:append = " harfbuzz libwebp curl virtual/egl virtual/libgles2"
EXTRA_OECONF:append = " --enable-gles-shaders --enable-vuplus-egl-provider --disable-egl-native-tests"

PACKAGECONFIG[vupl-provider] = "--enable-vupl-egl-provider,,libvupl-vuduo4kse"
RDEPENDS:${PN}:append = "${@bb.utils.contains('PACKAGECONFIG', 'vupl-provider', ' libvupl-vuduo4kse', '', d)}"

python () {
    if bb.utils.contains('PACKAGECONFIG', 'vupl-provider', True, False, d) and d.getVar('MACHINE') != 'vuduo4kse':
        bb.fatal("The experimental vupl-provider PACKAGECONFIG is only validated for vuduo4kse")
}

do_configure:prepend() {
    if ${@bb.utils.contains('PACKAGECONFIG', 'vupl-provider', 'true', 'false', d)}; then
        if ! grep -Fq 'AC_ARG_ENABLE([vupl-egl-provider]' "${S}/configure.ac"; then
            bbfatal "vupl-provider requires an Enigma2 revision with --enable-vupl-egl-provider"
        fi
    fi
}
