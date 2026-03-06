
## 2024-05-18 - Unused Caches on Hot Paths
**Learning:** `GeometryCache` was instantiated in `AsyncNodeManager` and cleared during `worldEvent` (which runs frequently and concurrently), acquiring a `ReentrantLock`. However, it was *never* populated because `put()` was never called. This caused completely unnecessary thread contention on every block update.
**Action:** Audit caches for actual usage before maintaining their locks on hot paths like `worldEvent`. Dead code caches are just latency sinks.
