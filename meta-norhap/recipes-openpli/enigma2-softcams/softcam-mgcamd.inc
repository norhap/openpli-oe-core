# To create a softcam:
# - install binary to /usr/bin/
# - install other stuff wherever you need it
# - fill in (mandatory)
#   CAMNAME: Name of softcam, preferably matches /usr/bin name
# - fill in (optional)
#   CAMSTART: Command to start the softcam, default to /usr/bin/${CAMNAME}
#   CAMSTOP: Command to stop the softcam, default to killall ${CAMNAME}
# Instead of CAMSTART/CAMSTOP, you can create an init.d script called init.${CAMNAME}

LICENSE = "CLOSED"

RDEPENDS:${PN} += "softcam-support"
INSANE_SKIP:${PN} += "already-stripped"

CAMLINK = "/etc/init.d/softcam"
CAMPATH = "/etc/init.d/softcam.${CAMNAME}"

CAMSTART ?= "sleep 2 ; start-stop-daemon -S -b -x /usr/bin/env LD_PRELOAD=/usr/local/lib/libcrypto.so.1.0.0 /usr/bin/${CAMNAME}"
CAMSTOP  ?= "exec start-stop-daemon -K -R 2 -x /usr/bin/${CAMNAME}"

# Generate a simplistic standard init script
# (sorry for the sleep 1, but start-stop-daemon -R does not work as advertised)
do_compile:append () {
	if [ ! -f init.${CAMNAME} ]
	then
		cat > init.${CAMNAME} << EOF
#!/bin/sh
case "\$1" in
start)
	rm -rf /tmp/ecm0.info /tmp/ecm.info /tmp/ecm1.info 2>/dev/null
	${CAMSTART}
	;;
stop)
	${CAMSTOP}
	sleep 1
	killall -9 ${CAMNAME} 2>/dev/null
	rm -rf /tmp/ecm0.info /tmp/ecm.info /tmp/ecm1.info 2>/dev/null
	;;
restart|reload)
	\$0 stop
	sleep 2
	\$0 start
	;;
version)
	echo "${PV}"
	;;
info)
	echo "${CAMNAME} ${PV}"
	;;
*)
	echo "Usage: $0 start|stop|restart|version|info"
	exit 1
	;;
esac
exit 0
EOF

	fi
}

# Install routine, should be ok for most cams.
do_install:append () {
	install -d ${D}${sysconfdir}/init.d
	install -m 755 ${S}/init.${CAMNAME} ${D}${sysconfdir}/init.d/softcam.${CAMNAME}
}

# Stop this cam (if running), and move softlink to None if we're the current cam
pkg_prerm:${PN}:prepend () {
	if [ "x$D" == "x" ]; then
		${CAMPATH} stop 2>/dev/null || true
	fi
	OLDLINK="`readlink -f $D${CAMLINK}`" 2>/dev/null
	if [ "${OLDLINK}" == "$D${CAMPATH}" -a -f $D${CAMLINK}.None ]
	then
		echo "${CAMNAME} was selected, now selecting None as softcam"
		rm -f "$D${CAMLINK}"
		ln -s "softcam.None" "$D${CAMLINK}"
	fi
	exit 0
}
