# M0 Acceptance Criteria

## Repository
- Public repository is accessible.
- Default branch is main.
- Documentation links resolve.

## Requirements
- Kali Linux is the only distribution target.
- Android is the host.
- No-Root and Root are separately specified.
- Terminal, desktop, packages, files, development, Git, servers, SSH, monitoring, security workspace, AI, settings are covered.
- Storage covers rootfs, packages, cache, backup, and temporary extraction.
- Initial baseline: ARM64 primary, Android API 26 minimum engineering target; compile/target SDK must use current stable tooling at M1 and be rechecked before release.

## Architecture
- UI, presentation, domain, infrastructure, and execution backends have clear boundaries.
- Root is optional and not required by No-Root.
- Provisioning includes verification, staging, validation, atomic activation, rollback.
- Terminal lifecycle and Android background restrictions are addressed.
- Module dependency direction is documented.

## Security
- Rootfs provenance/integrity verification.
- Archive extraction protected against traversal.
- Root operations gated.
- AI output treated as untrusted.
- Authorized scope required for security testing.
- Secrets protected and logs redacted.
- Network exposure opt-in.

## Compatibility
- ARM64 detection required.
- Android API baseline is recorded; final SDK/toolchain validation occurs in M1.
- Rootless and rooted capabilities are not conflated.
- Device-specific kernel features remain untested/unsupported until validated.
- XFCE primary; LXQt optional pending tests.

## M0 documentation exit result
PASS: repository baseline, requirements, architecture, backend boundaries, module contracts, threat model, milestone roadmap, and acceptance criteria are documented and present on main. M0 is a documentation/architecture milestone; it does not claim Android code, APK, Linux runtime, or physical-device validation.

## Deferred implementation evidence
Build, UI tests, rootfs provisioning tests, device compatibility, and APK installation are scheduled in M1-M11 and must not be represented as M0 results.
