/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bsr;

/**
 *
 * @author pc
 */
public class ReservationNode {
    int busNumber;
    int m_no;
    int seatsReserved;
    ReservationNode next;

    public ReservationNode(int busNumber, int m_no, int seats) 
	{
        this.busNumber = busNumber;
        this.m_no = m_no;
        this.seatsReserved = seats;
        this.next = null;
    }
}
