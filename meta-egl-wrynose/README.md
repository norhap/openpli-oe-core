# Direct EGL on Wrynose

This optional layer builds and starts the direct EGL backend when the
`gles` machine feature is enabled. It has been used on the Vu+ Duo 4K SE.
Without that feature, the layer does not enable the EGL backend.

The Enigma2 source, integrated media-service provider and machine settings
are selected separately. When `gles` is enabled, set
`EGL_EXPERIMENTAL_SCALED_RESIZE` and `EGL_EXPERIMENTAL_NATIVE_FULLHD` to
`0` or `1`; native Full HD requires scaled resize.

`EGL_EXPERIMENTAL_TEXTURE_SCENE` defaults to `0`. Set it to `1` to keep the
GLES scene between frames. The moving selection bar needs it, but it affects
all drawing and may not be faster. The bar itself is then switched on or off
in the Animations menu, which GLES images install.

Use separate framebuffer and GLES build directories. Do not enable this
layer together with the older `meta-egl-experimental` layer: both modify
the Enigma2 recipe and launcher.

The layer has not yet been validated in a clean checkout of this repository.
