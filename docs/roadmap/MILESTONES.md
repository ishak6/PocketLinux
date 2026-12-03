# Milestone Roadmap

## Execution rule
Maintain a traceable checklist. Run builds/tests after meaningful implementation. While implementing the next milestone, regression-test earlier work. No item is complete without evidence. No unexplained Pending items at handoff.

## M0 Requirements and Architecture — documentation baseline complete
- [x] Verify public repository and main branch.
- [x] Establish Kali-only Android product direction.
- [x] Define functional and quality requirements.
- [x] Define Android ABI/API compatibility baseline.
- [x] Define No-Root/Root boundaries.
- [x] Define architecture and module contracts.
- [x] Define threat model/security controls.
- [x] Define compatibility and acceptance strategy.
- [x] Add requirements-to-milestone traceability.
- [x] Verify all documentation files exist on main.
- [x] Review documentation consistency and cross-links.
- [x] Record representative initial device test classes.
- [ ] Physical-device-specific validation remains an M11 test activity, not an M0 documentation blocker.

## M1 Android UI Foundation
- [x] Create initial Gradle project and version catalog.
- [x] Configure Android Gradle Plugin, Kotlin, Compose, Material 3, and application manifest.
- [x] Implement initial navigation drawer and 14 screen entry points.
- [x] Implement initial Dashboard, Terminal preview, Root-mode safety notice, and Light/Dark theme toggle.
- [ ] Add Hilt, Room, DataStore, persistent settings, and design-system module boundaries.
- [ ] Complete all screen-specific UI states, forms, empty/error/loading states, and responsive layouts.
- [ ] Add navigation/state/validation/accessibility UI tests.
- [ ] Build and run on emulator or device; capture evidence.
- [ ] Verify generated debug APK and upload CI artifact.

## M2 Kali Environment Engine
- [ ] ABI/capability detection.
- [ ] Trusted Kali ARM64 release metadata.
- [ ] Download resume/cancel/retry.
- [ ] Checksum/signature verification.
- [ ] Safe extraction/rootfs validation.
- [ ] Staging and atomic activation.
- [ ] Backup/restore/repair/remove.
- [ ] Storage and low-space tests.

## M3 Terminal Engine
- [ ] Backend-neutral session contract.
- [ ] PRoot shell integration.
- [ ] PTY input/output and resize.
- [ ] Tabs/history/scrollback.
- [ ] Process termination/lifecycle recovery.
- [ ] Bounded output and log redaction.
- [ ] Functional/regression tests.

## M4 Package Manager
- [ ] Kali APT integration.
- [ ] Search/details/install/update/remove.
- [ ] Size and storage warnings.
- [ ] Cancellation and recovery tests.

## M5 File Manager
- [ ] Rootfs browser.
- [ ] Android Storage Access Framework.
- [ ] Safe copy/move/rename/delete.
- [ ] Path traversal and permission tests.

## M6 Code Editor and Development Tools
- [ ] Editor and encoding handling.
- [ ] Syntax highlighting.
- [ ] Toolchain discovery/install status.
- [ ] Run/build output and cancellation.
- [ ] Functional tests.

## M7 Git and GitHub
- [ ] Git operations and credential-safe authentication.
- [ ] Branch/commit/pull/push/history.
- [ ] Offline and online tests.

## M8 Local Servers
- [ ] PHP/Python/Node runtime detection.
- [ ] Start/stop/status/port management.
- [ ] Loopback-only default.
- [ ] Foreground service/notification.
- [ ] Background lifecycle tests.

## M9 SSH
- [ ] SSH client and host-key verification.
- [ ] Secure key import/storage.
- [ ] Session/network failure tests.

## M10 Desktop and AI
- [ ] XFCE session and mobile display/input.
- [ ] LXQt evaluation and optional implementation.
- [ ] AI explanation/log analysis.
- [ ] Command preview, approval, scope, audit.
- [ ] Regression tests.

## M11 Integration, Security, QA, Release
- [ ] Full integration build.
- [ ] Unit, integration, UI, device tests.
- [ ] Security/dependency audit.
- [ ] Performance, memory, storage, battery, stability tests.
- [ ] Root/No-Root capability matrix.
- [ ] Physical-device APK install/test when available.
- [ ] Screenshots, logs, build artifacts.
- [ ] Release notes, checksums, build metadata.
- [ ] Requirements traceability audit.

## Definition of done
Checklist implemented; tests pass; build/run evidence exists where applicable; prior milestones regression-tested; security reviewed; limitations documented.
