
import java.util.Scanner;

class ElectricityBill {
    int consumerId;
    String consumerName;
    int units;
    double billAmount;

    ElectricityBill(int id, String name, int units) {
        consumerId = id;
        consumerName = name;
        this.units = units;
    }

    void calculateBill() {
        if (units <= 100) {
            billAmount = units * 2.0;
        } else if (units <= 200) {
            billAmount = (100 * 2.0) + (units - 100) * 3.0;
        } else {
            billAmount = (100 * 2.0) + (100 * 3.0)
                         + (units - 200) * 5.0;
        }
    }

    void displayBill() {
        System.out.println("\n----- Electricity Bill -----");
        System.out.println("Consumer ID: " + consumerId);
        System.out.println("Consumer Name: " + consumerName);
        System.out.println("Units Consumed: " + units);
        System.out.println("Total Bill: Rs. " + billAmount);
    }
}

public class ElectricityBillDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Consumer ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Consumer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Units Consumed: ");
        int units = sc.nextInt();

        ElectricityBill e = new ElectricityBill(id, name, units);

        e.calculateBill();
        e.displayBill();

        sc.close();
    }
}
