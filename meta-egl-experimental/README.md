# Experimental EGL cross-build

This optional Wrynose layer is for `vuduo4kse` and `vuultimo4k` only. It pins
the Enigma2 `egl` branch, supplies its additional build dependencies, and
enables the experimental GLES and Vu+ NXPL code. It omits the Wrynose
`About.py` patch because that patch targets a different source tree. No EGL
output is selected; the normal framebuffer remains active.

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

## Optional libvupl provider

The alternative libvupl provider is disabled by default and has only been
cross-built for `vuduo4kse`. To compile it in an isolated build, use a
temporary BitBake configuration with a source revision that contains the
provider, for example:

```bitbake
ENIGMA2_BRANCH:pn-enigma2 = "egl-status-ci-456575cb"
EGL_ENIGMA2_SRCREV:pn-enigma2 = "b9af0658a750441e5f281cf3e06572e864059837"
PACKAGECONFIG:append:pn-enigma2 = " vupl-provider"
```

Pass this file using `bitbake -R`; retain a separate `TMPDIR` for the
experiment. The option adds both the build and runtime dependencies on
`libvupl-vuduo4kse`. The default source revision does not contain this
provider; enabling it without a compatible revision fails at configure.
Enabling this option only compiles the provider: it does not select EGL output.
It does not establish hardware behavior or safe framebuffer recovery.

This preparation is not proof of a successful cross-build or a working NXPL
ABI. Do not install an experimental build on a receiver before resolving build
errors and planning a recoverable device test. The fallback and main EGL output
are not connected.
