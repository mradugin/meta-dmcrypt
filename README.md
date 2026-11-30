# meta-dmcrypt

Yocto/OpenEmbedded layer for building root filesystem images encrypted with
dm-crypt in **plain mode**, and mapping them on the target with `cryptsetup`.

Images are encrypted at build time with
[dmcryptfile](https://github.com/mradugin/dmcryptfile).

## Contents

| Item | Description |
|---|---|
| `conf/dmcrypt.inc` | Enables the `dmcrypt_image` class; include from your distro config |
| `classes/dmcrypt_image.bbclass` | Adds `ext3.dmcrypt` and `squashfs.dmcrypt` image types |
| `dmcryptfile` | Encryption tool (`native`, `nativesdk` and target) |
| `dmcrypt-keys.inc` | Base for key recipes: installs `<name>_key` to `/etc/keys`, one package per key |
| `dmcrypt-keys-placeholder` | Default keys provider (placeholder key, **not for production**) |
| `dmcrypt-map-fs-key` | `map-fs-key.sh <dev> <name> <key> [bits] [cipher]`, `unmap-fs.sh <name>` |
| `dmcrypt-map-rootfs-key` | `map-rootfs.sh <dev> <key>`, generated with the rootfs cipher/key size |

## Dependencies

- openembedded-core
- `cryptsetup` recipe (meta-oe in older releases)

The recipes use the pre-Honister override syntax (`RDEPENDS_${PN}`).

## Usage

Distro config:

```
require conf/dmcrypt.inc

DMCRYPT_ROOTFS_CIPHER = "aes-xts-plain"
DMCRYPT_ROOTFS_KEY_SIZE = "32"    # bytes

DMCRYPT_KEYS_PROVIDER = "my-dmcrypt-keys"
PREFERRED_PROVIDER_virtual/dmcrypt-keys = "my-dmcrypt-keys"
PREFERRED_PROVIDER_virtual/dmcrypt-keys-native = "my-dmcrypt-keys-native"
```

Keys recipe (`my-dmcrypt-keys.bb`):

```
require recipes-dmcrypt/dmcrypt-keys/dmcrypt-keys.inc

DMCRYPT_KEY_FILES = "rootfs_key"
SRC_URI = "file://rootfs_key"
```

Image recipe:

```
IMAGE_FSTYPES = "squashfs.dmcrypt"
```

On the target (for example, from an initramfs that installs
`dmcrypt-map-rootfs-key` and `${DMCRYPT_KEYS_PROVIDER}-rootfs`):

```
map-rootfs.sh /dev/mmcblk0p2 /etc/keys/rootfs_key
mount -o ro /dev/mapper/rootfs /rootfs
```

See [examples/meta-dmcrypt-example](examples/meta-dmcrypt-example) for a complete
layer with an initramfs and an additional encrypted partition.

## Keys

Generate keys with `head -c 32 /dev/urandom > rootfs_key` and keep them out of
version control.

## License

MIT, see [LICENSE](LICENSE).
