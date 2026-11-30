IMAGE_CLASSES += "dmcrypt_image"

# dmcrypt key parameters
DMCRYPT_ROOTFS_NATIVE_KEY ?= "/etc/keys/rootfs_key"
DMCRYPT_ROOTFS_CIPHER ?= "aes-xts-plain"
DMCRYPT_ROOTFS_KEY_SIZE ?= "32"
