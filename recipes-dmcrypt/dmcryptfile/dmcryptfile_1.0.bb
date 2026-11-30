DESCRIPTION = "Encrypts/decrypts files in dm-crypt compatible plain mode"
HOMEPAGE = "https://github.com/mradugin/dmcryptfile/"
SECTION = "crypto"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=1da498a26c94a2b95002e6a7f7944549"
PR = "r6"

SRCREV = "a479863d8e68cb98b33d276f073f9b180fa5fb18"

SRC_URI = "git://github.com/mradugin/dmcryptfile.git;protocol=git"

S = "${WORKDIR}/git"

BBCLASSEXTEND = "native nativesdk"

do_install () {
    oe_runmake DESTDIR=${D} install
}
