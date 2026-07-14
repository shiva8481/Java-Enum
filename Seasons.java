enum Season {
    SUMMER,
    WINTER,
    RAINY,
    SPRING
}

public class Seasons {

    public static void main(String[] args) {

        Season season = Season.SUMMER;

        switch (season) {

            case SUMMER:
                System.out.println("Hot Weather");
                break;

            case WINTER:
                System.out.println("Cold Weather");
                break;

            case RAINY:
                System.out.println("Carry an Umbrella");
                break;

            case SPRING:
                System.out.println("Pleasant Weather");
                break;
        }
    }
}