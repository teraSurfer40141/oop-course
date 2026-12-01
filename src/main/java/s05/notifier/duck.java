interface Swimmer {
    default String move() { return "swim"; }
}
interface Walker {
    default String move() { return "walk"; }
}
static class Animal {
    public String move() { return "run"; }
}
static class Dog extends Animal implements Walker { }

static class Duck extends Animal implements Swimmer, Walker {
    @Override
    public String move() {return Swimmer.super.move() + " and " + Walker.super.move();}}