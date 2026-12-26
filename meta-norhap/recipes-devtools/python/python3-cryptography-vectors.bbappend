DEPENDS += "python3-uv-build-native"

do_compile:prepend() {
    sed -i 's/uv_build>=0.7.19,<0.11.0/uv_build>=0.7.19/' ${WORKDIR}/sources/cryptography_vectors-${PV}/pyproject.toml
}
