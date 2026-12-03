# Threat Model

## Assets
Kali rootfs integrity; app-private files/projects; SSH keys, tokens, passwords, API credentials; running processes and local server endpoints; authorized scopes/findings; approval records; audit/diagnostic logs.

## Trust boundaries
Android host/app sandbox; download sources/release metadata; rootfs/package repositories; PRoot process; Root backend/su; shared storage; local network/SSH endpoints; AI provider/generated commands.

## Threats and mitigations
| Threat | Mitigation |
|---|---|
| Tampered rootfs | Trusted metadata, checksum/signature verification, fail closed |
| Archive traversal | Canonical path checks; reject absolute/traversal paths and unsafe links |
| Partial update corruption | Staging, validation, atomic activation, rollback |
| Command injection | Structured argument APIs; avoid unsafe shell interpolation |
| Destructive operation | Risk classification, preview, confirmation, protected paths |
| Privilege misuse | Separate Root backend, per-operation consent, least privilege |
| Secret leakage | Keystore-backed protection, log redaction, no hardcoded credentials |
| Malicious package/script | Official repositories, package review, install impact approval |
| Local server exposure | Loopback default; explicit bind selection and warning |
| SSH MITM | Host-key verification and visible mismatch warnings |
| Unsafe AI output | Treat as untrusted; preview, approval, scope checks |
| Unauthorized assessment | Explicit authorized scope and audit trail |
| Resource exhaustion | Bounded logs, cancellation, storage checks, limits where feasible |
| Background abuse | User-visible foreground service and Android policy compliance |
| Diagnostic leakage | Opt-in export and redaction |

## Command execution policy
Never construct privileged commands from untrusted text. Prefer executable plus argument-vector invocation. Classify operations as read-only, state-changing, privileged, network-exposing, or destructive. Privileged, destructive, and intrusive operations require contextual confirmation. Approval binds to exact operation and scope; changes invalidate approval. AI suggestions are not authorization.

## Root safety
Root is opt-in and visibly active. Check root availability/permission per privileged session. No hidden boot-time root daemon. No automatic boot image, recovery, kernel, or system partition changes. Do not bypass SELinux or Android controls. Unsupported operations fail closed.

## Privacy
No telemetry by default. Keep environment metadata local. Do not upload rootfs, command history, SSH keys, or projects to AI without explicit user action. Provide log clearing and diagnostic controls. Redact secrets.

## Verification
M11 includes static analysis, dependency review, rootfs tampering, archive traversal/symlink, argument injection, storage boundaries, Root denial/cancellation, secret redaction, server exposure, SSH host-key mismatch, and AI approval/scope regression tests.
