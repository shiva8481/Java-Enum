enum TrafficSignal {
    RED,
    ORANGE,
    GREEN
}

public class TrafficSignals {

    public static void main(String[] args) {

        TrafficSignal signal = TrafficSignal.RED;

        switch (signal) {

            case RED:
                System.out.println("STOP");
                break;

            case ORANGE:
                System.out.println("READY");
                break;

            case GREEN:
                System.out.println("GO");
                break;
        }
    }
}