FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

COMPATIBLE_MACHINE = "${MACHINE}"

SRC_URI:append = "${@bb.utils.contains('MACHINE_FEATURES', 'gles', ' file://egl-direct-start.sh', '', d)}"

DEPENDS:append = "${@bb.utils.contains('MACHINE_FEATURES', 'gles', ' harfbuzz virtual/egl virtual/libgles2', '', d)}"

EXTRA_OECONF:append = "${@bb.utils.contains('MACHINE_FEATURES', 'gles', ' --enable-gles-shaders --enable-vuplus-egl-provider --enable-experimental-main-egl --disable-egl-native-tests', '', d)}"

# Experimental retained GLES scene, needed by the moving selection bar.
EGL_EXPERIMENTAL_TEXTURE_SCENE ?= "0"

python __anonymous() {
    if 'gles' not in (d.getVar('MACHINE_FEATURES') or '').split():
        return
    scaled = d.getVar("EGL_EXPERIMENTAL_SCALED_RESIZE")
    fullhd = d.getVar("EGL_EXPERIMENTAL_NATIVE_FULLHD")
    if d.getVar("EGL_EXPERIMENTAL_TEXTURE_SCENE") not in ("0", "1"):
        bb.fatal("EGL_EXPERIMENTAL_TEXTURE_SCENE must be 0 or 1")
    if scaled not in ("0", "1") or fullhd not in ("0", "1") or (fullhd == "1" and scaled != "1"):
        bb.fatal("Set valid EGL resize options in local.conf; Full HD requires scaled resize")
}

do_configure:prepend() {
    case "${MACHINE_FEATURES}" in
        *gles*)
            if ! grep -Fq 'AC_ARG_ENABLE([experimental-main-egl]' "${S}/configure.ac" ||
               ! grep -Fq 'E2EGL_DIRECT' "${S}/main/enigma.cpp" ||
               ! grep -Fq 'paletteError == EINVAL' "${S}/lib/gdi/fb.cpp"; then
                bbfatal "Selected Enigma2 commit lacks direct EGL or the teletext framebuffer fix"
            fi
            ;;
    esac
}

do_install:append() {
    case "${MACHINE_FEATURES}" in
        *gles*)
            install -d "${D}${libexecdir}/enigma2-egl"
            mv "${D}${bindir}/enigma2.sh" "${D}${libexecdir}/enigma2-egl/enigma2-original.sh"
            sed -e "s|@EGL_EXPERIMENTAL_SCALED_RESIZE@|${EGL_EXPERIMENTAL_SCALED_RESIZE}|g" \
                -e "s|@EGL_EXPERIMENTAL_NATIVE_FULLHD@|${EGL_EXPERIMENTAL_NATIVE_FULLHD}|g" \
                -e "s|@EGL_EXPERIMENTAL_TEXTURE_SCENE@|${EGL_EXPERIMENTAL_TEXTURE_SCENE}|g" \
                -e "s|@EGL_ORIGINAL_LAUNCHER@|${libexecdir}/enigma2-egl/enigma2-original.sh|g" \
                "${UNPACKDIR}/egl-direct-start.sh" > "${D}${bindir}/enigma2.sh"
            chmod 0755 "${D}${bindir}/enigma2.sh"
            ;;
    esac
}

FILES:${PN}:append = "${@bb.utils.contains('MACHINE_FEATURES', 'gles', ' ${libexecdir}/enigma2-egl', '', d)}"

PROVIDES:append = "${@bb.utils.contains('MACHINE_FEATURES', 'gles', ' virtual/enigma2-mediaservice', '', d)}"
RPROVIDES:${PN}:append = "${@bb.utils.contains('MACHINE_FEATURES', 'gles', ' virtual-enigma2-mediaservice', '', d)}"
RCONFLICTS:${PN}:append = "${@bb.utils.contains('MACHINE_FEATURES', 'gles', ' enigma2-plugin-systemplugins-servicemp3', '', d)}"
RRECOMMENDS:${PN}:remove = "${@bb.utils.contains('MACHINE_FEATURES', 'gles', ' virtual-enigma2-mediaservice', '', d)}"
RRECOMMENDS:${PN}:append = "${@bb.utils.contains('MACHINE_FEATURES', 'gles', ' gstreamer1.0-plugins-good-pulse enigma2-plugin-systemplugins-animationsetup', '', d)}"
RDEPENDS:${PN}:remove = "${@bb.utils.contains('MACHINE_FEATURES', 'gles', ' gstreamer1.0-dvbmediasink', '', d)}"
RDEPENDS:${PN}:append = "${@bb.utils.contains('MACHINE_FEATURES', 'gles', ' \
    gstreamer1.0-plugin-dvbmediasink \
    gstreamer1.0-plugins-base-opus \
    gstreamer1.0-plugins-bad-opusparse \
    gstreamer1.0-plugins-good-mpg123 \
', '', d)}"   
