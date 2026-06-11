## 2024-06-25 - FastUtil Primitive Map `getOrDefault` Optimization
**Learning:** For FastUtil primitive maps, `.getOrDefault()` relies on autoboxing for the default parameter and calls `.containsKey()`, resulting in a redundant map check and object allocation if the default value is a primitive.
**Action:** explicitly set the `defaultReturnValue` at map initialization and use the native unboxed `.get()` to access elements and bypass unnecessary autoboxing and `.containsKey()` checks on `.getOrDefault()`.
