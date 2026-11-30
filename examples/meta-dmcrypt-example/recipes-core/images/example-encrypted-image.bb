DESCRIPTION = "Example image with a dm-crypt encrypted root filesystem"
LICENSE = "MIT"

IMAGE_INSTALL = " \
    packagegroup-core-boot \
    example-app-mount \
    "

inherit core-image

# Produces <image>.rootfs.squashfs.dmcrypt, encrypted with the rootfs key
# from ${DMCRYPT_KEYS_PROVIDER}-native (see classes/dmcrypt_image.bbclass).
# "ext3.dmcrypt" is also available.
IMAGE_FSTYPES = "squashfs.dmcrypt"

INITRAMFS_IMAGE = "example-encrypted-initramfs"
