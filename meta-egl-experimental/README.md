# Experimental EGL cross-build

This optional Wrynose layer is for `vuduo4kse` and `vuultimo4k` only. It pins
the Enigma2 `egl` branch, supplies its additional build dependencies, and
enables the experimental GLES and Vu+ NXPL code. It omits the Wrynose
`About.py` patch because that patch targets a different source tree. No EGL
output is selected; the normal framebuffer remains active.
The experimental Enigma2 source requires GStreamer 1.0 and its base plugins
at build time; this layer supplies those dependencies and selects version 1.0
for configure.

Use a **separate build directory** on the Linux build host. From the root of
this repository:

```sh
make BUILD_DIR="$PWD/build-egl" init
printf '\nBBLAYERS += "%s/meta-egl-experimental"\n' "$PWD" >> build-egl/conf/bblayers.conf
cd build-egl
. ./env.source
MACHINE=vuduo4kse bitbake -e enigma2 > enigma2-egl-env.txt
```

Add the layer only once. The normal build directory is not changed, although
the standard `sources` download cache and `site.conf` are shared. Inspect
`SRC_URI`, `SRCREV`, `DEPENDS` and `EXTRA_OECONF` in the output before running
`MACHINE=vuduo4kse bitbake enigma2`. Use `MACHINE=vuultimo4k` for the other
supported receiver. Update `EGL_ENIGMA2_SRCREV` explicitly when testing a
newer commit from `egl`.

This preparation is not proof of a successful cross-build or a working NXPL
ABI. Do not install an experimental build on a receiver before resolving build
errors and planning a recoverable device test. The fallback and main EGL output
are not connected.

On the separate `egl-qt-metadata-456575cb` branch, the Qt recipe also corrects
the Vu+ EGLFS dependency names and device-integration selection when
`vu-eglfs` is enabled. This Qt change is in the build metadata itself, not
conditional on adding this experimental Enigma2 layer; it does not select EGL
as Enigma2's output or change Qt's default platform. A
[CI metadata check](https://github.com/norhap/openpli-oe-core/actions/runs/50369032848)
resolved `qtbase` for Duo 4K SE and Ultimo 4K, and checked Duo 4K SE with
`vu-eglfs` removed. It did not compile Qt, build an image or test a receiver.
The separate `qt-egl-build.yml` workflow attempts `bitbake -c compile qtbase`
for Duo 4K SE and checks for an ARM Vu+ EGLFS plugin. Consult the individual
run before assuming it passed; it neither builds an image nor tests hardware.
The [first compile attempt](https://github.com/norhap/openpli-oe-core/actions/runs/50371672164)
failed while fetching a DirectFB driver from a nonexistent archive path,
before the Qt compile could be verified. The branch now uses the corrected
OpenPLi archive path over HTTPS. The Duo 4K SE archive downloaded from that
path matched the existing recipe's SHA-256. A
[subsequent CI run](https://github.com/norhap/openpli-oe-core/actions/runs/50403605073)
passed the DirectFB fetch step; consult that run for the Qt compile result.
The [next attempt](https://github.com/norhap/openpli-oe-core/actions/runs/50402163244)
stopped during metadata parsing because a GitHub connection for an unrelated
plugin timed out. The workflow retries the fetch once for that timeout; other
errors and a second failure remain fatal.
The [next compile run](https://github.com/norhap/openpli-oe-core/actions/runs/50403605073)
passed the DirectFB fetch but failed Qt configuration because its Vu+ test
referenced a library declared under `features` instead of `libraries`. The
branch moves that declaration; the updated patch was applied and checked
against the pinned Qt source. A new cross-build is still required to verify
configuration, linking and generation of the plugin.
