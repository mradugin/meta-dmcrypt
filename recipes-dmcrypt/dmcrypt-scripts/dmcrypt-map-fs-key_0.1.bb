DESCRIPTION = "Script for mapping dm-crypted filesystem in plain mode"
HOMEPAGE = "https://github.com/mradugin/dmcryptfile/"
SECTION = "crypto"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/COPYING.MIT;md5=3da9cfbcb788c80a0384361b4de20420"
PR = "r3"

RDEPENDS_${PN} = " \
	cryptsetup \
	"

SRC_URI = "file://map-fs-key.sh file://unmap-fs.sh"
	
FILES_${PN} += "/sbin/map-fs-key.sh /sbin/unmap-fs.sh"

S = "${WORKDIR}"

inherit allarch

do_install () {
	install -d ${D}/sbin
	install -m 0700 ${S}/map-fs-key.sh ${D}/sbin/map-fs-key.sh
	install -m 0700 ${S}/unmap-fs.sh ${D}/sbin/unmap-fs.sh
}
