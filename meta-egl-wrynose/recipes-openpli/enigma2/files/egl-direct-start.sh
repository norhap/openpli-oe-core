#!/bin/sh
case "@EGL_EXPERIMENTAL_SCALED_RESIZE@" in
	1) export E2EGL_SCALE_SOFTWARE_RESOLUTION=1 ;;
	0) unset E2EGL_SCALE_SOFTWARE_RESOLUTION ;;
	*) echo "[EGL direct] Invalid scaled resize option" >&2; exit 125 ;;
esac
case "@EGL_EXPERIMENTAL_NATIVE_FULLHD@" in
	1) export E2EGL_NATIVE_FULLHD=1 ;;
	0) unset E2EGL_NATIVE_FULLHD ;;
	*) echo "[EGL direct] Invalid native Full HD option" >&2; exit 125 ;;
esac
case "@EGL_EXPERIMENTAL_TEXTURE_SCENE@" in
	1) export E2EGL_TEXTURE_SCENE=1 ;;
	0) unset E2EGL_TEXTURE_SCENE ;;
	*) echo "[EGL direct] Invalid texture scene option" >&2; exit 125 ;;
esac
export E2EGL_DIRECT=1 E2EGL_VUPLUS_ORDERLY_STOP=1
export E2EGL_VUPLUS_RELEASE_NXPL=1 E2EGL_VUPLUS_UNINIT_NEXUS=1
export E2EGL_WINDOW_EFFECT=16
exec "@EGL_ORIGINAL_LAUNCHER@" "$@"
