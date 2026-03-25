# TODO for Fixing Spawn Egg Recipes Load Issue

## Overview
Mod loads but recipes don't due to MC version mismatch (built for 1.21.4 snapshot, test on 1.21.1). Recipes are JSON datapack - auto-load when versions match.

## Steps
- [x] Step 1: Update `gradle.properties` to target MC 1.21.1 with compatible Fabric versions.
- [x] Step 2: Update `fabric.mod.json` minecraft depends to ~1.21.1.
- [x] Step 3: Run `./gradlew clean build` to rebuild JAR with correct resources. (also added pack.mcmeta)
- [x] Step 4: Copy new JAR to mods folder and test in MC 1.21.1 - recipes should load.

**Next:** Implement Step 1 & 2 with edits.

