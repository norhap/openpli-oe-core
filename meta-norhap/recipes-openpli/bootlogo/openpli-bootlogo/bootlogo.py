from os.path import exists

if exists('/dev/lcd2') and exists('/usr/share/lcdbootlogo.png'):
	from fcntl import ioctl
	led_fd = open("/dev/lcd2", 'w')
	ioctl(led_fd, 0x10, 25)
	led_fd.close()
	from pngutil import png_util
	pngutil = png_util.PNGUtil()
	pngutilconnect = pngutil.connect()
	if pngutilconnect:
		pngutil.send("/usr/share/lcdbootlogo.png")
