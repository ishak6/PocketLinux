# Module Boundaries

## Proposed Gradle modules
:app
:core:common
:core:model
:core:designsystem
:core:database
:core:datastore
:core:security
:core:network
:core:storage
:core:terminal
:core:execution-api
:core:execution-proot
:core:execution-root
:core:provisioning
:core:diagnostics
:domain
:feature:dashboard
:feature:environment
:feature:terminal
:feature:desktop
:feature:packages
:feature:files
:feature:editor
:feature:git
:feature:servers
:feature:ssh
:feature:monitor
:feature:security-workspace
:feature:assistant
:feature:settings

## Dependency rules
- Feature modules depend on domain contracts and design system, never directly on shell executables.
- Domain does not depend on UI or concrete backend implementations.
- PRoot and Root modules implement execution-api.
- Root backend is optional and not required by No-Root.
- Provisioning depends on network, storage, verification, and environment metadata contracts.
- Approval/policy interfaces live in domain/core security.
- UI state is exposed through immutable streams.
- Cross-feature dependencies require documentation.
- Secrets never belong in ordinary preferences or logs.

## Ownership
app: application graph, navigation, lifecycle.
execution-api: backend/session contracts and capabilities.
execution-proot: No-Root adapter.
execution-root: optional privileged adapter.
provisioning: download, verify, extract, activate.
terminal: PTY/session output and model.
storage: rootfs paths, safe file operations, Android storage bridge.
security: approval policy, secret handling, audit redaction.
database: environment, jobs, sessions, audit metadata.
network: release metadata and downloads.
diagnostics: structured logs and redacted export.
feature modules: user-facing workflows named by module.

## Build discipline
Pin plugin/library versions in a version catalog. Review licenses and vulnerabilities. Keep debug logging out of release. Test Root paths through interfaces/fakes without requiring rooted CI. Instrumentation tests validate real devices.
