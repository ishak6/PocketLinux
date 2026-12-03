# PocketLinux

Native Android application for managing a Kali Linux ARM64 userspace on Android phones. It does not replace Android or boot a separate Linux kernel.

## Product baseline
- Android: Kotlin, Jetpack Compose, Material 3
- Architecture: Clean Architecture + MVVM
- Distribution: Kali Linux ARM64 only
- Execution: No-Root via PRoot; optional device-compatible Root backend
- Desktop: XFCE primary; LXQt optional after validation
- Connectivity: online provisioning/updates and offline use of installed components
- Security: least privilege, verified rootfs, explicit approval for privileged operations
- Repository: public, main branch

## Capability boundaries
PRoot provides a Kali userspace, not a new kernel or Android host-root privileges. Root access alone does not guarantee monitor mode, packet injection, USB gadget, or other hardware features; these may require compatible drivers and a device-specific NetHunter kernel. Long-running sessions must follow Android foreground-service and power-management rules. Security testing is for owned or explicitly authorized systems only.

## Documentation
- Requirements: docs/requirements/REQUIREMENTS.md
- Architecture: docs/architecture/ARCHITECTURE.md
- Compatibility: docs/architecture/ROOT-NO-ROOT-COMPATIBILITY.md
- Module dependencies: docs/architecture/MODULE-DEPENDENCIES.md
- Threat model: docs/security/THREAT-MODEL.md
- Milestones: docs/roadmap/MILESTONES.md
- M0 acceptance: docs/testing/M0-ACCEPTANCE.md
- Requirements traceability: docs/testing/REQUIREMENTS-TRACEABILITY.md
- Technical references: docs/references/TECHNICAL-REFERENCES.md

## Status
M0 documentation is being established. No Android source code, working Linux runtime, APK, or device test is claimed yet.
