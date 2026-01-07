# mockk issue #1478 demo

This repo is a demo for the following mockk issue:  
https://github.com/mockk/mockk/issues/1478

Steps to reproduce:
1. Clone the repository
2. Run `./gradlew test`, which will pass.
3. Go to [build.gradle.kts](./build.gradle.kts) and change `mockk-jvm` version to `1.14.7`.
4. Run `./gradlew test`, which will fail.
