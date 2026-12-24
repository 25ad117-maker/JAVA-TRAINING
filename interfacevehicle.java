package oops;

interface gps {
    void navigation();
}

interface musicplayer {
    void playback();
}

class car implements gps,musicplayer {
    public void navigation() {
        System.out.println("gps navigation started ");
    }

    public void playback() {
        System.out.println("music started");
    }
}

public class interfacevehicle {
    public static void main(String[] args) {
        car obj = new car();
        obj.navigation();
        obj.playback();
    }
}
