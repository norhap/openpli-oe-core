SUMMARY = "PBKDF2 password-based key derivation"
HOMEPAGE = "https://pypi.org/project/pbkdf2/"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://pbkdf2.py;md5=aafdc003eeebc03e9f747b24b9421408"

SRC_URI[sha256sum] = "ac6397369f128212c43064a2b4878038dab78dab41875364554aaf2a684e6979"

inherit pypi setuptools3

RDEPENDS:${PN} += " python3-netclient"
