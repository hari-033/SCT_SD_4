import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            FileWriter file = new FileWriter("products.csv");
            file.write("Product Name,Price,Rating\n");
            System.out.print("Enter number of products: ");
            int n = sc.nextInt();
            sc.nextLine();
            for (int i = 1; i <= n; i++) {
                System.out.println("\nEnter details of Product " + i);
                System.out.print("Enter product name: ");
                String name = sc.nextLine();
                System.out.print("Enter price: ");
                String price = sc.nextLine();
                System.out.print("Enter rating: ");
                String rating = sc.nextLine();
                file.write(
                        name + "," +
                        price + "," +
                        rating + "\n"
                );
            }
            file.close();
            System.out.println(
                    "\nProduct information saved successfully in products.csv"
            );
        } catch (IOException e) {
            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
        sc.close();
    }
}