# meta-dmcrypt-example

A small example layer showing how to use `meta-dmcrypt` to:

1. provide your own dm-crypt keys,
2. build an encrypted root filesystem image (`squashfs.dmcrypt`),
3. unlock it from an initramfs,
4. map an additional encrypted partition (an "app" partition) at runtime.

The recipes use the same (pre-Honister) override syntax as `meta-dmcrypt`.

## Layout

```
conf/layer.conf
conf/distro/dmcrypt-example.conf                 # requires conf/dmcrypt.inc, selects the keys provider
recipes-dmcrypt/example-dmcrypt-keys/            # rootfs_key + app_key (placeholders!)
recipes-core/images/example-encrypted-image.bb   # IMAGE_FSTYPES = "squashfs.dmcrypt"
recipes-core/images/example-encrypted-initramfs.bb
recipes-core/initrdscripts/                      # /init: map-rootfs.sh + switch_root
recipes-example/example-app-mount/               # map-fs-key.sh for the app partition
```

## How it fits together

| Piece | Provided by | Used for |
|---|---|---|
| `conf/dmcrypt.inc` | meta-dmcrypt | Enables `dmcrypt_image`, which adds `*.dmcrypt` image types |
| `example-dmcrypt-keys-native` | this layer | Build host: encrypts the rootfs image with `dmcryptfile` |
| `example-dmcrypt-keys-rootfs` | this layer | Target initramfs: `/etc/keys/rootfs_key` |
| `example-dmcrypt-keys-app` | this layer | Target rootfs: `/etc/keys/app_key` |
| `dmcrypt-map-rootfs-key` | meta-dmcrypt | `/sbin/map-rootfs.sh <dev> <key>` → `/dev/mapper/rootfs` |
| `dmcrypt-map-fs-key` | meta-dmcrypt | `/sbin/map-fs-key.sh <dev> <name> <key>` → `/dev/mapper/<name>` |

`dmcrypt-keys.inc` splits every `<name>_key` file into its own package
`${DMCRYPT_KEYS_PROVIDER}-<name>`, so each image only gets the keys it needs.

## Usage

`bblayers.conf`:

```
BBLAYERS += " \
    /path/to/meta-dmcrypt \
    /path/to/meta-dmcrypt/examples/meta-dmcrypt-example \
    "
```

`local.conf`:

```
DISTRO = "dmcrypt-example"
```

Alternatively, copy the lines from `conf/distro/dmcrypt-example.conf` into your
own distro or machine config.

The kernel needs `CONFIG_BLK_DEV_DM`, `CONFIG_DM_CRYPT` and `CONFIG_CRYPTO_XTS`.

Build:

```
bitbake example-encrypted-image
```

Write `example-encrypted-image-<machine>.rootfs.squashfs.dmcrypt` to the root
partition and boot the kernel with the initramfs and `root=<that partition>`.

### Encrypting the app partition

Create the app filesystem image on the host and encrypt it with the same key
using `dmcryptfile` (`bitbake dmcryptfile-native` or build it from
https://github.com/mradugin/dmcryptfile):

```
mksquashfs app/ app.squashfs
dmcryptfile --cipher aes-xts-plain --key-size 32 \
    --key-file recipes-dmcrypt/example-dmcrypt-keys/files/app_key \
    --in-file app.squashfs --out-file app.squashfs.dmcrypt --enc
```

Write it to the app partition, then run `mount-app.sh /dev/<partition> /opt/app`
on the target.

Note: `dmcryptfile --key-size` is in **bytes**, `map-fs-key.sh` / `cryptsetup`
key size is in **bits** (32 bytes = 256 bits).

## Keys

The key files in this layer are **placeholders**. Generate real ones with:

```
head -c 32 /dev/urandom > rootfs_key
head -c 32 /dev/urandom > app_key
```

and keep them out of version control (for example, a private layer or a
`.bbappend` that points `SRC_URI` at a location outside the repository).

Keys installed in `/etc/keys` are only as secret as the medium holding them:
the rootfs key in an unencrypted initramfs protects the image from casual
inspection, not from someone with the boot media. For stronger protection,
replace reading the key file with retrieving it from a TPM, secure element or
similar, and wipe it after mapping the device.
