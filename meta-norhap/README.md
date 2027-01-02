# Norhap Wrynose layer

This layer contains the customised image, Enigma2 recipe and supporting
recipes. Enigma2 provides the integrated media service; the separate
servicemp3 plugin must not be installed alongside it. The image retains
`mhw2timer` and `dmxcsa`.

The private `mhw2timer` recipe and its files are not included. Supply them
through a private local layer before building the image or feed. Softcam
configuration files that may contain credentials, including `wicardd.conf`,
are empty templates; provide the real configuration privately. Set
`DISTRO_HOST` in the local build configuration if a custom feed host is needed.

Binary packages and archives whose redistribution has not been established
are excluded by this layer's `.gitignore`. Their recipes are retained and
expect the original files at the paths listed there. Supply them locally
before parsing or building the affected recipes; a clean clone is not
self-contained. Verify redistribution rights before publishing those files.

The customised w_scan recipe expects its source archive in the repository's
`sources` directory. Override `NORHAP_WSCAN_SOURCE` locally if it is stored
elsewhere.

Select `DISTRO = "norhap"` and enable this layer in a new build directory.
Use a separate directory for each graphics configuration. For the tested
Vu+ Duo 4K SE direct EGL setup, also enable `meta-egl-wrynose` and add
`require conf/distro/include/norhap-vuduo4kse-gles.inc` to that directory's
local configuration. Do not enable the old `meta-egl-experimental` layer.
Without that include, the framebuffer configuration does not request the
`gles` machine feature.

The same optional include also prepares `vuuno4kse` and `vuultimo4k` with the
same EGL settings, except for the retained texture scene, which stays off.
These two models have not yet been built or tested with
this configuration; validate their drivers and receiver behavior separately.
It does not enable GLES on other Vu+ models or the HiSilicon `sf8008`.

The customised recipes override their upstream counterparts, so changes to
those upstream recipes must be reviewed when updating Wrynose. Source
revisions using `AUTOREV` are not reproducible pins.

BitBake metadata and image dry runs have been checked for `vuduo4kse` in
framebuffer and GLES configurations using an existing customised checkout.
That checkout supplied the private `mhw2timer` recipe. Neither configuration
has been built from this layer or tested on a receiver. Do not replace an
existing working build until clean-checkout builds and the required receiver
models have been tested. Review binary redistribution rights before publishing.
