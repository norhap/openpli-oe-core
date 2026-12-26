
DESCRIPTION = "periodicaly flushing cache"

require conf/license/license-gplv2.inc

require recipes-openpli/e2openplugins/openplugins-replace-pli.inc

inherit gitpkgv ${@bb.utils.contains("python3", "python", "setuptools3-openplugins", "setuptools3-openplugins", d)} gettext

FILESEXTRAPATHS:prepend := "${THISDIR}/enigma2-plugin-extensions-cacheflush:"

SRC_URI = "git://github.com/E2OpenPlugins/e2openplugin-CacheFlush.git;protocol=https;branch=python3 \ 
           file://cacheflush-pyrhon3.patch \
"

FILES:${PN}-src += "\
	${libdir}/enigma2/python/Plugins/Extensions/CacheFlush/*.py \
"
