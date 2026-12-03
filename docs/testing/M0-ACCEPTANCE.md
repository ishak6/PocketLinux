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
- Android API range is not guessed; M1 freezes it.
- Rootless and rooted capabilities are not conflated.
- Device-specific kernel features remain untested/unsupported until validated.
- XFCE primary; LXQt optional pending tests.

## M0 exit gate
Documentation baseline is ready for implementation planning but M0 is not closed until document consistency review, Android SDK support selection, representative device matrix, and storage budget validation against selected Kali profile are recorded.

## Evidence
Repository metadata, commit links, document review record. M1 build/test reports are not applicable to documentation-only M0.
