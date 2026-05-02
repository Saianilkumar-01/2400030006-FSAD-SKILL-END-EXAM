package com.klef.fsad.exam;


import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class ClientDemo 
{
	public static void main(String args[])
	{
		ClientDemo cd = new ClientDemo();
		//cd.addProject();
		cd.viewProjectById();
	}
	
	public void addProject()
	{
	    Configuration cfg = new Configuration();
	    cfg.configure("hibernate.cfg.xml");

	    SessionFactory sf = cfg.buildSessionFactory();
	    Session session = sf.openSession();

	    Scanner sc = new Scanner(System.in);

	    Project project = new Project();

	    System.out.println("Enter Project Name:");
	    String name = sc.nextLine();

	    System.out.println("Enter Project Description:");
	    String description = sc.nextLine();

	    System.out.println("Enter Project Status:");
	    String status = sc.nextLine();

	    System.out.println("Enter Project Date:");
	    String date = sc.nextLine();

	    project.setName(name);
	    project.setDescription(description);
	    project.setStatus(status);
	    project.setDate(date);

	    Transaction tx = session.beginTransaction();

	    session.persist(project);

	    tx.commit();

	    System.out.println("Project Added Successfully");

	    session.close();
	    sf.close();
	}
	
	public void viewProjectById()
	{
	    Configuration cfg = new Configuration();
	    cfg.configure("hibernate.cfg.xml");

	    SessionFactory sf = cfg.buildSessionFactory();
	    Session session = sf.openSession();

	    Scanner sc = new Scanner(System.in);

	    System.out.println("Enter Project ID:");
	    int id = sc.nextInt();

	    Project project = session.find(Project.class, id);

	    if(project != null)
	    {
	        System.out.println("Project Details");
	        System.out.println("ID          : " + project.getId());
	        System.out.println("Name        : " + project.getName());
	        System.out.println("Description : " + project.getDescription());
	        System.out.println("Status      : " + project.getStatus());
	        System.out.println("Date        : " + project.getDate());
	    }
	    else
	    {
	        System.out.println("Project Not Found");
	    }

	    session.close();
	    sf.close();
	}
}
