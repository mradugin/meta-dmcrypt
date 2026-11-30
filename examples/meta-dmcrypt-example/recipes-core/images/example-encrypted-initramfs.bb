DESCRIPTION = "Example initramfs that unlocks a dm-crypt root filesystem"
LICENSE = "MIT"

PACKAGE_INSTALL = "example-init-encrypted-boot busybox"

IMAGE_FEATURES = ""
IMAGE_LINGUAS = ""
IMAGE_FSTYPES = "${INITRAMFS_FSTYPES}"

inherit core-image

IMAGE_ROOTFS_SIZE = "8192"
IMAGE_ROOTFS_EXTRA_SPACE = "0"
