#!/bin/sh
#
# Map an encrypted application partition with the app key and mount it.
#
# Usage: mount-app.sh [device] [mountpoint]
#

PATH=$PATH:/sbin:/usr/sbin

APP_DEVICE=${1:-/dev/mmcblk0p3}
APP_MOUNT=${2:-/opt/app}
APP_KEY=/etc/keys/app_key

# map-fs-key.sh <device> <name> <key file> [key size in bits] [cipher]
# Defaults: 256 bits, aes-xts-plain. Creates /dev/mapper/app.
map-fs-key.sh "$APP_DEVICE" app "$APP_KEY" || exit 1

mkdir -p "$APP_MOUNT"
if ! mount -o ro /dev/mapper/app "$APP_MOUNT"; then
    unmap-fs.sh app
    exit 1
fi
