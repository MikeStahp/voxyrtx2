## 2024-05-24 - FastUtil Optimizations
**Learning:** In performance-critical hot paths using FastUtil primitive maps, optimize by setting defaultReturnValue at map initialization. This allows replacing getOrDefault followed by checking the default value with a single, faster primitive method call.
**Action:** Always set defaultReturnValue for primitive maps where appropriate.
