/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bsr;
/**
 *
 * @author pc
 */
public class CustomerNode {
    int C_ID;
    String name;
    int m_no;
    String e_mail;
    int age;
    String city;
    CustomerNode next;

    public CustomerNode(int id, String na, int m_no, String email, int age, String city) 
	{
        this.C_ID = id;
        this.name = na;
        this.m_no = m_no;
        this.e_mail = email;
        this.age = age;
        this.city = city;
        this.next = null;
    }
}
