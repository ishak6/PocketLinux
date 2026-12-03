# Product Requirements

Status: M0 baseline. Target: Android phones. Distribution: Kali Linux ARM64 userspace only.

## Platform baseline
- Primary ABI: arm64-v8a. Unsupported ABIs must receive a clear compatibility message.
- Minimum Android baseline: API 26 (Android 8.0) as the initial engineering target; M1 must validate every dependency and revise only with documented reason.
- Compile/target SDK: latest stable Android SDK available when the M1 build is created; target policy must be rechecked before release.
- Rooted and unrooted devices are both supported as product modes, but feature availability is capability-based and device-specific.

## Goals
1. Native Android app to provision, start, stop, back up, restore, repair, and remove Kali.
2. Separate No-Root and optional Root execution modes.
3. Real interactive terminal and process/session management.
4. Kali APT package search/install/update/remove for compatible packages.
5. Mobile desktop through a supported local display bridge.
6. File manager, editor, development tools, Git, SSH, local servers, system monitor, security workspace, AI helper.
7. Offline use after environment/packages/docs have been installed or cached.
8. Capability-based feature availability; never claim unsupported hardware support.

## Non-goals
- Replacing Android or booting another kernel.
- Promising full NetHunter hardware features on every phone.
- Bypassing Android sandbox/security controls.
- Silently rooting, unlocking bootloader, flashing kernel, or modifying system partitions.
- Intrusive tests against targets without explicit authorization and scope.
- Bundling every Kali package in the APK.

## Functional requirements
### Android UI
Kotlin, Compose, Material 3, light/dark/system themes, portrait/landscape layouts, Bengali/English localization structure, accessible controls, loading/error states.

### Provisioning
Detect ABI; select trusted Kali ARM64 artifact; show download size/free space/checksum/progress; pause/cancel/retry; verify trusted checksum/signature metadata; safely extract to app-private staging; reject path traversal and unsafe archive entries; validate rootfs; atomically activate; preserve existing environment on failure; backup/restore/repair/remove.

### No-Root
PRoot-based Kali userspace without root permission. Clearly state PRoot does not provide host root or a new kernel. Respect Android app sandbox.

### Root
Optional backend, disabled until su capability and user authorization are verified. Per-operation approval. Device/kernel compatibility checks. Fail closed on ambiguous permission/result. Never flash kernels or modify boot/system partitions.

### Terminal
PTY-backed interactive shell where supported; multiple sessions; history; copy/paste; scrollback; font scaling; external keyboard; stdin/stdout/stderr; exit codes; process termination; bounded output; safe session recovery.

### Desktop
XFCE primary; LXQt optional pending compatibility/performance tests. Use documented local VNC/KeX-style bridge. Start/stop/status/resolution/password/disconnect controls.

### Packages
Kali-supported APT repositories; search/details/install/update/remove; show size and dependency impact; warn on storage; selectable package groups; never install full collection by default.

### Files
Browse rootfs and Android files only through granted Android storage APIs. Create/rename/copy/move/delete with validation and confirmation. Prevent path traversal. Distinguish shared storage from rootfs.

### Development
Source editor, optional syntax highlighting, toolchain detection, Git, build/run output, exit codes, cancellation. Do not assume runtimes are preinstalled.

### Network
SSH with host-key verification. Protect keys using Android Keystore-backed encryption where feasible. Local servers default to loopback; LAN exposure requires explicit opt-in and warning. Follow Android background limits.

### Security workspace
Project-based authorized target scopes and exclusions; safe information collection and defensive validation; intrusive/disruptive operations require separate approval within recorded scope; audit logs and reports. Exclude stealth, persistence, credential theft, unauthorized access, and destructive automation.

### AI assistant
Explain commands, interpret logs, draft scripts, summarize findings. Preview commands and effects. Require approval before execution; stronger confirmation for privileged/intrusive actions. No hidden execution or automatic scope expansion. Never hardcode API keys.

### Monitoring/privacy
Separate Android metrics from Linux process metrics. Mark unavailable values unavailable. Diagnostics export is opt-in and redacted. Never log passwords, private keys, or tokens. No telemetry by default.

## Storage policy
Official Kali XFCE reference sizing: core about 3.7 GB; top10 about 6.7 GB; default about 13 GB; large about 20 GB; everything about 34 GB. Actual sizes vary by release, architecture, dependencies, and updates. Initial recommended budget: 25 GB, expandable. Install lean base first and offer optional groups. Show required/downloaded/extracted/cache/backup/free space separately. Check free space before download and extraction.

## Quality attributes
Reliability, safe cancellation/rollback, least privilege, verified artifacts, encrypted secrets, bounded logs, cancellable work, modularity, capability-based compatibility, opt-in diagnostics, accessibility.

## Definition of done
A requirement is complete only when implemented, tested on a supported environment, and linked to evidence. Mockups and sample output are not proof of working features.
