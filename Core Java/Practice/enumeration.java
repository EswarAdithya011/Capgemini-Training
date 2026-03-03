package Practice;

enum Day {
    SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY
}

enum Coffee {
    SMALL(50), MEDIUM(70), LARGE(100);

    int price;

    Coffee(int price) {
        this.price = price;
    }

    int getPrice() {
        return price;
    }
}

public class enumeration {
    public static void main(String[] args) {
        Day today = Day.MONDAY;
        // System.out.println(today);
        // System.out.println(Day.valueOf("MONDAY"));
        // switch (today) {
        // case MONDAY:
        //     System.out.println("It's Monday!");
        //     break;

        // default:
        //     break;
        // }
        Coffee c = Coffee.MEDIUM;
        System.out.println(c.getPrice());
    }
}