# Architecture

## System boundary
PocketLinux is a native Android control app plus a separately provisioned Kali ARM64 userspace. Android remains host OS and supplies kernel, drivers, scheduler, networking, permissions, and app sandbox. The app does not ship or boot a replacement kernel.

## Layers
Compose UI -> Presentation (ViewModels/state/navigation) -> Domain (use cases/policies/repository contracts) -> Application services (provisioning, environment/session manager, approval policy, storage, audit, diagnostics) -> Execution API -> No-Root PRoot adapter or optional Root adapter -> Kali rootfs/packages.

Infrastructure adapters handle downloads, checksum verification, archive extraction, local database, Android storage, notifications, foreground services, and secure credentials.

## Android stack
Kotlin, Compose, Material 3, MVVM, Clean Architecture, Coroutines/Flow, Hilt, Room, DataStore, Android Keystore, WorkManager for deferrable work, foreground service for user-visible long-running sessions where permitted. Pin versions during M1 after toolchain review.

## Domain contracts
EnvironmentRepository: status, provision, verify, backup, restore, remove.
ExecutionBackend: capabilities, startSession, executeInteractive, resizeTerminal, stopSession, terminateProcess.
PackageRepository: search, inspect, install, update, remove.
AuditRepository: append, query, exportRedacted.
All return typed results and structured errors. UI must not call privileged shell directly.

## Backend isolation
No-Root and Root implement a shared domain interface but remain separate implementations. No-Root uses PRoot and must not claim host root, kernel module loading, raw hardware access, or privileged host operations. Root is optional; check su and device compatibility; use chroot only when supported. UI uses backend capability declarations, not a mode label alone.

## Provisioning lifecycle
UNINITIALIZED -> CHECK_DEVICE -> CHECK_STORAGE -> FETCH_METADATA -> DOWNLOAD -> VERIFY -> EXTRACT_TO_STAGING -> VALIDATE_ROOTFS -> ATOMIC_ACTIVATE -> READY.
Network failure preserves resumable state where safe. Integrity failure rejects activation. Extraction failure removes staging and preserves existing environment. Low storage stops before destructive changes. Cancellation cleans temporary state. Failed update retains/restores known-good environment.

## Terminal and desktop lifecycle
Each terminal session has stable IDs, state, timestamps, exit status, bounded output, and secret-redacted optional logs. Closing a screen must not orphan a process. Background sessions obey Android foreground-service policy and visible notification rules. XFCE is primary desktop; a verified local display bridge owns session start/stop, password, resolution, and cleanup. LXQt is optional pending tests.

## Data entities
Environment: id, architecture, Kali release, rootfs path, compatibility, state, checksum, timestamps.
ProvisioningJob: id, environment, stage, byte counts, retries, error code.
Session: id, environment, backend, type, state, start time, exit code.
PackageOperation: id, operation, packages, status, timestamps, exit code.
SecurityProject: id, name, authorized targets, exclusions, approval record.
AuditEvent: id, type, actor, scope, timestamp, result, redacted details.
AppSettings: theme, language, storage budget, desktop and terminal preferences.

## Observability
Use structured bounded logs and stable error codes. Redact secrets. Distinguish app, Android permission, network, rootfs, backend, and Linux process errors. Never report simulated output as actual execution.
