# Sudoku Studio
Native Java Android game, no external runtime libraries or internet permission. Android 6+.

## Build using GitHub (phone or PC)
1. Extract the ZIP. Create a private repository at https://github.com/new with branch main.
2. Upload the CONTENTS of SudokuStudio, preserving directories, including the hidden .github/workflows/build-apk.yml. GitHub web uploads can be awkward on phones: use a Git client or Termux with git and authenticated GitHub access. Alternatively create the workflow separately via Add file > Create new file, using the full path .github/workflows/build-apk.yml.
3. Commit to main. Open Actions > Build Sudoku APK > Run workflow (or open the automatic push run). Enable Actions if prompted.
4. After a green build, open its summary and download Sudoku-Studio-APK under Artifacts. Extract app-debug.apk from the downloaded artifact ZIP.
5. Open the APK on Android and allow installation from that source if prompted. Disable that permission afterward.
6. For failed builds open the failed step and copy the log for troubleshooting.

## Optional local build
Install JDK 17, Android SDK platform 35/build tools 35.0.0 and Gradle 8.9. Run `gradle :app:assembleDebug` from the project root, or open in Android Studio. No Gradle wrapper is bundled; CI installs Gradle explicitly.

## Game
Select a cell and tap a number. Fixed clues cannot be edited. Notes toggles pencil marks; Erase clears the cell; Undo reverses board edits (not mistake/hint counters); Hint fills the selected editable cell. New game replaces the current puzzle. Progress, timer and completed count are stored locally. Undo history is session-only. Difficulty is based on target clue counts, not human solving techniques. Puzzles are generated with a uniqueness check.

## Signing and updates
The workflow builds a debug APK for testing. Hosted runners may generate a different debug signing key on each run; updates may require uninstalling, which deletes local progress. For durable updates configure a persistent private signing keystore via GitHub secrets, retain the same application ID and increment versionCode. Do not commit private keys. Play Store publication requires a signed release AAB and separate release setup.

## Verification
The puzzle engine can be tested with plain Java. The Android APK itself has not been compiled or tested on a device in the authoring environment. Check layout, rotation, resume, notes, hints, undo and completion on your phone after the first CI build.
