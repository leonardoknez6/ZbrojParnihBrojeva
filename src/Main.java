public class Main {
    public static void main(String[] args) {
        int zbroj = 0;

        for (int i = 99; i <= 201; i++) {
            if (i % 2 == 0) {
                zbroj += i;
            }
        }

        System.out.println("Zbroj parnih brojeva od 99 do 201 je: " + zbroj);
    }
}