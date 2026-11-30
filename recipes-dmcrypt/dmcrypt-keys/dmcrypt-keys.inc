DESCRIPTION = "dm-crypt plain mode keys"
HOMEPAGE = "https://github.com/mradugin/dmcryptfile/"
SECTION = "crypto"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/COPYING.MIT;md5=3da9cfbcb788c80a0384361b4de20420"

PROVIDES = "virtual/dmcrypt-keys"

RPROVIDES_${PN} = "virtual/dmcrypt-keys"
RREPLACES_${PN} = "virtual/dmcrypt-keys"
RCONFLICTS_${PN} = "virtual/dmcrypt-keys"

FILES_${PN} = ""

DMCRYPT_KEY_FILES ?= "rootfs_key"

SRC_URI ?= " \
    file://rootfs_key \
    "

S = "${WORKDIR}"

do_install () {
    install -d ${D}${sysconfdir}/keys
    for k in ${DMCRYPT_KEY_FILES}; do
        install -m 0600 ${S}/$k ${D}${sysconfdir}/keys/$k
    done
}

python populate_packages_prepend () {
    import re
    keys_dir = d.expand('${sysconfdir}/keys')
    pkgs = do_split_packages(d, keys_dir, '^([a-z0-9]*)_key', '${BPN}-%s', 'key for %s', extra_depends='')
    
    pn = d.getVar("PN", True)
    for p in pkgs:
        rprovides = d.getVar("RPROVIDES_" + p, True)
        m = re.match(pn + "\-([a-z0-9]*)$", p)
        if m: 
            suffix = m.group(1)
            d.appendVar('RPROVIDES_' + p, "virtual/dmcrypt-keys-" + suffix)
            d.appendVar('RREPLACES_' + p, "virtual/dmcrypt-keys-" + suffix)
            d.appendVar('RCONFLICTS_' + p, "virtual/dmcrypt-keys-" + suffix)
}

PACKAGES_DYNAMIC += "^${PN}-.*"

ALLOW_EMPTY_${PN} = "1"

BBCLASSEXTEND += "native"
