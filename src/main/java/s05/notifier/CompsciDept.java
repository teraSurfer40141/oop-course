class Student {
    private int ticks;
    public int getTicks() {
        return this.ticks;
    }
    public void setTicks(int ticks) {
        this.ticks = ticks;
    }
    public Student(int ticks){
        this.ticks = ticks;
    }
    public boolean pass() {
        return this.getTicks() >= 20;
    }
}
class NatSci extends Student{
    public NatSci (int ticks){
        super(ticks);
    }
    @Override
    public boolean pass() {
        return this.getTicks() >= 10;
    }
}