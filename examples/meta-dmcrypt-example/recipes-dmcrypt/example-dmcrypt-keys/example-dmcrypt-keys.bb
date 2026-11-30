require recipes-dmcrypt/dmcrypt-keys/dmcrypt-keys.inc

# Every "<name>_key" file is installed to /etc/keys/<name>_key and split into
# its own package: example-dmcrypt-keys-rootfs, example-dmcrypt-keys-app.
# The -native variant is used by dmcrypt_image to encrypt the rootfs image.
DMCRYPT_KEY_FILES = "rootfs_key app_key"

SRC_URI = " \
    file://rootfs_key \
    file://app_key \
    "
