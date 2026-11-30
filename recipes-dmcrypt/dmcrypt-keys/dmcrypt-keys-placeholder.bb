require recipes-dmcrypt/dmcrypt-keys/dmcrypt-keys.inc

PR="r0"

DMCRYPT_KEY_FILES = "rootfs_key"

SRC_URI = " \
    file://rootfs_key \
    "
