/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bsr;
import java.util.*;
/**
 *
 * @author pc
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner obj = new Scanner(System.in);
        CustomerList s1 = new CustomerList();
        s1.init();
        
        BusRegistration b1 = new BusRegistration();
        b1.init();
        
        BusReservation r1 = new BusReservation();
        r1.init();
        
        int choice = -1;
        while (choice != 10) 
		{
            try {
                System.out.print("Select an option (1,2,3,4,5,6,7,8,9,10): ");
                choice = obj.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                obj.nextLine(); // Clear the invalid input
                continue; // Restart the loop
    }
			System.out.println ("*");
            System.out.println("1. Customer Registration");
            System.out.println("2. Show Customers");
            System.out.println("3. Bus Registration");
            System.out.println("4. Show Buses");
            System.out.println("5. Search for a bus");
            System.out.println("6. Reserve a seat");
            System.out.println("7. Cancel reservation");
            System.out.println("8. Show Reservations");
            System.out.println("9. Show Waiting List");
            System.out.println("10. Exit");
            System.out.print("Select an option (1,2,3,4,5,6,7,8,9,10):");
            
            choice = obj.nextInt();
            
            if (choice == 1) 
			{
                System.out.println ("Customer Registration");
				System.out.println ("*");
                System.out.print("Enter Customer_ID: ");
                int id = obj.nextInt();
                System.out.print("Enter Customer Name: ");
                String na = obj.next();
                System.out.print("Enter Mobile number: ");
                int m_no = obj.nextInt();
                System.out.print("Enter Email: ");
                String email = obj.next();
                System.out.print("Enter Age: ");
                int age = obj.nextInt();
                System.out.print("Enter City: ");
                String city = obj.next();
                
                s1.addcustomer(id, na, m_no, email, age, city);
                System.out.println("Customer Registration Successful!");
            }
            else if (choice == 2) 
			{
                System.out.println ("Show Customer");
				System.out.println ("*");
                s1.showcustomer();
            }
            else if (choice == 3) 
			{
                System.out.println ("Bus Registration");
				System.out.println ("");
                System.out.print("Enter Bus Number: ");
                int b_no = obj.nextInt();
                System.out.print("Enter Total Number of Seats Available: ");
                int t_seat = obj.nextInt();
                System.out.print("Enter Bus Starting Point: ");
                String s_p = obj.next();
                System.out.print("Enter Bus Ending Point: ");
                String e_p = obj.next();
                System.out.print("Enter Journey Starting Time: ");
                int s_time = obj.nextInt();
                System.out.print("Enter Fare Amount: ");
                int fare = obj.nextInt();
                
                b1.addbus(b_no, t_seat, s_p, e_p, s_time, fare);
                System.out.println("Bus Registration Successful!");
            }
            else if (choice == 4) 
			{
                System.out.println("Show Buses");
                System.out.println("");
                b1.showbus();
            }
            else if (choice == 5) 
			{
                System.out.println("Search for a bus");
                System.out.println("");
                System.out.print("Enter Bus Number: ");
                int b_no = obj.nextInt();
                BusNode bus = b1.searchbus(b_no);
                if (bus != null) {
                    System.out.println("Bus Number: " + bus.busNumber);
                    System.out.println("Total Seats: " + bus.totalSeats);
                    System.out.println("Start Point: " + bus.startPoint);
                    System.out.println("End Point: " + bus.endPoint);
                    System.out.println("Start Time: " + bus.startTime);
                    System.out.println("Fare: " + bus.fare);
                } else 
				{
                    System.out.println("No bus was located.");
                }
            }
            else if (choice == 6) 
			{
                System.out.println("Reserve a seat");
                System.out.println("");
                System.out.print("Enter Bus Number: ");
                int b_no = obj.nextInt();
				if (b1.searchbus(b_no) == null) 
				{
					System.out.println("Bus not registered.");
					continue;
				}
				
                System.out.print("Enter Mobile Number: ");
                int m_no = obj.nextInt();
                          
				CustomerNode customer = s1.searchcustomer(m_no);
				if (s1.searchcustomer(m_no) == null) 
				{
					System.out.println("Customer not registered.");
					continue;
				}
                System.out.print("Enter number of seats to reserve: ");
                int seats = obj.nextInt();
                
                r1.reserveSeat(b_no, m_no, seats, b1, s1);
            }
            else if (choice == 7) 
			{
                System.out.println("Cancel reservation");
                System.out.println("");
                System.out.print("Enter Bus Number: ");
                int b_no = obj.nextInt();
                System.out.print("Enter Mobile Number: ");
                int m_no = obj.nextInt();
                
                r1.cancelReservation(b_no, m_no, b1, s1);
            }
            else if (choice == 8) 
			{
                System.out.println("Show Reservations");
                System.out.println("*");
                r1.showReservations(s1, b1);
            }
            else if (choice == 9) 
			{
                System.out.println("Show Waiting List");
                System.out.println("*");
                r1.showWaitingList(s1, b1);
            }
        } // end of while
        System.out.println("Exiting");
    }
}

