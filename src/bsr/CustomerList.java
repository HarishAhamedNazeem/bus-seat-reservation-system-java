/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bsr;

/**
 *
 * @author pc
 */
public class CustomerList {
    CustomerNode head, tail;

    public void init() 
	{
        head = null;
        tail = null;
    }

    public void addcustomer(int id, String na, int m_no, String email, int age, String city) 
	{
        CustomerNode c1 = new CustomerNode(id, na, m_no, email, age, city);
        if (head == null) 
		{
            head = c1;
            tail = c1;
            tail.next = null;
        } else {
            tail.next = c1;
            c1.next = null;
            tail = c1;
        }
    }

    public void showcustomer() 
	{
        CustomerNode a = head;
        System.out.println("C_ID" + "\t" + "Name" + "\t" + "Mobile Number" + "\t" + "E_mail" + "\t" + "Age" + "\t" + "City");
        while (a != null) 
		{
            System.out.println(a.C_ID + "\t" + a.name + "\t" + a.m_no + "\t" + "\t" + a.e_mail + "\t" + a.age + "\t" + a.city);
            a = a.next;
        }
    }

    public CustomerNode searchcustomer(int m_no) 
	{
        CustomerNode n = head;
        while (n != null) 
		{
            if (n.m_no == m_no) 
			{
                return n;
            }
            n = n.next;
        }
        return null;
    }
}
