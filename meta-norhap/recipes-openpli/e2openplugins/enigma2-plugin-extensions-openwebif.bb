MODULE = "OpenWebif"
DESCRIPTION = "Control your receiver with a browser"
LICENSE = "GPL-3.0-only"
LIC_FILES_CHKSUM = "file://README;firstline=10;lastline=12;md5=eb66cb719ed579d6523cf9c3e000d811"
PACKAGE_ARCH = "${MACHINE_ARCH}"

DEPENDS = "python3-cheetah-native"

RDEPENDS:${PN} = "\
	aio-grab \
	python3-cheetah \
	python3-compression \
	python3-ipaddress \
	python3-json \
	python3-misc \
	python3-numbers \
	python3-pyopenssl \
	python3-pprint \
	python3-shell \
	python3-twisted-web \
	python3-unixadmin \
	"

inherit gitpkgv setuptools3-openplugins gettext

PV = "2.2+git${SRCPV}"
PKGV = "2.2+git${GITPKGV}"

SRCREV = "${AUTOREV}"
SRCREV_FORMAT = "${MODULE}_extrarcmodels"
SRCREV_extrarcmodels_pn:${PN} = "${AUTOREV}"

FILES:${PN}-src += "\
	${libdir}/enigma2/python/Plugins/Extensions/OpenWebif/*.py \
	${libdir}/enigma2/python/Plugins/Extensions/OpenWebif/*/*.py \
	${libdir}/enigma2/python/Plugins/Extensions/OpenWebif/*/*/*.py \
	${libdir}/enigma2/python/Plugins/Extensions/OpenWebif/*/*/*/*.py \
	${libdir}/enigma2/python/Plugins/Extensions/OpenWebif/*/*/*/*/*.py \
	${libdir}/enigma2/python/Plugins/Extensions/OpenWebif/*/*/*/*/*/*.py \
	${libdir}/enigma2/python/Plugins/Extensions/OpenWebif/*/*/*/*/*/*/*.py \
	${libdir}/enigma2/python/Plugins/Extensions/OpenWebif/*/*/*/*/*/*/*/*.py \
	"

SRC_URI = "\
	git://github.com/oe-alliance/OpenWebif.git;protocol=https;branch=main \
	git://github.com/norhap/extra_rc_models.git;protocol=https;destsuffix=extra_rc_models;name=extrarcmodels;branch=python3 \
	file://setuptools-auto-discovery.patch \	
	"

do_configure:prepend() {
	for i in $(find "${UNPACKDIR}/extra_rc_models/webif" -maxdepth 1 -type f -name "*.png")
	do
		cp -f "${i}" "${S}/plugin/public/images/boxes/"
	done
	for i in $(find "${UNPACKDIR}/extra_rc_models/webif" -maxdepth 1 -type f -name "*.html")
	do
		mkdir -p "${S}/plugin/public/static/remotes"
		cp -f "${i}" "${S}/plugin/public/static/remotes/"
	done
	for i in $(find "${UNPACKDIR}/extra_rc_models" -maxdepth 1 -type f -name "*.png")
	do
		cp -f "${i}" "${S}/plugin/public/images/remotes/"
	done
	cp -f "${UNPACKDIR}/extra_rc_models/webif/owibranding.py" "${S}/plugin/controllers/models/"
}
		
# Just a quick hack to "compile" it
do_compile() {
	cheetah-compile -R --nobackup ${S}/plugin
	python3 -m compileall ${S}	
}

PLUGINPATH = "${libdir}/enigma2/python/Plugins/Extensions/${MODULE}"

do_install:append() {
	install -d ${D}${PLUGINPATH}
	cp -r ${S}/plugin/* ${D}${PLUGINPATH}
	chmod a+rX ${D}${PLUGINPATH}
}

FILES:${PN} = "${PLUGINPATH}"

python do_cleanup () {
    # contains: MACHINE, box image, remote image, remote map
    boxtypes = [
        ('dm800', 'dm800.jpg', 'dm_normal.png', 'dmm.html'),
        ('dm500hd', 'dm500hd.png', 'dm_normal.png', 'dmm.html'),
        ('dm500hdv2', 'dm500hd.png', 'dm_normal.png', 'dmm.html'),
        ('dm7020hd', 'dm7020hd.png', 'dmm2.png', 'dmm2.html'),
        ('dm7020hdv2', 'dm7020hd.png', 'dmm2.png', 'dmm2.html'),
        ('dm8000', 'dm8000.png', 'dmm1.png', 'dmm1.html'),
        ('dm800se', 'dm800se.png', 'dm_normal.png', 'dmm.html'),
        ('dm800sev2', 'dm800se.png', 'dm_normal.png', 'dmm.html'),
        ('dm7080', 'dm7080.png', 'dmm2.png', 'dmm2.html'),
        ('dm520', 'dm520.png', 'dmm2.png', 'dmm2.html'),
        ('dm820', 'dm820.png', 'dmm2.png', 'dmm2.html'),
        ('dm900', 'dm900.png', 'dmm2.png', 'dmm2.html'),
        ('dm920', 'dm900.png', 'dmm2.png', 'dmm2.html'),
        ('xpeedlx3', 'xpeedlx3.png', 'xpeedlx3.png', 'xpeedlx3.html'),
        ('atemionemesis', 'atemionemesis.png', 'atemionemesis-rear.png', 'atemionemesis-flashing.png', 'ini4.png', 'ini4.html'),
        ('sezammarvel', 'sezammarvel.png', 'sezammarvel.png', 'sezammarvel.html'),
        ('mbultra', 'mbultra.png', 'mbultra.png', 'mbultra.html'),
        ('ventonhdx', 'ventonhdx.png', 'ventonhdx.png', 'ventonhdx.html'),
        ('mbmini', 'mbmini.png', 'mbmini.png', 'mbmini.html'),
        ('dinobot4kse', 'u5pvr.png', 'u5pvr.png', 'u5pvr.html'),
        ('ferguson4k', 'u5pvr.png', 'u5pvr.png', 'u5pvr.html'),
        ('osmega', 'osmega.png', 'osmini.png', 'osmini.html'),
        ('osmini', 'osmini.png', 'osmini.png', 'osmini.html'),
        ('osminiplus', 'osminiplus.png', 'osmini.png', 'osmini.html'),
        ('osmio4k', 'osmio4k.png', 'edision4.png', 'edision4.html'),
        ('osnino', 'osnino.png', 'edision1.png', 'edision1.html'),
        ('osninoplus', 'osninoplus.png', 'edision2.png', 'edision2.html'),
        ('osninopro', 'osninopro.png', 'edision3.png', 'edision3.html'),
        ('osmio4kplus', 'osmio4kplus.png', 'osmio4kplus-rear.png', 'osmio4kplus-flashing.png', 'edision3.png', 'edision3.html'),
        ('formuler1', 'formuler1.png', 'formuler1.png', 'formuler1.html'),
        ('formuler3', 'formuler3.png', 'formuler1.png', 'formuler1.html'),
        ('formuler4', 'formuler4.png', 'formuler1.png', 'formuler1.html'),
        ('formuler4turbo', 'formuler4turbo.png', 'formuler1.png', 'formuler1.html'),
        ('gbquad4k', 'gbquad4k.png', 'gb7252.png', 'gb7252.html'),
        ('gbue4k', 'gbue4k.png', 'gb7252.png', 'gb7252.html'),
        ('gbtrio4k', 'gbtrio4k.png', 'gbtrio4k-rear.png', 'gbtrio4k-flashing.png', 'gb4.png', 'gb4.html'),
        ('gbip4k', 'gbip4k.png', 'gbip4k-rear.png', 'gbip4k-flashing.png', 'gb4.png', 'gb4.html'),
        ('sf8008', 'sf8008.png', 'sf8008t.png', 'sf8008s.png', 'sf8008-rear.png', 'sf8008t-rear.png', 'sf8008s-rear.png', 'sf8008-flashing.png', 'sf8008t-flashing.png', 'sf8008s-flashing.png', 'octagon1.png', 'octagon1.html'),
        ('ustym4kpro', 'ustym4kpro.png', 'ustym4kprotwin.png', 'ustym4kpro-rear.png', 'ustym4kprotwin-rear.png', 'ustym4kpro-flashing.png', 'ustym4kprotwin-flashing.png', 'uclan.png', 'uclan.html'),
        ('sf8008m', 'sf8008m.png', 'sf8008-rear.png', 'sf8008-flashing.png', 'octagon1.png', 'octagon1.html'),
        ('hd11', 'hd11.png', 'hd1x00.png', 'hd1x00.html'),
        ('hd1100', 'hd1100.png', 'hd1x00.png', 'hd1x00.html'),
        ('hd1200', 'hd1200.png', 'hd1x00.png', 'hd1x00.html'),
        ('hd1265', 'hd1265.png', 'hd1x00.png', 'hd1x00.html'),
        ('hd1500', 'hd1500.png', 'hd1x00.png', 'hd1x00.html'),
        ('hd2400', 'hd2400.png', 'hd2400.png', 'hd2400.html'),
        ('hd500c', 'hd500c.png', 'hd1x00.png', 'hd1x00.html'),
        ('hd51', 'hd51.png', 'hd51-rear.png', 'hd51-flashing.png', 'hd1x00.png', 'hd1x00.html'),
        ('hd530c', 'hd530c.png', 'hd1x00.png', 'hd1x00.html'),
        ('hd60', 'hd60.png', 'hd60.png', 'hd60.html'), 
        ('vs1000', 'vs1000.png', 'vs1x00.png', 'vs1x00.html'),
        ('vs1500', 'vs1500.png', 'vs1x00.png', 'vs1x00.html'),
        ('et1x000', 'et11000.png', 'et7000mini.png', 'et7000mini.html'),
        ('et7000mini', 'et7000mini.png', 'et7000mini.png', 'et7000mini.html'),
        ('mbmicro', 'mbmicro.png', 'miraclebox2.png', 'miraclebox2.html'),
        ('mbmicrov2', 'mbmicrov2.png', 'miraclebox2.png', 'miraclebox2.html'),
        ('mbtwinplus', 'mbtwinplus.png', 'miraclebox2.png', 'miraclebox2.html'),
        ('alphatriplehd', 'alphatriplehd.png', 'alphatriplehd.png', 'alphatriplehd.html'),
        ('spycat', 'spycat.png', 'spycat.png', 'spycat.html'),
        ('spycat4kmini', 'spycat4kmini.png', 'spycat.png', 'spycat.html'),
        ('spycatmini', 'spycatmini.png', 'spycat.png', 'spycat.html'),
        ('spycatminiplus', 'spycatminiplus.png', 'spycat.png', 'spycat.html'),
        ('vuduo', 'duo.png', 'vu_normal.png', 'vu_normal.html'),
        ('vuduo2', 'vuduo2.png', 'vuduo2-rear.png', 'vuduo2-flashing.png', 'vu4.png', 'vu4.html'),
        ('vusolo', 'solo.png', 'vu_normal.png', 'vu_normal.html'),
        ('vusolo2', 'solo2.png', 'vu_normal.png', 'vu_normal.html'),
        ('vusolo4k', 'solo4k.png', 'vu_normal.png', 'vu_normal.html'),
        ('vusolose', 'solose.png', 'vu_normal.png', 'vu_normal.html'),
        ('vuultimo', 'ultimo.png', 'vu_ultimo.png', 'vu_ultimo.html'),
        ('vuuno', 'uno.png', 'vu_normal.png', 'vu_normal.html'),
        ('vuuno4k', 'vuuno4k.png', 'vuuno4k-rear.png', 'vuuno4k-flashing.png', 'vu2.png', 'vu2.html'),
        ('vuzero', 'zero.png', 'vu_normal.png', 'vu_normal.html'),
        ('vuuno4kse', 'vuuno4kse.png', 'vuuno4kse-rear.png', 'vuuno4kse-flashing.png', 'vu6.png', 'vu6.html'),
        ('vuzero4k', 'vuzero4k.png', 'vuzero4k-rear.png', 'vuzero4k-flashing.png', 'vu6.png', 'vu6.html'),
        ('vuduo4k', 'vuduo4k.png', 'vuduo4k-rear.png', 'vuduo4k-flashing.png', 'vu6.png', 'vu6.html'),
        ('vuduo4kse', 'vuduo4kse.png', 'vuduo4kse-rear.png', 'vuduo4kse-flashing.png', 'vu6.png', 'vu6.html'),
        ('vuduo4klite', 'vuduo4klite.png', 'vuduo4klite-rear.png', 'vuduo4klite-flashing.png', 'vu6.png', 'vu6.html'),  
        ('vuultimo4k', 'vuultimo4k.png', 'vuultimo4k-rear.png', 'vuultimo4k-flashing.png', 'vu6.png', 'vu6.html'),
        ('wetekplay', 'wetekplay.png', 'wetekplay.png', 'wetekplay.html'),
        ('xp1000', 'xp1000.png', 'xp_rc14_normal.png', 'xp1000.html'),
        ('xpeedc', 'xpeedlx.png', 'xpeedlx.png', 'xpeedlx.html'),
        ('fusionhd', 'fusionhd.png', 'fusionhd.png', 'fusionhd.html'),
        ('fusionhdse', 'fusionhdse.png', 'fusionhdse.png', 'fusionhdse.html'),
        ('galaxy4k', 'galaxy4k.png', 'galaxy4k.png', 'galaxy4k.html'),
        ('purehd', 'purehd.png', 'purehd.png', 'purehd.html'),
        ('purehdse', 'purehdse.png', 'purehd.png', 'purehd.html'),
        ('revo4k', 'revo4k.png', 'revo4k.png', 'revo4k.html'),
        ('et10000', 'et10000.png', 'et8000.png', 'et8000.html'),
        ('et4x00', 'et4x00.png', 'et_rc13_normal.png', 'et4x00.html'),
        ('et5x00', 'et5x00.png', 'et_rc5_normal.png', 'et5x00.html'),
        ('et6x00', 'et6x00.png', 'et_rc5_normal.png', 'et5x00.html'),
        ('et7x00', 'et7x00.png', 'et7x00.png', 'et7x00.html'),
        ('et9x00', 'et9x00.png', 'et_rc7_normal.png', 'et9x00.html'),
        ('et6500', 'et6500.png', 'et6500.png', 'et6500.html'),
        ('et7000', 'et7000.png', 'et7x00.png', 'et7x00.html'),
        ('et7500', 'et7000.png', 'et7x00.png', 'et7x00.html'),
        ('et8000', 'et8000.png', 'et8000.png', 'et8000.html'),
        ('et8500', 'et8500.png', 'et8000.png', 'et8000.html'),
        ('h3', 'h3.png', 'h3.png', 'h3.html'),
        ('h4', 'h4.png', 'h3.png', 'h3.html'),
        ('h5', 'h5.png', 'h3.png', 'h3.html'),
        ('h6', 'h5.png', 'h3.png', 'h3.html'),
        ('h7', 'h7.png', 'h3.png', 'h3.html'),
        ('h9', 'h9.png', 'h9.png', 'h9.html'),
        ('h17', 'h17.png', 'h17-rear.png', 'h17-flashing.png', 'zgemma7.png', 'zgemma7.html'),  
        ('i55', 'i55.png', 'i55.png', 'i55.html'),
        ('i55plus', 'i55plus.png', 'h3.png', 'h3.html'),
        ('h9combo', 'h9combo.png', 'h3.png', 'h3.html'),
        ('lc', 'lc.png', 'sh1.png', 'sh1.html'),
        ('sh1', 'sh1.png', 'sh1.png', 'sh1.html'),
        ('vipercombo', 'vipercombo.png', 'amiko.png', 'amiko.html'),
        ('vipercombohdd', 'vipercombohdd.png', 'amiko1.png', 'amiko1.html'),
        ('viperslim', 'viperslim.png', 'viperslim.png', 'viperslim.html'),
        ('vipert2c', 'vipert2c.png', 'amiko.png', 'amiko.html'),
        ('lunix3-4k', 'lunix3-4k.png', 'qviart.png', 'qviart.html'),
        ('lunix', 'lunix.png', 'qviart.png', 'qviart.html'),
        ('lunix4k', 'lunix4k.png', 'lunix4k.png', 'lunix4k.html'),
        ('e4hd', 'e4hd.png', 'e4hd.png', 'e4hd.html'),
        ('spark', 'spark.jpg', 'spark.png', 'spark.html'),
        ('spark7162', 'spark7162.jpg', 'spark.png', 'spark7162.html'),
        ('multibox', 'multibox.png', 'multibox.png', 'multibox.html'),
    ]

    import os

    pluginpath = "%s%s" % (d.getVar('D', True), d.getVar('PLUGINPATH', True))
    images = "%s/public/images/" % pluginpath
    keymaps = "%s/public/static/" % pluginpath

    target_box = 'unknown.png'
    target_box2 = ''
    target_box3 = ''
    target_boxtrasero = ''
    target_boxtrasero2 = ''
    target_boxtrasero3 = ''
    target_flashing = ''
    target_flashing2 = ''
    target_flashing3 = ''
    target_remote = 'ow_remote.png'
    target_keymap = ''
    exception = ''

    for x in boxtypes:
        if x[0] == d.getVar('MACHINE', True) and x[0] not in ('sf8008', 'ustym4kpro'):
            target_box = x[1]
            target_boxtrasero = x[2]
            target_flashing = x[3]
            target_remote = x[4]
            target_keymap = x[5]
            break
             
        if x[0] == d.getVar('MACHINE', True) and x[0] == 'ustym4kpro':
            target_box = x[1]
            target_box2 = x[2]
            target_boxtrasero = x[3]
            target_boxtrasero2 = x[4]
            target_flashing = x[5]
            target_flashing2 = x[6]
            target_remote = x[7]
            target_keymap = x[8]
            break
            
        if x[0] == d.getVar('MACHINE', True) and x[0] == 'sf8008':
            target_box = x[1]
            target_box2 = x[2]
            target_box3 = x[3]
            target_boxtrasero = x[4]
            target_boxtrasero2 = x[5]
            target_boxtrasero3 = x[6]
            target_flashing = x[7]
            target_flashing2 = x[8]
            target_flashing3 = x[9]
            target_remote = x[10]
            target_keymap = x[11]
            break

    for root, dirs, files in os.walk(images + 'boxes', topdown=False):
        for name in files:
            if target_box != name and target_box2 != name and target_box3 != name and name != 'unknown.png' and exception != name and target_boxtrasero != name and target_boxtrasero2 != name and target_boxtrasero3 != name and target_flashing != name and target_flashing2 != name and target_flashing3 != name:
                os.remove(os.path.join(root, name))

    for root, dirs, files in os.walk(images + 'remotes', topdown=False):
        for name in files:
            if target_remote != name and name != 'ow_remote.png' and exception != name:
                os.remove(os.path.join(root, name))

    for root, dirs, files in os.walk(keymaps + 'remotes', topdown=False):
        for name in files:
            if target_keymap != name:
                os.remove(os.path.join(root, name))
}

addtask do_cleanup after do_populate_sysroot before do_package


SETUPTOOLS_INSTALL_ARGS = "--root=${D} --install-lib=${libdir}/enigma2/python/Plugins"

RREPLACES:${PN} = "enigma2-plugin-extensions-openwebif"
RCONFLICTS:${PN} = "enigma2-plugin-extensions-openwebif"
RPROVIDES:${PN} =+ "enigma2-plugin-extensions-openwebif"

PACKAGES =+ "${PN}-vxg ${PN}-vti-theme"
DESCRIPTION:${PN}-vxg = "Adds Google Chrome support to OpenWebif's WebTV"
DESCRIPTION:${PN}-vti-theme = "VTI theme files"
FILES:${PN}-vxg = "${libdir}/enigma2/python/Plugins/Extensions/OpenWebif/public/vxg"
FILES:${PN}-vti-theme = "\
			${libdir}/enigma2/python/Plugins/Extensions/OpenWebif/public/themes/absb \
			${libdir}/enigma2/python/Plugins/Extensions/OpenWebif/controllers/views/responsive \
			"
RDEPENDS:${PN}-vxg =+ "${PN}"
RDEPENDS:${PN}-vti-theme =+ "${PN}"
RREPLACES:${PN}-vxg = "enigma2-plugin-extensions-openwebif-vxg"
RCONFLICTS:${PN}-vxg = "enigma2-plugin-extensions-openwebif-vxg"
RPROVIDES:${PN}-vxg =+ "enigma2-plugin-extensions-openwebif-vxg"
