// swift-tools-version:5.7
//
// PersonalizationKit for apps that use Swift Package Manager (Karam). namaz and joode keep
// installing it with CocoaPods (PersonalizationKit.podspec); both read the same sources.

import PackageDescription

let package = Package(
    name: "PersonalizationKit",
    platforms: [
        .iOS(.v13),
    ],
    products: [
        .library(name: "PersonalizationKit", targets: ["PersonalizationKit"]),
    ],
    targets: [
        .target(
            name: "PersonalizationKit",
            path: "PersonalizationKit"
        ),
    ]
)
