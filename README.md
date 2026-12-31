<div align="center">

<img src="docs/images/logo.png" width="112" alt="有个果 logo">

# 有个果（fork 版）

红果短剧安卓 / TV 端客户端，fork 自 [OOIUa/hongguo-android](https://github.com/OOIUa/hongguo-android)。

</div>

感谢上游作者把这个客户端做得这么完整还愿意开源——账号登录、播放历史、收藏、倍速、自动连播、弹幕等功能都是上游的成果。这个 fork 只改了一处自己想要的功能，其余与上游一致。功能介绍、界面预览、使用说明见[上游 README](https://github.com/OOIUa/hongguo-android#readme)。

## 与上游的区别

- **预加载集数可填**：上游是「下一集预加载」开关，只备紧下一集；本 fork 改为「下（填空）集预加载」，播放设置里填 1–20 集（默认 1），开关保留。预加载是滑动窗口：播放时提前备好后面 N 集，切集后窗口跟着往后滑，紧下一集仍走无缝队列。TV 端显示「下 N 集预加载」，集数在手机端填。
- **签名不同**：本 fork 用自己的固定签名，**不能覆盖安装上游版**，第一次装需先卸载（本地数据会清除，建议先在 App 内备份）；本 fork 的后续版本可互相覆盖升级。
- **应用内更新**仍指向上游更新源，下载的上游包因签名不同装不上；新版请从本仓库 Releases 手动下载。

## 下载

当前版本基于上游 v0.9.4-beta.6：[v0.9.4-beta.6-preload-n.1](https://github.com/return0-29/hongguo-android/releases/tag/v0.9.4-beta.6-preload-n.1)（[全部版本](https://github.com/return0-29/hongguo-android/releases)）

支持 Android 7.0 / API 24 及以上，手机、平板与 Android TV / 电视盒子通用单包。

想用原版或反馈原版问题，请到[上游仓库](https://github.com/OOIUa/hongguo-android)。本项目遵循上游的 [GPL-3.0 许可](LICENSE)。
