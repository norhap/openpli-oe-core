SRC_URI:remove = "git://github.com/lwfinger/rtw8852cu.git;protocol=https;branch=main"
SRC_URI:append = " git://github.com/lwfinger/rtw8852cu.git;protocol=https;branch=main;destsuffix=s"
UNPACKDIR = "${WORKDIR}/u"
S = "${UNPACKDIR}/s"
