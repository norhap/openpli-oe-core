NORHAP_WSCAN_SOURCE ?= "${TOPDIR}/../sources/w_scan-20210218.tar.bz2"
SRC_URI = "file://${NORHAP_WSCAN_SOURCE}"
SRC_URI[sha256sum] = "4a8dc6bb348f5655214436290502775a0020b76ffbcf792ee789b1b90faa4b13"
CFLAGS:append = " -std=gnu11"
