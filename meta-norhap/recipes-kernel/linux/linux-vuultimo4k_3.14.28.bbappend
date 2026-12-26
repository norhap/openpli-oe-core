do_configure:prepend() {
    [ -f "${UNPACKDIR}/defconfig" ] || bbfatal "Missing Vu+ kernel defconfig"
    for config in "${UNPACKDIR}/defconfig" "${B}/.config"; do
        if [ ! -f "$config" ]; then
            continue
        fi
        for option in CONFIG_TUN CONFIG_IPV6; do
            grep -q "^$option=[my]$" "$config" || bbfatal "$option is missing in $config"
        done
        sed -i -e 's/^CONFIG_TUN=m$/CONFIG_TUN=y/' \
               -e 's/^CONFIG_IPV6=m$/CONFIG_IPV6=y/' "$config"
    done
}
