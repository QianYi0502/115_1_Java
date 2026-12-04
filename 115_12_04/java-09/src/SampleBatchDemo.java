// 類別：SampleBatchDemo（課後作業示範入口）
// 意義：驗證 SampleBatch 能接上既有的 SampleReport.print。
// 作用：用自選的兩批數量（3、8）與邊界、重讀案例，各印一行報表。
public class SampleBatchDemo {
    // main：程式進入點。
    public static void main(String[] args) {
        // 案例一：兩批 3、8 份，預期合計 11（只算第一批會印 3，只算第二批會印 8）。
        SampleBatch mixed = new SampleBatch(3, 8);
        SampleReport.print("混合樣本", mixed);

        // 案例二（邊界）：兩批皆 0，預期 0。
        SampleBatch none = new SampleBatch(0, 0);
        SampleReport.print("空批次", none);

        // 案例三（一致性）：同一物件讀兩次，結果必須相同。
        SampleReport.print("再次讀取", mixed);

        // 原本的車與樣本盒結果不變（同一個報表入口）。
        Rover heavy = new HeavyRover(20, 0);
        new Mission(heavy).run(new int[] {1, 1, 2});
        SampleReport.print("重型探測車", heavy);
        SampleReport.print("樣本盒", new SampleTray(4));
    }
}
