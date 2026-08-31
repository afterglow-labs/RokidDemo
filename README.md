# RokidDemo

Rokid Glasses CXR-M SDK demo

## Tech Stack

[Developer Documentation](https://custom.rokid.com/prod/rokid_web/57e35cd3ae294d16b1b8fc8dcbb1b7c7/pc/cn/9d9dea4799ca4dd2a1176fedb075b6f2.html)
CXR-M SDK is a mobile development toolkit used to build phone-side control and collaboration apps for Rokid Glasses. Developers can use
CXR-M SDK to establish a stable connection with the glasses for data communication, real-time audio/video access, and custom scenes.
It is suitable for apps that need mobile UI interaction, remote control, or complex collaboration with the glasses. Currently, CXR-M SDK only provides
an Android version.

UI library qmuilibrary: https://github.com/Tencent/QMUI_Android
QMUI Android is designed to help developers quickly build Android projects with consistent design implementation.
qmuilibrary is packaged as an AAR artifact and some parts may have issues.

# Rokid Glasses Device Connection and Management

Developers can connect to Rokid Glasses using CXR-M SDK, retrieve device status, and manage the device.

# Rokid Glasses Custom Scene Interaction

Developers can quickly integrate scene interaction flows defined by the YodaOS-Sprite operating system through CXR-M SDK, and
customize feature development based on YodaOS-Sprite interaction scenes.


Because the SDK version is 1.0.3,
you need to modify the following two items when using your own glasses:
1. Replace `res/raw/sn.lc` with your own authentication file.
2. Replace `CLIENT_SECRET` in `CommonModel` with your own key.

 See details at https://forum.rokid.com/post/detail/2385

