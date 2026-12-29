# AlgoMaster Pro: Android starter

Native Kotlin + Jetpack Compose proof-of-concept with dark/light mode, persistent Paper/Live selector, confirmation, dashboard, Algo Master control, strategies, backtest/replay placeholders, broker and risk screens.

## Build on Windows
1. Install Android Studio and Android SDK Platform 35.
2. Open this folder in Android Studio, let it sync Gradle and download dependencies.
3. Build > Build APK(s), or use the Gradle task `assembleDebug`.
4. Find `app/build/outputs/apk/debug/app-debug.apk`.

## Critical limitations
- No APK was compiled in the Copilot environment because Android SDK and Gradle downloads were blocked.
- The UI is a prototype. No broker authentication, market feed, historical data, backtest engine, replay engine or strategy executor is implemented yet.
- Live mode selection is visual only; no real-money orders can be placed.
- No credentials are collected or stored. Alice Blue API secrets belong on a secure server.
- Running when the phone is off requires an independently hosted backend and risk engine, not included in this starter.
- All values are placeholders, not actual market data.

## Planned architecture
Android Compose client -> authenticated backend -> Alice Blue adapter / instrument master / historical data adapters -> strategy scheduler -> risk gate -> order execution / reconciliation -> audit log.
Keep live trading disabled until paper trading, risk controls and broker integration are fully validated.
