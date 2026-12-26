#!/bin/sh

# Script by Persian Prince for https://github.com/OpenVisionE2
# You're not allowed to remove my copyright or reuse this script without putting this header.

#Example: logo.sh hd720 type1
#Example: logo.sh hd1080 type2

QVAR=$1
CMDTYPE=$2

if [ "$2" == "type1" ]
then
	FFMPEGCMD="-r 25 -b 20000 -s $1"
else
	FFMPEGCMD="-r 25 -b:v 20000 -c:v mpeg2video -s $1"
fi

if [ "$2" == "type2" ]
then
	FFMPEGCMD="-r 25 -b:v 20000 -c:v mpeg2video -s $1"
else
	FFMPEGCMD="-r 25 -b 20000 -s $1"
fi

FFMPEGBIN="${bindir}/ffmpeg -y -i"

#find -type f -name "*.jpg" -exec ${bindir}/exiftool -overwrite_original -all= {} \;
find -type f -name "*.jpg" -exec ${bindir}/convert {} -sampling-factor 4:2:0 -strip -quality 85 -interlace JPEG -colorspace RGB {} \;
#find -type f -name "*.bmp" -exec convert {} -alpha off -colors 16 -compress none BMP3:{} \;

if [ -f backdrop.jpg ]; then
	${FFMPEGBIN} backdrop.jpg ${FFMPEGCMD} backdrop.m1v
	mv -f backdrop.m1v backdrop.mvi
fi

if [ -f bootlogo.jpg ]; then
	${FFMPEGBIN} bootlogo.jpg ${FFMPEGCMD} bootlogo.m1v
	mv -f bootlogo.m1v bootlogo.mvi
fi

if [ -f develop.jpg ]; then
	${FFMPEGBIN} develop.jpg ${FFMPEGCMD} develop.m1v
	mv -f develop.m1v develop.mvi
fi

if [ -f test.jpg ]; then
	${FFMPEGBIN} test.jpg ${FFMPEGCMD} test.m1v
	mv -f test.m1v test.mvi
fi

#rm -f *.jpg

echo "FFMPEGCMD=${FFMPEGCMD}"
