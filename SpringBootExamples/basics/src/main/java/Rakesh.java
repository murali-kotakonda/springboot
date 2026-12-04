import java.time.*;
import java.time.format.DateTimeFormatter;

class Rakesh {
    int p, q;                      
    Rakesh(int a, int b, int c) {
        System.out.println(a + " " + b + " " + c);
    }
    Rakesh() {
        System.out.println("Hello World");
    }
    Rakesh(int p, int q) {
        this.p = p;
        this.q = q;
    }
    public void show() {            // 'public' spelled correctly
        System.out.println(p + " " + q);
    }public static void main(String[] args) {
    Rakesh a1 = new Rakesh(10, 20, 30);
    Rakesh a2 = new Rakesh(89, 90);
    Rakesh a3 = new Rakesh();      
    a2.show();
    a3.show();
        String s = generateSS2();
        System.out.println(s);
        s = generateSSN(
                "John",
                "Smith",
                LocalDate.of(1990, 5, 15)
        );
        System.out.println(s);
    }

    //Approach -1 Prefer the random number Generated using date-time
    public static String generateSSNOld() {
        long time = System.currentTimeMillis();

        // 001-899
        int area = (int)((time / 1000000) % 899) + 1;

        // 01-99
        int group = (int)((time / 1000) % 99) + 1;

        // 0001-9999
        int serial = (int)(time % 9999) + 1;

        return String.format("%03d-%02d-%04d",
                area,
                group,
                serial);
    }

    public static String generateSS2(){
        String digits = String.format("%09d",
                System.currentTimeMillis() % 1_000_000_000L);

        return String.format("%s-%s-%s",
                digits.substring(0, 3),
                digits.substring(3, 5),
                digits.substring(5));
    }



    //Approach -2  random number Generated using user basic info
    public static String generateSSN(
            String firstName,
            String lastName,
            LocalDate  dob) {
        // 001-899
        int area = Math.abs(lastName.hashCode()) % 899 + 1;
        // 01-99
        int group = (dob.getMonthValue() % 99) + 1;
        // 0001-9999
        int serial = Math.abs(
                (firstName + dob).hashCode()) % 9999 + 1;

        return String.format("%03d-%02d-%04d",
                area,
                group,
                serial);
    }
}