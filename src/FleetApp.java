import java.util.ArrayList;
import java.util.Scanner;

public class FleetApp {
    private ArrayList<Vehicle> vehicles = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void run() {
        while (true) {
            System.out.println("1 Print");
            System.out.println("2 Add Car");
            System.out.println("3 Add Bus");
            System.out.println("4 Insurance");
            System.out.println("5 Older than N");
            System.out.println("6 Service");
            System.out.println("7 Quit");

            int c = scanner.nextInt();
            scanner.nextLine();

            switch (c) {
                case 1 -> print();
                case 2 -> addCar();
                case 3 -> addBus();
                case 4 -> insurance();
                case 5 -> older();
                case 6 -> service();
                case 7 -> { return; }
            }
        }
    }

    void print() {
        if (vehicles.isEmpty())
            System.out.println("No vehicles");
        for (Vehicle v : vehicles)
            System.out.println(v);
    }

    void addCar() {
        String m = scanner.nextLine();
        int y = scanner.nextInt();
        double p = scanner.nextDouble();
        int d = scanner.nextInt();
        scanner.nextLine();
        vehicles.add(new Car(m, y, p, d));
    }

    void addBus() {
        String m = scanner.nextLine();
        int y = scanner.nextInt();
        double p = scanner.nextDouble();
        int cap = scanner.nextInt();
        scanner.nextLine();
        vehicles.add(new Bus(m, y, p, cap));
    }

    void insurance() {
        double sum = 0;
        for (Vehicle v : vehicles)
            sum += v.calculateInsuranceFee();
        System.out.println(sum);
    }

    void older() {
        int cur = scanner.nextInt();
        int n = scanner.nextInt();
        scanner.nextLine();
        for (Vehicle v : vehicles)
            if (v.getAge(cur) > n)
                System.out.println(v);
    }

    void service() {
        for (Vehicle v : vehicles)
            if (v instanceof Servicable s)
                s.performService();
    }

    public static void main(String[] args) {
        new FleetApp().run();
    }
}
