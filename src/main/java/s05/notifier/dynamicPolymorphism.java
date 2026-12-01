class digitalDevices {
    String sound = "beepboop";
    void playSound() {
        IO.println(sound);
    }
}
class phone extends digitalDevices{
    String sound = "ring ring";
    @Override
    void playSound() {
        IO.println(sound);
    }
}

digitalDevices X = new phone();
X.playSound();

//If this was only compiled, the output would be "beepboop" as the type of X is digitalDevices, and that's the only thing the compiler sees. But since this is Dynamic Polymorphism, when it runs, it checks to find out the type of X, and therefore conclude that it's a phone, which allows it to use the phone's playSound() method, which outputs "ring ring".