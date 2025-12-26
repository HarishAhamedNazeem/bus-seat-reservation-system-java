/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bsr;

/**
 *
 * @author pc
 */
public class BusRegistration {
    BusNode head, tail;

    public void init() 
	{
        head = null;
        tail = null;
    }

    public void addbus(int bNumber, int tSeats, String sPoint, String ePoint, int sTime, int fare) 
	{
        BusNode b1 = new BusNode(bNumber, tSeats, sPoint, ePoint, sTime, fare);
        if (head == null) 
		{
            head = b1;
            tail = b1;
            tail.next = null;
        } 
		else 
		{
            tail.next = b1;
            b1.next = null;
            tail = b1;
        }
    }

    public void showbus() 
	{
        BusNode b = head;
        System.out.println("Bus Number" + "\t" + "Total Seats" + "\t" + "Start Point" + "\t" + "End Point" + "\t" + "Start Time" + "\t" + "Fare");
        while (b != null) 
		{
            System.out.println(b.busNumber + "\t" + "\t"+ b.totalSeats +  "\t" +"\t" + b.startPoint + "\t" +"\t" + b.endPoint + "\t" +"\t" + b.startTime + "\t" +"\t" + b.fare);
            b = b.next;
        }
    }

    public BusNode searchbus(int busNumber) 
	{
        BusNode b = head;
        while (b != null) 
		{
            if (b.busNumber == busNumber) 
			{
                return b;
            }
            b = b.next;
        }
        return null;
    }
}

