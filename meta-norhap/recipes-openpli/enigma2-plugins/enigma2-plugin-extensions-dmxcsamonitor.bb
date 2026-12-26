SUMMARY = "Monitor for the dmxcsa kernel module"
DESCRIPTION = "Displays dmxcsa status and can configure module parameters."
LICENSE = "LicenseRef-DmxcsaMonitor"
LIC_FILES_CHKSUM = "file://LICENSE;md5=a7127876eb19f62a396452207cd46a0e"
NO_GENERIC_LICENSE[LicenseRef-DmxcsaMonitor] = "LICENSE"

# The upstream license permits use on own devices but restricts distribution.
inherit allarch python3-compileall

PV = "1.1.0"
SRC_URI = "git://github.com/oe-alliance-kernels/dmxcsa-modules.git;protocol=https;branch=master;destsuffix=${BP}"
SRCREV = "35468dd429a995f5522daad7ce9908e3c92f70ce"

S = "${UNPACKDIR}/${BP}/plugin"
B = "${WORKDIR}/build"

DEPENDS = "gettext-native"
RDEPENDS:${PN} = "enigma2 python3-core python3-math"

PLUGINDIR = "${libdir}/enigma2/python/Plugins/Extensions/DmxcsaMonitor"

do_compile() {
	for po in ${S}/po/*.po; do
		lang=$(basename "$po" .po)
		install -d "${B}/locale/$lang/LC_MESSAGES"
		msgfmt -o "${B}/locale/$lang/LC_MESSAGES/DmxcsaMonitor.mo" "$po"
	done
}

do_install() {
	install -d "${D}${PLUGINDIR}/images"
	install -m 0644 ${S}/*.py ${S}/plugin.png ${S}/LICENSE "${D}${PLUGINDIR}/"
	install -m 0644 ${S}/images/*.png "${D}${PLUGINDIR}/images/"
	cp -r --no-preserve=ownership "${B}/locale" "${D}${PLUGINDIR}/"
}

FILES:${PN} = "${PLUGINDIR}"
