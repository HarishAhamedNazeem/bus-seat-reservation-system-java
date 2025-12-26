/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bsr;
/**
 *
 * @author pc
 */
public class BusReservation {
    ReservationNode head, tail;
    ReservationNode waitlistHead, waitlistTail;

    public void init() 
	{
        head = null;
        tail = null;
        waitlistHead = null;
        waitlistTail = null;
    }

    public void reserveSeat(int busNumber, int m_no, int seats, BusRegistration b1, CustomerList s1)
	{
        BusNode bus = b1.searchbus(busNumber);
        if (bus == null) 
		{
            System.out.println("No bus was located.");
            return;
        }
		
		CustomerNode customer = s1.searchcustomer(m_no);
		if (customer == null) 
		{
			System.out.println("No customer was located.");
			return;
		}

        if (bus.totalSeats >= seats) 
		{
            ReservationNode r1 = new ReservationNode(busNumber, m_no, seats);
            if (head == null) 
			{
                head = r1;
                tail = r1;
                tail.next = null;
            } else 
			{
                tail.next = r1;
                r1.next = null;
                tail = r1;
            }
            bus.totalSeats -= seats;
			System.out.println(customer.name +",Thank you for reserving from ABC Pvt Ltd. Have a safe Journey!");
        } 
		else 
		{
            ReservationNode r1 = new ReservationNode(busNumber, m_no, seats);
            if (waitlistHead == null) 
			{
                waitlistHead = r1;
                waitlistTail = r1;
                waitlistTail.next = null;
            } else 
			{
                waitlistTail.next = r1;
                r1.next = null;
                waitlistTail = r1;
            }
            System.out.println("Insufficient number of seats available. Added to waiting list.");
        }
    }

    public void cancelReservation(int busNumber, int m_no, BusRegistration b1, CustomerList s1) {
        ReservationNode r = head, prev = null;
        while (r != null && (r.busNumber != busNumber || r.m_no != m_no)) {
            prev = r;
            r = r.next;
        }
        if (r != null) {
            if (prev != null) {
                prev.next = r.next;
            } else {
                head = r.next;
            }
            BusNode bus = b1.searchbus(busNumber);
            bus.totalSeats += r.seatsReserved;
			CustomerNode customer = s1.searchcustomer(r.m_no);
            System.out.println(customer.name +", Your reservation has been cancelled!");

            if (waitlistHead != null) {
                ReservationNode waitlistNode = waitlistHead;
                waitlistHead = waitlistHead.next;
                reserveSeat(waitlistNode.busNumber, waitlistNode.m_no, waitlistNode.seatsReserved, b1,s1);
            }
        } else {
            System.out.println("Reservation not found."); 
        }
    }

    public void showReservations(CustomerList s1, BusRegistration b1) 
	{
        ReservationNode r = head;
        System.out.println("Bus Number" + "\t" + "Bus Fare" + "\t" + "Mobile Number" + "\t" + "Customer Name" + "\t" + "Seats Reserved");
		
        while (r != null) 
		{
			BusNode bus = b1.searchbus(r.busNumber);
			CustomerNode customer = s1.searchcustomer(r.m_no);
            System.out.println(r.busNumber + "\t" + bus.fare + "\t" +r.m_no + "\t" + customer.name + "\t" +r.seatsReserved);
            r = r.next;
        }
    }

    public void showWaitingList(CustomerList s1, BusRegistration b1) 
	{
        ReservationNode r = waitlistHead;
        System.out.println("Bus Number" + "\t" + "\t" + "Customer Name" + "Mobile Number" + "\t" + "Seats Reserved");
        while (r != null) 
		{
			BusNode bus = b1.searchbus(r.busNumber);
			CustomerNode customer = s1.searchcustomer(r.m_no);
			if (bus != null && customer != null) 
			{
				System.out.println(r.busNumber + "\t" + bus.fare + "\t" + "\t"+ customer.name + "\t" + r.m_no );
			}
            
            r = r.next;
        }
    }
}
