inherit deploy

do_deploy() {
	install -d ${DEPLOY_DIR_IMAGE}
	if [ -f splash480.bmp ]; then
		if [ -f "${DEPLOY_DIR_IMAGE}/${BOOTLOGO_FILENAME}" ]; then
			echo "File exists!"
		else
			cp -f splash480.bmp ${DEPLOY_DIR_IMAGE}/${BOOTLOGO_FILENAME}
		fi
	fi
	if [ -f splash576.bmp ]; then
		if [ -f "${DEPLOY_DIR_IMAGE}/${BOOTLOGO_FILENAME}" ]; then
			echo "File exists!"
		else
			cp -f splash576.bmp ${DEPLOY_DIR_IMAGE}/${BOOTLOGO_FILENAME}
		fi
	fi
	if [ -f logo.img ]; then
		if [ -f "${DEPLOY_DIR_IMAGE}/${BOOTLOGO_FILENAME}" ]; then
			echo "File exists!"
		else
			cp -f logo.img ${DEPLOY_DIR_IMAGE}/logo-${DISTRO_NAME}.img
		fi
	fi
	if [ -f lcdsplash220.bmp ]; then
		if [ -f "${DEPLOY_DIR_IMAGE}/${BOOTLOGO_FILENAME}" ]; then
			echo "File exists!"
		else
			cp -f lcdsplash220.bmp ${DEPLOY_DIR_IMAGE}/lcdsplash220.bin
		fi
	fi
	if [ -f lcdsplash400.bmp ]; then
		if [ -f "${DEPLOY_DIR_IMAGE}/${BOOTLOGO_FILENAME}" ]; then
			echo "File exists!"
		else
			cp -f lcdsplash400.bmp ${DEPLOY_DIR_IMAGE}/lcdsplash400.bin
		fi
	fi
}
addtask deploy before do_package after do_install

# We should not remove this line otherwise factory files will replace ours
do_deploy[nostamp] = "1"
