#!/bin/sh

PATH=$PATH:/usr/sbin

DEVICE=$1
NAME=$2
KEY=$3
KEY_SIZE=$4
CIPHER=$5

if [ x"$CIPHER" = "x" ]; then
	CIPHER="aes-xts-plain"
fi

if [ x"$KEY_SIZE" = "x" ]; then
	KEY_SIZE="256"
fi

cryptsetup open $DEVICE $NAME --type plain --cipher $CIPHER --key-file $KEY --key-size $KEY_SIZE
