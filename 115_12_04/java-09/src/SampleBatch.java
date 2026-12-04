// 類別：SampleBatch（兩批樣本）
// 意義：地面站收到的兩批樣本，報表讀到的是兩批合計。
// 作用：實作既有介面 SampleSource，不修改 SampleReport 就能接上同一個報表。
// 使用約定：每批數量為 0 至 100 的整數；建構後不再改變，所以每次讀取都得到同一個數字。
public class SampleBatch implements SampleSource {
    // firstCount：第一批的樣本數。
    private final int firstCount;
    // secondCount：第二批的樣本數。
    private final int secondCount;

    // 建構子：記住兩批各自的數量。
    public SampleBatch(int firstCount, int secondCount) {
        this.firstCount = firstCount;
        this.secondCount = secondCount;
    }

    // getSamples：回傳兩批合計，讀取不改變狀態。
    @Override
    public int getSamples() {
        return firstCount + secondCount;
    }
}
