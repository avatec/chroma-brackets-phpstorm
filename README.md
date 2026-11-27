# Chroma Brackets

![JetBrains Plugins](https://img.shields.io/badge/JetBrains-PhpStorm-000000?style=flat-square&logo=phpstorm)
![License](https://img.shields.io/badge/License-MIT-green?style=flat-square)
![Version](https://img.shields.io/badge/Version-1.0.0-blue?style=flat-square)

**Chroma Brackets** is a lightweight, fast, and completely free bracket and brace depth colorizer for **PhpStorm** (and compatible JetBrains IDEs). It highlights nested `()`, `[]`, and `{}` pairs based on their nesting depth to make deeply nested code structures easier to read at a glance.

---

## Features

- **Zero-lag performance:** Uses the native IntelliJ Document & Markup Highlighter API without heavy AST overhead.
- **Theme-aware color palette:** Automatically adapts bracket colors for both Light and Dark (Darcula / Islands) IDE themes.
- **String-literal aware:** Ignores brackets inside single-quoted (`'...'`) and double-quoted (`"..."`) strings, including escaped quotes.
- **Multi-language support:** Works out of the box across PHP, JavaScript, TypeScript, JSON, CSS, HTML, and any plain-text file opened in the editor.
- **100% Free & Open Source:** No subscriptions, paywalls, or telemetry.

---

## Installation

### From JetBrains Marketplace (Recommended)
1. Open **PhpStorm** and go to **Settings / Preferences** (`Ctrl+Alt+S` or `Cmd+,`).
2. Navigate to **Plugins > Marketplace**.
3. Search for **Chroma Brackets** and click **Install**.
4. Restart the IDE if prompted.

### Manual Installation from Disk
1. Download the latest `chroma-brackets-*.zip` release archive.
2. Open **Settings / Preferences > Plugins**.
3. Click the gear icon (**⚙️**) and select **Install Plugin from Disk...**.
4. Choose the downloaded `.zip` file and restart PhpStorm.

---

## Building from Source

### Prerequisites
- JDK 21+
- Gradle (or Android Studio / IntelliJ IDEA with Gradle support)

### Build Steps
```bash
git clone [https://github.com/your-username/chroma-brackets.git](https://github.com/your-username/chroma-brackets.git)
cd chroma-brackets
./gradlew buildPlugin