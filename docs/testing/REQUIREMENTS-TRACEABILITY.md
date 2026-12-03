# Requirements Traceability

| Requirement area | Requirement ID | Planned milestone | Evidence gate |
|---|---|---|---|
| Native Android UI and navigation | FR-01 | M1 | Compose UI tests and screenshots |
| Kali rootfs provisioning/integrity | FR-02 | M2 | Download, checksum, extraction, rollback tests |
| No-Root PRoot backend | FR-03 | M2-M3 | Rootless session tests on ARM64 device |
| Optional Root backend | FR-04 | M2-M3 | Root denial/grant and capability tests |
| Terminal and process lifecycle | FR-05 | M3 | PTY, IO, resize, exit, cancellation tests |
| XFCE/LXQt desktop | FR-06 | M10 | Desktop session and input/display tests |
| APT package management | FR-07 | M4 | Package operation tests |
| Filesystem and Android storage | FR-08 | M5 | Permission/path traversal tests |
| Editor and development | FR-09 | M6 | File and runtime tests |
| SSH and local network | FR-10 | M8-M9 | Host-key, bind, lifecycle tests |
| Authorized security workspace | FR-11 | M10-M11 | Scope/approval/audit regression tests |
| AI command proposal/approval | FR-12 | M10-M11 | Approval and scope tests |
| Metrics and diagnostics | FR-13 | M11 | Metric correctness and redaction tests |

## Traceability policy
Each implementation pull request must reference the requirement IDs it satisfies. Tests must use stable names that include the requirement ID where practical. A requirement cannot be closed by a UI mockup alone.
