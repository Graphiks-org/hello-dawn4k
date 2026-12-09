pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
        google()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.PREFER_SETTINGS)
    repositories {
        mavenCentral()
        google {
            // Only Android artifacts live here. Without this filter Gradle also asks Google
            // for every other group, and a DNS failure on dl.google.com disables the
            // repository for all of them, including the Graphiks snapshots.
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        ivy("https://nodejs.org/dist") {
            name = "Distributions"
            patternLayout {
                artifact("v[revision]/[artifact](-v[revision]-[classifier]).[ext]")
            }
            metadataSources { artifact() }
            content { includeModule("org.nodejs", "node") }
        }
        ivy("https://github.com/yarnpkg/yarn/releases/download") {
            name = "Yarn"
            patternLayout {
                artifact("v[revision]/[artifact]-v[revision].tar.gz")
            }
            metadataSources { artifact() }
            content { includeModule("com.yarnpkg", "yarn") }
        }
        // The Kotlin plugin registers binaryen (wasm optimizer, com.github.webassembly:
        // binaryen, fetched from GitHub releases) at the project level, which PREFER_SETTINGS
        // ignores — same treatment as Node / Yarn: declare it here so resolution is hermetic.
        //   https://github.com/WebAssembly/binaryen/releases/download/version_<v>/binaryen-version_<v>-<classifier>.tar.gz
        ivy("https://github.com/WebAssembly/binaryen/releases/download") {
            name = "Binaryen"
            patternLayout {
                artifact("version_[revision]/[artifact]-version_[revision]-[classifier].[ext]")
            }
            metadataSources { artifact() }
            content { includeModule("com.github.webassembly", "binaryen") }
        }
        maven("https://central.sonatype.com/repository/maven-snapshots/") {
            name = "GraphiksSnapshots"
            content {
                includeGroup("org.graphiks")
                includeGroup("org.graphiks.webgpu")
                includeGroup("org.graphiks.kalligraphie")
            }
        }
    }
}

rootProject.name = "hello-dawn4k"

include(":androidApp")
