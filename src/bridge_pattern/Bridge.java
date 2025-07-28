package bridge_pattern;

class TvRemote {
    public void on() {
        System.out.println("Tv On");
    }

    public void off() {
        System.out.println("Tv Off");
    }
}

class MusicPlayerRemote {
    public void on() {
        System.out.println("Music Player On");
    }

    public void off() {
        System.out.println("Music Player Off");
    }
}

public class Bridge {
    public static void main(String[] args) {
        TvRemote tr = new TvRemote();
        tr.on();
        tr.off();

        MusicPlayerRemote mp = new MusicPlayerRemote();
        mp.on();
        mp.off();
    }
}
