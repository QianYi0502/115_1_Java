# 第 9 週 AI 使用紀錄（115_12_04）

姓名：吳芊翊　學號：A114222036

來源分開標示：**第 1 列是教師課堂模擬審查**，**第 2 列是真實 AI（Claude）協助**。

| 來源與目的 | 人工草案與 Prompt 摘要 | 回覆摘要與採納理由 | 人工驗證與最小修正 |
|---|---|---|---|
| 課堂模擬（教師撰寫，非真實 AI 回覆），核對共用報表的參數 | 草案：報表要讀車和樣本盒，來源保存各自的資料，讀取不改狀態。共用方法為 `int getSamples()`，無參數。驗收：`重型探測車 樣本數=6`、`樣本盒 樣本數=4`、`空盒 樣本數=0` | 模擬回覆把 `print` 參數寫成 `Rover source`。取數量的方式可用，但接收 `Rover` 會排除樣本盒，**不採納參數型態** | 預測車能通過、盒不能。在 ai-check 副本編譯，`SampleTray cannot be converted to Rover`（`SampleReportDemo` 與 `SampleBatchDemo` 共 6 個錯誤）。把參數改為 `SampleSource` 後重跑，得到 6、4、0 三行 |
| 真實 AI（Claude），協助把第 9 週教材整理進專案並完成 TODO 與課後作業 | 提供教師 week09 壓縮檔與前幾週專案，請它依教材完成 `115_12_04`。AI 依 starter 與講義規格完成 TODO 1–4 及 `SampleBatch`，並編譯執行 | 採納：`StandardRover` 覆寫回 2、`Rover` 改 abstract 並 `implements SampleSource`、`SampleReport.print(String, SampleSource)`、`SampleBatch` 回傳兩批合計。理由：符合講義契約，且不改 `Mission`、`HeavyRover` | **本人在 IntelliJ（JDK 24.0.1）驗證**：`CompareMissions` 與第八週基準相同（6/5/3、8/6/2）；`HeavyRoverTry` 15 項全部相符；`SampleReportDemo` 為 6、4、0；`SampleBatchDemo` 為 11、0、11、6、4；B4 實驗一出現 `Rover is abstract; cannot be instantiated`。**AI 環境（JDK 21）補充**：B4 實驗二、漏寫 public 的錯誤、放 9 份的盒子印 9（沒有寫死） |

## 說明與未執行事項

- 本人執行：上述 IntelliJ（JDK 24.0.1）編譯、五個程式的執行與 B4 實驗一；程式與報告初稿由 AI 協助完成，我依 AI 指示操作並核對輸出。
- AI 環境（OpenJDK 21）執行：B4 實驗二、漏寫 public、放 9 份樣本盒、ai-check 副本，已在報告中標示。
- 教師模擬 AI 的回覆不是真實 AI 輸出，已與第 2 列分開。
- 尚未做 GitHub commit／push 與重新 clone 驗證，不宣稱完成。

## 補強 Prompt（E 段四項需求）

- 呼叫者：地面站的 `SampleReport.print` 要同時處理探測車、樣本盒與兩批樣本。
- 必要操作：共用方法為 `int getSamples()`，無參數，回傳目前樣本數。
- 限制：各來源自己保存資料；讀取不改變狀態；`print` 的參數型態必須是介面 `SampleSource`，不可寫成 `Rover`。
- 驗收案例：完成任務的重型車印 `重型探測車 樣本數=6`；放 4 份的樣本盒印 `樣本盒 樣本數=4`；空盒印 `空盒 樣本數=0`；兩批 3、8 印 `混合樣本 樣本數=11`。

## 反思

AI 能很快補齊 TODO，但是否正確要靠基準輸出、15 項比對和編譯實驗來驗證。這次也再次看到：參數型態寫成 `Rover` 時輸出格式沒錯，只有換成非探測車的來源才會失敗，所以測試案例要刻意包含不同種類的來源。
