
import java.io.*;
import java.util.Scanner;

/*Interface for file Operations*/
interface fileOperations {

    void writeToFile();

    void readFromFile();
}


/*Paretrn Class person */
class person {

    String name;

    person(String name) {
        this.name = name;
    }
}

/*Class emplyee extends person */
class employee extends person implements fileOperations {

    int empId;
    String role;

    employee(int empId, String name, String role) {
        super(name); // call parent class constructor
        this.empId = empId;
        this.role = role;
    }

    public void writeToFile() {
        try {
            FileWriter Details = new FileWriter("Employee.txt", true);
            Details.write("Employee Id : " + empId + ", Name : " + name + ", Role : " + role + "\n");
            Details.close();
        } catch (Exception e) {
            System.out.println("An error occurred while writing to file.");
        }
    }

    public void readFromFile() {
        try {
            BufferedReader Details = new BufferedReader(new FileReader("Employee.txt"));
            String line;

            System.out.println("Employee Details :-) ");

            while ((line = Details.readLine()) != null) {
                System.out.println(line);
            }
            Details.close();
        } catch (Exception e) {
            System.out.println("An error occurred while reading from file.");
        }
    }
}

/*Creating a classs for Menu*/
class menu implements fileOperations {

    int itemId;
    String itemName;
    double price;
    String DishFrom;

    menu(int itemId, String itemName, double price, String DishFrom) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.price = price;
        this.DishFrom = DishFrom;
    }

    public void writeToFile() {
        try {
            FileWriter Details = new FileWriter("Menu.txt", true);
            Details.write("Item Id : " + itemId + ", Item Name : " + itemName + ", Price : " + price + ", Dish From : " + DishFrom + "\n");
            Details.close();
        } catch (Exception e) {
            System.out.println("An error occurred while writing to file.");
        }
    }

    public void readFromFile() {
        try {
            BufferedReader Details = new BufferedReader(new FileReader("Menu.txt"));
            String line;

            System.out.println("Menu Details :-) ");

            while ((line = Details.readLine()) != null) {
                System.out.println(line);
            }
            Details.close();
        } catch (Exception e) {
            System.out.println("An error occurred while reading from file.");
        }
    }
}

/*Guest Class*/
class guest extends person implements fileOperations {

    String phone;
    String orders;

    boolean payment = false;

    guest(String name, String phone, String orders) {
        super(name);
        this.phone = phone;
        this.orders = orders;
    }

    public void writeToFile() {
        try {
            FileWriter Details = new FileWriter("Guest.txt", true);
            Details.write("Name : " + name + ", Phone : " + phone + ", Orders : " + orders + ", Payment Status : " + payment + "\n");
            Details.close();
        } catch (Exception e) {
            System.out.println("An error occurred while writing to file.");
        }
    }

    public void readFromFile() {
        try {
            BufferedReader Details = new BufferedReader(new FileReader("Guest.txt"));
            String line;

            System.out.println("Guest Details :-) ");

            while ((line = Details.readLine()) != null) {
                System.out.println(line);
            }
            Details.close();
        } catch (Exception e) {
            System.out.println("An error occurred while reading from file.");
        }
    }
}

/*Main Class Resturent*/
public class restaurant {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            mainMenu();
        }
    }

    // Main Menu
    public static void mainMenu() {
        System.out.println("\n========== RESTAURANT MANAGEMENT SYSTEM ==========");
        System.out.println("1. Menu Management");
        System.out.println("2. Employee Management");
        System.out.println("3. Guest / Order Management");
        System.out.println("4. Exit");
        System.out.println("======================================================================");
        System.out.print("Enter your choice: ");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                menuManagement();
                break;
            case 2:
                employeeManagement();
                break;
            case 3:
                guestManagement();
                break;
            case 4:
                System.out.println("Thank you for using the Restaurant Management System!");
                sc.close();
                System.exit(0);
            default:
                System.out.println("Invalid choice! Please try again.");
        }
    }

    // Menu Management Submenu
    public static void menuManagement() {
        while (true) {
            System.out.println("\n----- MENU MANAGEMENT -----");
            System.out.println("1. Add New Dish");
            System.out.println("2. View All Dishes");
            System.out.println("3. Back to Main Menu");
            System.out.println("======================================================================");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addDish();
                    break;
                case 2:
                    viewDishes();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    // Employee Management Submenu
    public static void employeeManagement() {
        while (true) {
            System.out.println("\n----- EMPLOYEE MANAGEMENT -----");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Back to Main Menu");
            System.out.println("======================================================================");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    viewEmployees();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    // Guest Management Submenu
    public static void guestManagement() {
        while (true) {
            System.out.println("\n----- GUEST MANAGEMENT -----");
            System.out.println("1. Add New Guest");
            System.out.println("2. Take Order");
            System.out.println("3. View Guest Orders");
            System.out.println("4. Back to Main Menu");
            System.out.println("======================================================================");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addGuest();
                    break;
                case 2:
                    takeOrder();
                    break;
                case 3:
                    viewGuests();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    // Methods for Menu Management
    public static void addDish() {
        System.out.print("Item ID: ");
        int itemId = sc.nextInt();
        sc.nextLine();

        System.out.print("Item Name: ");
        String itemName = sc.nextLine();

        System.out.print("Price: ");
        double price = sc.nextDouble();
        sc.nextLine();

        System.out.print("Dish From: ");
        String dishFrom = sc.nextLine();

        menu m = new menu(itemId, itemName, price, dishFrom);
        m.writeToFile();
        System.out.println("Dish Added Successfully!");
    }

    public static void viewDishes() {
        menu menuView = new menu(0, "", 0.0, "");
        menuView.readFromFile();
    }

    // Methods for Employee Management
    public static void addEmployee() {
        System.out.print("Employee ID: ");
        int empId = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Role: ");
        String role = sc.nextLine();

        employee e = new employee(empId, name, role);
        e.writeToFile();
        System.out.println("Employee Added Successfully!");
    }

    public static void viewEmployees() {
        employee empView = new employee(0, "", "");
        empView.readFromFile();
    }

    // Methods for Guest Management
    public static void addGuest() {
        sc.nextLine();
        System.out.print("Guest Name: ");
        String guestName = sc.nextLine();

        System.out.print("Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Orders: ");
        String orders = sc.nextLine();

        guest g = new guest(guestName, phone, orders);
        g.writeToFile();
        System.out.println("Guest Added Successfully!");
    }

    public static void takeOrder() {
        System.out.println("Taking Order - Enter Guest Details:");
        addGuest();
    }

    public static void viewGuests() {
        guest guestView = new guest("", "", "");
        guestView.readFromFile();
    }
}
