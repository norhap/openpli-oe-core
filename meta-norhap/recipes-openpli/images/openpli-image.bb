require conf/license/openpli-gplv2.inc

inherit image

DEPENDS += " \
	zip-native \
	"

IMAGE_INSTALL = "\
	${ROOTFS_PKGMANAGE} \
	3rd-party-feed-configs \
	avahi-daemon \
	ca-certificates \
	distro-feed-configs \
	dropbear \
	dvb-apps \
	e2fsprogs-e2fsck \
	e2fsprogs-mke2fs \
	e2fsprogs-tune2fs \
	fakelocale \
	fuse-exfat \
	kernel-module-8192eu \
	modutils-loadscript \
	openpli-bootlogo \
	openssh-sftp \
	openssh-sftp-server \
	opkg \
	packagegroup-base \
	packagegroup-core-boot \
	parted \
	python3-image \
	python3-ipaddress \
	python3-netifaces \
	python3-pillow \
	python3-pysmb \
	python3-pyusb \
	python3-wifi \
	python3-treq \
	python3-youtube-dl \
        rtmpdump \
	samba-base \
	sdparm \
	tuxbox-common \
	tzdata \
	volatile-media \
	vsftpd \
	v4l-utils \
	"

IMAGE_INSTALL:append:libc-glibc = " glibc-binary-localedata-en-gb"

export IMAGE_BASENAME = "norhap"
IMAGE_LINGUAS = ""
IMAGE_FEATURES += "package-management"

# Remove the mysterious var/lib/opkg/lists that appears to be the result
# of the installer that populates the rootfs. I wanted to call this
# rootfs:remove_opkg_leftovers but that fails to parse.
removeopkgleftovers() {
	rm -r ${IMAGE_ROOTFS}/var/lib/opkg/lists
}

# Some features in image.bbclass we do NOT want, so override them
# to be empty. We want to log in as root, but NOT via SSH. So we want
# to live without debug-tweaks...
zap_root_password () {
	true
}

ssh_allow_empty_password () {
	true
}

license_create_manifest() {
}

ROOTFS_POSTPROCESS_COMMAND += "removeopkgleftovers; "
