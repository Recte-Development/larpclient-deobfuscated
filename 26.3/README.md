# LarpClient 26.3 - 2.3.3

Deobfuscated snapshot of LarpClient 2.3.3 for Minecraft 26.3. Work in progress - names still carry the obfuscated short identifiers (`_x`, `bi`, `j5`, ...) from Vineflower; semantic renames happen on a later pass.

## Layout

- `sources/com/` - decompiled Java across `com.larpclient.*`.
- `sources/assets/larp-client/` - resource pack extracted from the JAR (emotes, hats, knives, shaders, textures, fonts, langs).
- `keyless-patcher/src/` - ASM-based bytecode patcher that turns the stock release into a keyless, no-auth local build. Produces a loadable JAR by stubbing missing feature classes and short-circuiting the auth / signed-grant surface.

## Keyless patcher - what it does

The stock JAR ships without most of its feature classes; they're delivered at runtime from an encrypted server-side pack. A keyless build can't fetch that pack. The patcher:

- Walks the stock JAR, collects every reference to `com/larpclient/loader/features/q*/*` that isn't bundled, and emits a signature-consistent stub for each missing class (ctors, fields, methods). Scanner also detects `LambdaMetafactory` SAM targets and emits those as interfaces.
- Overwrites the auth surface (`com/larpclient/auth/v`, `com/larpclient/auth/a`, `com/larpclient/auth/ThinBootstrap`, `com/larpclient/loader/u6`, `com/larpclient/loader/u6$x`, `com/larpclient/loader/w`) with keyless no-op / fallback bodies.
- Patches `com/larpclient/sj.l` with a null-guard after `us.sample(...)` so the missing item-physic feature doesn't crash dropped-item rendering.
- Routes the feature-delivery lookup through a small bridge (`com.larpclient.keyless.KeylessBridge`) that resolves feature instances from the staged class set.
- Hand-maintained stubs for the handful of records whose field order can't be recovered from read-site bytecode alone (`bi$f`, `_x$n`, `_x$x`, `j5$k`, ...).
- `com.larpclient.keyless.KeylessCashFan` ports the Money Spread emote's vertex generator (`pn.d` + `ii` quad table from the recovered 2.3.0 source) since 2.3.3's `_i.U` isn't captured.

## Build

The `build.gradle` at the top of this directory (when restored) resolves the Fabric / Minecraft 26.3 dev classpath; the patcher runs as a standalone `java KeylessPatcher <stock-jar> <captured-features-root> <bridge-class-dir> <output-jar>` and expects the captured-features root and bridge classes to be compiled alongside.

## Not in-tree

- Stock JAR (the patcher's input) - vendor property.
- Captured feature-pack bytes - decrypted output private to the person running the patcher.
- Build artifacts, gradle caches, scratch scripts.
