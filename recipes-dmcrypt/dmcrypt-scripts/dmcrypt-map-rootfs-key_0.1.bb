DESCRIPTION = "Script for mapping dm-crypted rootfs in plain mode"
HOMEPAGE = "https://github.com/mradugin/dmcryptfile/"
SECTION = "crypto"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/COPYING.MIT;md5=3da9cfbcb788c80a0384361b4de20420"
PR = "r2"

RDEPENDS_${PN} = " \
	dmcrypt-map-fs-key \
	"

FILES_${PN} += "/sbin/map-rootfs.sh"

S = "${WORKDIR}"

inherit allarch

# if bitbake fails here, include conf/dmcrypt.inc into distro config
# dmcrypt key default parameters
#DMCRYPT_ROOTFS_NATIVE_KEY ?= "/dev/null" 
#DMCRYPT_ROOTFS_CIPHER ?= "aes-xts-plain" 
#DMCRYPT_ROOTFS_KEY_SIZE ?= "32"


SCRIPT = "${S}/map-rootfs.sh"
DMCRYPT_ROOTFS_KEY_SIZE_BITS = "${@int(DMCRYPT_ROOTFS_KEY_SIZE) * 8}"

do_install () {
	install -d ${D}/sbin

	echo '#!/bin/sh' > ${SCRIPT}
	echo '# Automatically generated script' >> ${SCRIPT}
	echo 'PATH=$PATH:/sbin:/usr/sbin' >> ${SCRIPT}
	echo 'map-fs-key.sh $1 rootfs $2 ${DMCRYPT_ROOTFS_KEY_SIZE_BITS} ${DMCRYPT_ROOTFS_CIPHER}' >> ${SCRIPT}
	echo >> ${SCRIPT}
	install -m 0700 ${S}/map-rootfs.sh ${D}/sbin/map-rootfs.sh
}
