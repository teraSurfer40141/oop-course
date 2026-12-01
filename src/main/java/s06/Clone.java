public interface Cloneable{
}

public class Copy implements java.lang.Cloneable{
    private String mName; 
    private int[] mData;
    public Copy(Copy toCopy) {
        this.mName = toCopy.mName;
        this.mData = toCopy.mData;
    }
    @Override
    public Copy clone(){
        try {
            Copy c = (Copy) super.clone();
            return c;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
