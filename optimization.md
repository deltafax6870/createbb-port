# Create Broken Bad: optimization and measurement status

[README](README.md) · [Benchmark contribution guide](CONTRIBUTING.md)

## Current evidence

This repository has native compatibility work but no retained matched benchmark
for its own runtime operations. Its behavior must not be called faster solely
because Minecraft, NeoForge, Create, or a dependency changed version.

Future measurement should identify the actual machine/recipe or render operation,
use equal inventory and block-state inputs, and check output conservation before
timing. Shared recipe/model caches need reload invalidation; mutable machine state
must remain owned by the relevant game thread.

## Required comparison protocol

“Original” must be a compatible native baseline running the same workload as the
optimized implementation. Comparing a Minecraft 1.21.1 session against 26.1.2
would mix engine, loader, dependency, world, and port changes into one result.
Record the exact source revisions and artifact hashes for both sides.

Keep correctness checks outside timed loops. Warm both variants, alternate sample
order, and retain all measured samples. Use an observable sink to prevent dead-code
elimination in isolated microbenchmarks. Separate CPU time, wall time, newly
allocated bytes, retained heap, native/GPU memory, and network latency. Include
setup/teardown when those costs occur in the actual workload.

Publish raw CSV, benchmark/fixture source, sample and warmup counts, units, and a
plot of the real retained samples. Medians and interquartile ranges are useful;
error bars cannot be invented from a single aggregate. Record regressions and
cache-retention costs as clearly as improvements.

## Thread and lifecycle constraints

Keep entity, world, registry, inventory, and live renderer mutation on their owning
Minecraft threads. Parallel work is appropriate only for independent immutable
inputs with a clear publication boundary. A cache must have bounded retention or
an explicit lifecycle and must invalidate for reload/world unload as appropriate.
Never put thread-local scratch into a deferred frame or asynchronous callback.

## Privacy and publishing

Retain only measurement values, units, toolchain/game versions, source revisions,
and integrity hashes. Do not commit player identities, network addresses, machine
names, absolute workspace paths, credentials, or raw game/launcher logs. Preserve
original creator attribution and license notices. Until matched data exists,
compatibility status remains distinct from a performance claim.
