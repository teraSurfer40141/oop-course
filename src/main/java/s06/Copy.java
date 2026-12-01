public class Copy {
    private String mName; 
    private int[] mData;
    public Copy(Copy toCopy) {
        this.mName = toCopy.mName;
        this.mData = toCopy.mData;
    }
}
