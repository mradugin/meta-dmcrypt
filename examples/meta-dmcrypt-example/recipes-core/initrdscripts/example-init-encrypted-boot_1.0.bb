DESCRIPTION = "Example initramfs /init that unlocks a dm-crypt root filesystem"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/COPYING.MIT;md5=3da9cfbcb788c80a0384361b4de20420"

RDEPENDS_${PN} = " \
    cryptsetup \
    dmcrypt-map-rootfs-key \
    ${DMCRYPT_KEYS_PROVIDER}-rootfs \
    "

SRC_URI = "file://init-encrypted-boot.sh"

S = "${WORKDIR}"

inherit allarch

do_install() {
    install -m 0755 ${S}/init-encrypted-boot.sh ${D}/init
}

FILES_${PN} += "/init"
