


public class Main   {
    public static void main(String[] args) {
        System.out.println("Главный поток запущен");

        for ( int i=1 ; i<100; i++) {
            new NewTread();
            }

        for (int i = 100; i > 90; i--) {
            System.out.println(i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Главный поток прерван");
            }
        }
        System.out.println("Главный поток завершен");
    }
}
