// 類別：SampleReport（樣本報表）
// 意義：地面站的共用報表工具。
// 作用：用一個 static 方法印出任何樣本來源的樣本數，每次一行。
public class SampleReport {
    // print：印一行「標籤 樣本數=數量」。參數型態是介面，任何樣本來源都能傳入。（TODO 4）
    public static void print(String label, SampleSource source) {
        System.out.println(label + " 樣本數=" + source.getSamples());
    }
}
