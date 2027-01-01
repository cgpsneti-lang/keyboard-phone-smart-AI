# Smart AI Keyboard

Native Android keyboard built with Kotlin and Android's InputMethodService.

## Included in this first foundation
- Native Android input method service
- QWERTY keyboard, shift, symbols, emoji, space, backspace and enter
- Setup screen to enable and select the keyboard
- GitHub Actions workflow to compile and upload a debug APK

## Build an APK
Open **Actions** → **Android APK** → **Run workflow**, or push a commit to `main`.
Download the `Smart-AI-Keyboard-debug-apk` artifact from a successful workflow run.

## Install
Install the APK, open Smart AI Keyboard, tap **Enable keyboard**, enable it in Android settings, then tap **Choose current keyboard**.

## Planned next modules
AI writing tools, GIF search and generation, persistent clipboard vault, voice typing, templates, shortcuts, emoji search and personalization.

AI and GIF generation require a model/service integration. GitHub Actions builds the app; GitHub itself is not the AI model.
