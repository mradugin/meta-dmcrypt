DESCRIPTION = "Example script that maps and mounts an encrypted application partition"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/COPYING.MIT;md5=3da9cfbcb788c80a0384361b4de20420"

RDEPENDS_${PN} = " \
    dmcrypt-map-fs-key \
    ${DMCRYPT_KEYS_PROVIDER}-app \
    "

SRC_URI = "file://mount-app.sh"

S = "${WORKDIR}"

inherit allarch

do_install() {
    install -d ${D}/sbin
    install -m 0700 ${S}/mount-app.sh ${D}/sbin/mount-app.sh
}

FILES_${PN} += "/sbin/mount-app.sh"
