require openpli-image.bb

WIFI_DRIVERS = " \
	firmware-carl9170 \
	firmware-htc7010 \
	firmware-htc9271 \
	firmware-rt2870 \
	firmware-rt73 \
	firmware-rtl8712u \
	firmware-rtl8188eu \
	firmware-rtl8192cu \
	firmware-zd1211 \
	\
	kernel-module-8192eu \
	kernel-module-ath9k-htc \
	kernel-module-carl9170 \
	kernel-module-r8712u \
	kernel-module-rt2500usb \
	kernel-module-rt2800usb \
	kernel-module-rt73usb \
	kernel-module-rtl8187 \
	kernel-module-rtl8192cu \
	kernel-module-zd1211rw \
	"

ENIGMA2_PLUGINS = " \
	enigma2-plugin-extensions-autobackup \
	enigma2-plugin-extensions-autotimer \
	enigma2-plugin-extensions-cacheflush \
	enigma2-plugin-extensions-cutlisteditor \
	enigma2-plugin-extensions-enigmaweather \
	enigma2-plugin-extensions-epgimport \
	enigma2-plugin-extensions-epgrefresh \
	enigma2-plugin-extensions-epgsearch \
	enigma2-plugin-extensions-graphmultiepg \
	enigma2-plugin-extensions-historyzapselector \
	enigma2-plugin-extensions-imdb \
	enigma2-plugin-extensions-iptosat \
	enigma2-plugin-extensions-mediaplayer \
	enigma2-plugin-extensions-mediascanner \
	enigma2-plugin-extensions-moviecut \
	enigma2-plugin-extensions-openwebif \
	enigma2-plugin-extensions-pictureplayer \
	enigma2-plugin-extensions-plutotv \
	enigma2-plugin-extensions-weatherplugin \
	enigma2-plugin-extensions-xtraevents \
	enigma2-plugin-extensions-youtube \
	enigma2-plugin-skins-octetfhd \
	\
	enigma2-plugin-systemplugins-autobouquetsmaker \
	enigma2-plugin-systemplugins-fastscan \
	enigma2-plugin-systemplugins-hotplug \
	enigma2-plugin-systemplugins-devicemanager \
	enigma2-plugin-systemplugins-networkbrowser \
	enigma2-plugin-systemplugins-networkwizard \
	enigma2-plugin-systemplugins-osdpositionsetup \
	enigma2-plugin-systemplugins-positionersetup \
	enigma2-plugin-systemplugins-satfinder \
	enigma2-plugin-systemplugins-softwaremanager \
	enigma2-plugin-systemplugins-videomode \
	enigma2-plugin-systemplugins-videotune \
	enigma2-plugin-systemplugins-weathercomponenthandler \
	enigma2-plugin-skincomponents-weathercomponent \
	\
	${@bb.utils.contains_any('MACHINE', 'gbip4k gbtrio4k', 'enigma2-plugin-systemplugins-gigabluevfdcontrol', '', d)} \
	${@bb.utils.contains_any('MACHINE', 'gbip4k gbtrio4k', 'enigma2-plugin-systemplugins-gigabluevfdcontrol', '', d)} \
	${@bb.utils.contains("MACHINE_FEATURES", "3dtv", "enigma2-plugin-systemplugins-osd3dsetup" , "", d)} \
	${@bb.utils.contains("MACHINE_FEATURES", "dvb-c", "enigma2-plugin-systemplugins-cablescan" , "", d)} \
	${@bb.utils.contains("MACHINE_FEATURES", "wlan", "enigma2-plugin-systemplugins-wirelesslan", "", d)} \
	\
	${@bb.utils.contains('OPENPLI_FEATURES', 'ci', 'enigma2-plugin-systemplugins-commoninterfaceassignment', '', d)} \
	${@bb.utils.contains('OPENPLI_FEATURES', 'dvd', 'enigma2-plugin-extensions-cdinfo enigma2-plugin-extensions-dvdplayer', '', d)} \
	${@bb.utils.contains('OPENPLI_FEATURES', 'fan', 'enigma2-plugin-systemplugins-tempfancontrol', '', d)} \
	${@bb.utils.contains('OPENPLI_FEATURES', '7seg', 'enigma2-plugin-systemplugins-vfdcontrol', '', d)} \
	"

DEPENDS += " \
	enigma2 \
	enigma2-plugins \
	enigma2-locale-meta \
	package-index \
	"

IMAGE_INSTALL += " \
	aio-grab \
	autofs \
	boxbranding \
	cronie \
	curl \
	dhrystone \
	enigma-info \
	enigma2 \
	enigma2-locale-meta \
	enigma2-plugin-fonts-dejavu \
	libavahi-client \
	mhw2timer \
	ntfs-3g \
	oe-alliance-remote \
	openresolv \
	openvision-core-plugin \
	settings-autorestore \
	sntp \
	streambench \
	timezone-xml \
	${ENIGMA2_PLUGINS} \
	\
	${WIFI_DRIVERS} \
	\
	${@bb.utils.contains_any('MACHINE', 'vuuno vuduo vuultimo vusolo vusolo2 vuduo2 vusolose vuzero vuuno4k vuuno4kse vuzero4k vuultimo4k vusolo4k vuduo4k vuduo4kse', 'vuplus-tuner-turbo', '', d)} \
	${@bb.utils.contains_any('MACHINE', 'vusolo2 vuduo2 vusolose vuzero vuuno4k vuuno4kse vuzero4k vuultimo4k vusolo4k vuduo4k vuduo4kse', 'vuplus-tuner-turbo2', '', d)} \
	${@bb.utils.contains_any('MACHINE', 'vuuno4kse vuultimo4k vuduo4k vuduo4kse', 'vuplus-hdmi-in-helper', '', d)} \
	\
	${@bb.utils.contains_any('MACHINE', 'vuuno4k vuuno4kse vusolo4k vuultimo4k vuduo4k vuduo4kse', 'enigma2-plugin-systemplugins-fastchannelchange', '', d)} \
	\
	${@bb.utils.contains_any('MACHINE', 'vuuno4k vuuno4kse vusolo4k vuultimo4k vuduo4k vuduo4kse gbue4k gbquad4k', 'enigma2-plugin-extensions-quadpip', '', d)} \
	\
	${@bb.utils.contains_any('MACHINE', 'vuuno4k vuuno4kse vusolo4k vuultimo4k vuduo4k vuduo4kse gbue4k gbquad4k', 'enigma2-plugin-extensions-minitv', '', d)} \
	\
	${@bb.utils.contains_any('MACHINE_FEATURES', 'ctrlrc', 'enigma2-plugin-systemplugins-remotecontrolcode', '', d)} \
	${@bb.utils.contains_any('MACHINE', 'gbip4k gbtrio4k', 'enigma2-plugin-systemplugins-gigabluevfdcontrol', '', d)} \
	${@bb.utils.contains_any('MACHINE', 'gbquad4k gbue4k', 'kernel-module-8812au', '', d)} \
	${@bb.utils.contains_any('MACHINE', 'gbquad4k gbue4k', 'enigma2-plugin-systemplugins-wirelesslan', '', d)} \
	${@bb.utils.contains("MACHINE_FEATURES", "videoenhancement", "enigma2-plugin-systemplugins-videoenhancement", "", d)} \
	\
	${@bb.utils.contains("MACHINE_FEATURES", "chromium", "enigma2-plugin-extensions-chromium", "", d)} \
	${@bb.utils.contains("MACHINE_FEATURES", "transcoding", "enigma2-plugin-systemplugins-transcodingsetup", "", d)} \
	${@bb.utils.contains("MACHINE_FEATURES", "streamproxy", "streamproxy", "", d)} \
	${@bb.utils.contains_any('MACHINE_FEATURES', 'blindscan-dvbs blindscan', "enigma2-plugin-systemplugins-blindscan", "", d)} \
	${@bb.utils.contains('MACHINE_FEATURES', 'inibt', 'enigma2-plugin-extensions-btdevicesmanager', '', d)} \
	\
	${@bb.utils.contains('OPENPLI_FEATURES', 'dvd', 'cdtextinfo', '', d)} \
	"

IMAGE_INSTALL:append = " dmxcsa"	
export IMAGE_BASENAME = "norhap-enigma2"
