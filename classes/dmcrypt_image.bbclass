inherit image_types

DMCRYPT_KEYS_PROVIDER ?= "dmcrypt-keys-placeholder"

DMCRYPT_ROOTFS_NATIVE_KEY ?= "/etc/keys/rootfs_key"
DMCRYPT_ROOTFS_CIPHER ?= "aes-xts-plain"
DMCRYPT_ROOTFS_KEY_SIZE ?= "32"

COMPRESSIONTYPES += "dmcrypt"

COMPRESS_DEPENDS_dmcrypt += " \
	dmcryptfile-native \
	${DMCRYPT_KEYS_PROVIDER}-native \
	"

IMAGE_TYPES += "ext3.dmcrypt squashfs.dmcrypt"

COMPRESS_CMD_dmcrypt() {
	echo "Creating ${IMAGE_NAME}.rootfs.${type}.dmcrypt from ${IMAGE_NAME}.rootfs.${type} using key ${SYSROOT_DESTDIR}${DMCRYPT_ROOTFS_NATIVE_KEY}"
	dmcryptfile --cipher ${DMCRYPT_ROOTFS_CIPHER} --key-file ${STAGING_DIR_NATIVE}${DMCRYPT_ROOTFS_NATIVE_KEY} --key-size ${DMCRYPT_ROOTFS_KEY_SIZE} --in-file ${IMAGE_NAME}.rootfs.${type} --out-file ${IMAGE_NAME}.rootfs.${type}.dmcrypt --enc
}
