/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bsr;
/**
 *
 * @author pc
 */
public class BusNode {
    int busNumber;
    int totalSeats;
    String startPoint;
    String endPoint;
    int startTime;
    int fare;
    BusNode next;

    public BusNode(int bNumber, int tSeats, String sPoint, String ePoint, int sTime, int fare) 
	{
        this.busNumber = bNumber;
        this.totalSeats = tSeats;
        this.startPoint = sPoint;
        this.endPoint = ePoint;
        this.startTime = sTime;
        this.fare = fare;
        this.next = null;
    }
}
