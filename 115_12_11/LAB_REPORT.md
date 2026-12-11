# 第 9 週實驗報告（115_12_04）

姓名：吳芊翊　學號：A114222036

主題：抽象類別與介面

## 實驗環境與證據界線

- 依第 9 週教師簡報、starter、examples 整理；專案放在 `115_12_04/java-09/`。
- **本人實測**：在 IntelliJ IDEA 終端機（PowerShell），JDK 24.0.1，執行 `javac -encoding UTF-8 -d out src/*.java`，再執行 `MissionLog`、`CompareMissions`、`HeavyRoverTry`、`SampleReportDemo`、`SampleBatchDemo`，輸出與本報告所列相同；B4 實驗一也由本人在 `experiments/` 副本完成。
- **AI 協助的補充驗證**：AI 在 Linux 工作環境以 OpenJDK 21 另外跑了 B4 實驗二、漏寫 `public` 的錯誤、放 9 份樣本的盒子與 ai-check 副本；這些在文中標示「AI 環境」，不是本人操作。
- 預測欄是依講義規則推算的結果，由 AI 協助整理，不是我在執行前獨立寫下的。
- 編譯錯誤字句：本人實測為 JDK 24.0.1，AI 環境為 JDK 21，教師簡報用 JDK 22，字句可能略有不同。

## A. 第八週基準與預測

推算（依講義規則）：
- `Rover rover = new HeavyRover(20, 0);` 宣告型態是 `Rover`，實際物件是 `HeavyRover`；探索產量由實際物件的 `exploreYield()` 決定，所以是 HeavyRover 的 3 份。
- `{1, 1, 2}`：一般車探索兩次只有 4 份，需要第 3 步掃描才到 5 份，所以讀 3 步；重型車兩次探索就有 6 份，第 3 步不會被讀取。預期一般車 6/5/3、重型車 8/6/2（能源／樣本／行動次數）。

本人實際執行 `CompareMissions`（TODO 完成後，JDK 24.0.1）：

```text
=== 一般探測車 ===
=== 任務回放 ===
步驟 1: 指令=1, 結果=成功, 能源=14
步驟 2: 指令=1, 結果=成功, 能源=8
步驟 3: 指令=2, 結果=成功, 能源=6
指令次數[0..3]=[0, 2, 1, 0]
步數=3, 成功=3, 拒絕=0, 略過=0
最低能源=6
最終能源=6, 樣本數=5, 行動次數=3 -> 任務成功
電量百分比=30.0
=== 重型探測車 ===
=== 任務回放 ===
步驟 1: 指令=1, 結果=成功, 能源=14
步驟 2: 指令=1, 結果=成功, 能源=8
指令次數[0..3]=[0, 2, 0, 0]
步數=2, 成功=2, 拒絕=0, 略過=1
最低能源=8
最終能源=8, 樣本數=6, 行動次數=2 -> 任務成功
電量百分比=40.0
```

與推算相同。

## B. 抽象 Rover（TODO 1、TODO 2）

- TODO 1：`StandardRover` 加上 `@Override protected int exploreYield() { return 2; }`。
- TODO 2：`Rover` 改成 `public abstract class Rover`，`exploreYield()` 改成 `protected abstract int exploreYield();`，其餘欄位、建構子、`execute`、`explore` 不動。
- 先做 TODO 1 再做 TODO 2，是為了讓編譯問題只出現在這一次的改動。
- 回歸檢查（本人實測）：`MissionLog` 一般車 6/5/3；`CompareMissions` 兩台車輸出與 A 段逐行相同；`HeavyRoverTry` 15 項全部「相符」、0 項「不符」。行為沒有改變。

### B4 編譯實驗（在副本做，正式 src 保持可編譯）

| 實驗 | 改動 | 推算 | 實際第一個診斷 |
|---|---|---|---|
| 一 | `CompareMissions` 的 `new StandardRover(20, 0)` 改成 `new Rover(20, 0)` | 編譯失敗，抽象類別不能建立物件 | `Rover is abstract; cannot be instantiated`（本人實測，JDK 24.0.1） |
| 二 | 刪除 `StandardRover` 的 `exploreYield()` 覆寫 | 編譯失敗，具體子類別沒交代抽象方法 | `StandardRover is not abstract and does not override abstract method exploreYield() in Rover`（AI 環境，JDK 21） |

**Mission 為何仍可把欄位宣告為 Rover？** 抽象類別不能被 `new`，但可以當宣告型態；欄位裡實際放的一定是具體子類別（`StandardRover` 或 `HeavyRover`）的物件，所以 `Mission` 的程式完全不用改。

## C. 樣本介面與報表（TODO 3、TODO 4）

### 人工草案

| 問題 | 我的判斷 |
|---|---|
| 報表應從來源讀到什麼？需要參數嗎？ | 讀到樣本數量；不需要參數，來源自己知道自己有幾份 |
| 回傳型態與簽名？ | `int getSamples();` |
| 哪兩種類別應提供？讀取會改變狀態嗎？ | 探測車（Rover）與樣本盒（SampleTray）；讀取不改變任何狀態 |

### 為何 SampleTray 不 extends Rover

樣本盒沒有能源、不會探索、不會停止，硬繼承會帶著 `execute`、`spendEnergy` 這些沒有意義的成員，甚至能交給 `Mission` 跑任務。樣本盒與探測車只共有「能提供樣本數」這項能力，所以用介面（can-do）而不是繼承（is-a）。

### 完成內容

- 3a：`SampleSource` 宣告 `int getSamples();`。
- 3b：`public abstract class Rover implements SampleSource`，既有的 `getSamples()` 加 `@Override`（沒有寫新方法）。
- 3c：`SampleTray implements SampleSource`，`@Override public int getSamples()` 回傳自己的欄位。
- 4：`SampleReport.print(String label, SampleSource source)`，印 `<label> 樣本數=<數量>`；`SampleReportDemo` 依序呼叫 heavy、tray、empty。

推算：重型探測車 6（探索兩次 3＋3）、樣本盒 4、空盒 0。本人實際輸出：

```text
重型探測車 樣本數=6
樣本盒 樣本數=4
空盒 樣本數=0
```

與推算相同（本人實測 `SampleReportDemo` 為 6、4、0）。能抓出「寫死數字」的額外輸入：放 9 份的盒子，AI 環境實際印出 `九份盒 樣本數=9`，同一次也印 `四份盒 樣本數=4`，表示數量真的是從各自物件取得。

### 編譯實驗：介面方法漏寫 public

把 `SampleTray.getSamples()` 的 `public` 拿掉，AI 環境（JDK 21）編譯器報：

```text
SampleTray.java:16: error: getSamples() in SampleTray cannot implement getSamples() in SampleSource
    int getSamples() {
        ^
  attempting to assign weaker access privileges; was public
```

介面方法自動是 public，實作時也必須寫 public。

### 追蹤：同一行程式，三個不同的 getSamples

| 呼叫 | source 宣告型態 | 實際物件 | 執行的 getSamples() | 數量來源 |
|---|---|---|---|---|
| `print("重型探測車", heavy)` | SampleSource | HeavyRover | Rover 的版本（繼承） | 探索兩次累積 3＋3 |
| `print("樣本盒", tray)` | SampleSource | SampleTray | SampleTray 的版本 | 建構時 4 |
| `print("空盒", empty)` | SampleSource | SampleTray | SampleTray 的版本 | 建構時 0 |

`HeavyRover` 自己沒寫 `getSamples()`，但繼承了 `Rover` 的，而 `Rover` 實作了介面，所以 `HeavyRover` 也是 `SampleSource`。

## D. 第一部分範例回顧（examples/）

三個範例由 AI 在 OpenJDK 21 分開編譯、執行（`javac -encoding UTF-8 -d out-examples examples/*.java`）：

| 範例 | 輸出 |
|---|---|
| ParcelDemo（抽象類別） | `書籍 3公斤 運費=90元`、`藥品 3公斤 運費=135元` |
| ScaleDemo（介面） | `行李箱 重量=13公斤`、`貓 重量=5公斤`、`咪咪：喵～`、`同一隻貓用 Weighable 變數讀取：5公斤` |
| FixtureDemo（巢狀類別、匿名類別） | `測試資料重量=2` 兩行 |

對應：`Parcel`→`Rover`、`fee()`→`explore()`、`ratePerKg()`→`exploreYield()`；`weigh(String, Weighable)`→`SampleReport.print(String, SampleSource)`，都是「用介面當參數型態，讓不同類別共用同一段程式」。

## E. AI 審查

詳見 `AI_USAGE.md`。教師模擬 AI 把 `print` 的參數寫成 `Rover`，在 ai-check 副本編譯會出現 `SampleTray cannot be converted to Rover`，改成 `SampleSource` 後重跑得到 6、4、0。

## F. 責任核對

- `Mission` 的欄位需要 `Rover`（需要整套探測車行為）；`SampleReport.print` 的參數需要 `SampleSource`（只需要讀一個數）。
- `SampleTray` 的箭頭接到 `SampleSource` 而不是 `Rover`：它只實作能力，不是探測車。
- 介面方法漏寫 `public`，編譯器**不會**接受（見 C 段的錯誤訊息）。

## 課後作業：SampleBatch

新增 `SampleBatch.java` 與 `SampleBatchDemo.java`；`SampleBatch implements SampleSource`，建構子收兩批數量，`getSamples()` 回傳合計；**沒有新增或修改 `SampleReport`**，直接呼叫既有的 `SampleReport.print`。

| 案例 | 兩批 | 預期總數 | 實際輸出（本人實測） | 漏算第一批會印 | 漏算第二批會印 |
|---|---|---:|---|---:|---:|
| 自選案例 | 3、8 | 11 | `混合樣本 樣本數=11` | 8 | 3 |
| 邊界 | 0、0 | 0 | `空批次 樣本數=0` | 0 | 0 |
| 一致性（同物件讀兩次） | 3、8 | 11 | `再次讀取 樣本數=11` | — | — |

兩批選 3 和 8（不同的正整數），所以漏算任何一批都能從數字看出來；0、0 只能驗證邊界，分不出漏算哪批，因此另外保留 3、8。原本的 `重型探測車 樣本數=6`、`樣本盒 樣本數=4` 結果不變。

**責任差別：** `Rover` 是一整個家族共用狀態（能源、樣本、行動次數）與探索流程，只有「每次探索得幾份」因車種而異，所以用抽象類別，共同流程寫一次、產量留給子類別補。`SampleBatch` 不是探測車，只具備「能提供樣本數」的能力，所以實作介面 `SampleSource` 就能接進同一個報表，不用改報表。

## G. 保存與取回

- 已完成：正式 `src` 重新編譯，本人執行 `CompareMissions`、`SampleReportDemo`、`SampleBatchDemo`（JDK 24.0.1）；已建立本週資料夾與兩份報告。
- 已排除：`out/`、`.class`、`experiments/`、`ai-check/`、`.idea/`、`.venv/`（`java-09/.gitignore` 與提交時不勾選）。
- 尚未完成：GitHub commit／push、到 GitHub 網頁核對、在原 repo 以外的位置 clone 重跑。因此本報告**不提供** commit 編號與 clone 輸出；這三項完成前不宣稱已驗證。
- 另外，本機的舊週次資料夾（`115_11_20`、`115_11_27`）曾由我自行搬動進 `Homework` 子資料夾，這與本週作業無關，不納入本次提交。

## 心得

這週最清楚的一點是「能編譯、輸出一樣」不等於理解：抽象化之後行為完全沒變，要靠編譯實驗才看得到抽象類別真的有在限制。另外 AI 回覆把參數寫成 `Rover` 時，輸出格式和讀取方式都對，錯在參數型態，只有在換成樣本盒時才會露出來。
