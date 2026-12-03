# Kali ARM64 and Android Compatibility

## Target baseline
ARM64/AArch64 Android phones are primary target. Detect ABI at runtime. Rootfs architecture, Android ABI, free storage, memory, kernel capability, and Android API level are separate inputs. M1 freezes minimum SDK after dependency and device-matrix review.

## No-Root
Use PRoot-based Kali ARM64 userspace, following the general Kali NetHunter Rootless model. Expected: Kali CLI, many user-space packages, APT where packages support architecture/runtime, development tools without unavailable kernel requirements, and desktop through a supported display bridge.

Limitations: PRoot is not a new kernel. Host kernel and Android permissions remain controlling. Some process inspection, namespaces, raw sockets, hardware interfaces, and privileged utilities may be unavailable or behave differently. Shared storage needs Android-granted access. Android/vendor power management may stop background sessions.

## Root
Root is optional. Preconditions: usable su authorization, user consent, compatible ABI/kernel/mount/filesystem behavior, verified rootfs. A chroot-style environment and selected host integrations may be possible. Root alone does not provide a NetHunter kernel. Monitor mode, packet injection, HID gadget, Bluetooth/USB features require compatible hardware/drivers and sometimes device-specific kernel. App must not flash kernels. Unsupported features are disabled with explanation.

## Desktop
XFCE primary; LXQt optional pending separate resource tests. Use verified local VNC/KeX-style bridge. Touch mapping, keyboard, resolution, clipboard, and session termination require device tests.

## Storage
Official Kali XFCE reference estimates: core 3.7 GB; top10 6.7 GB; default 13 GB; large 20 GB; everything 34 GB. These vary by release, architecture, dependencies, and updates. PocketLinux starts with a 25 GB recommended expandable budget. Install lean base first and offer optional groups. Reserve space for archives, extraction staging, cache, logs, backups, and projects.

## Compatibility matrix
| Dimension | Test classes | Evidence |
|---|---|---|
| ABI | arm64-v8a and unsupported ABI | runtime detection |
| Android | minimum candidate/current/newer API | install/session tests |
| Memory | low/medium/high | launch/session stability |
| Storage | low/sufficient/nearly full | provisioning/rollback |
| Backend | No-Root/Root unavailable/Root granted | capability tests |
| Filesystem | app-private/shared storage | boundary tests |
| Desktop | XFCE/optional LXQt | start/display/input/stop |
| Power | foreground/background/screen off/saver | lifecycle tests |
| Network | fast/slow/interrupted/offline | recovery tests |
| Hardware | generic and supported peripherals | feature-specific validation |

## Capability labels
Every hardware-dependent feature: Supported and tested on this device; Supported with limitations; Not supported on this device; or Not yet tested. Never claim all Kali tools work without qualification.
