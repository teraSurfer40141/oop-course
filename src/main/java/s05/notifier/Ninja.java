interface Ninja {
    void shootShuriken();
    void smokeBomb();
    void assassinate();
    void disguise();
}

class NinjaEmployee implements Ninja extends Employee {
    public NinjaEmployee (String name, int age, String position){
        super(name, age, position);
    }

    @Override
    public void doWork() {
        System.out.println("Doing work now...");
    }
    @Override
    public void shootShuriken() {
        System.out.println("Shooting shuriken!");
    }

    @Override
    public void smokeBomb() {
        System.out.println("Using smoke bomb!");
    }

    @Override
    public void assassinate() {
        System.out.println("Assassinating target!");
    }

    @Override
    public void disguise() {
        System.out.println("Disguising as employee!");
    }
}