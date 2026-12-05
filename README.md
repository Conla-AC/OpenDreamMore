# DreamMore V2.4 Full Deobf

<p align="center">
  <img src="./image1.png" width="30%" />
  <img src="./image2.png" width="30%" />
  <img src="./image3.png" width="30%" />
</p>

## 敬语

对 一个来自花雨庭时代 强悍水影的惊叹

## 环境要求

| 组件 | 要求 |
| --- | --- |
| Java | **JDK 8**，必须包含 `javac`，不能只安装 JRE |
| Python | **3.10 或更新版本** |
| Gradle | 使用自带 Wrapper，锁定 **4.9** |
| Forge SDK | **1.12.2-14.23.5.2768** |

设置 `JAVA_HOME` 指向 JDK 8，并将其 `bin` 目录加入 `PATH`。已有构建说明中记录的验证工具链为 Temurin 8u514。

## 构建

### Windows（PowerShell）

若终端当前位于本 README 所在的 `project` 目录，先执行 `cd ..` 返回源码包根目录，再运行：

```powershell
java -version
javac -version
python --version
python scripts/build_recovered.py --prepare-sdk
# 仅在 SDK 准备成功后继续
.\project\gradlew.bat -p project --no-daemon build
```

也可以在源码包根目录执行 `.\build.bat`，它会依次准备 SDK 并构建，SDK 准备失败时会停止。

### Linux / macOS（Shell）

同样从源码包根目录执行，并确保使用 JDK 8：

```sh
python3 scripts/build_recovered.py --prepare-sdk
# 仅在 SDK 准备成功后继续
./project/gradlew -p project --no-daemon build
```


