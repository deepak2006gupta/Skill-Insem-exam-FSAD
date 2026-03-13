package com.klef.fsad.exam;

import java.util.Date;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo
{
 public static void main(String[] args)
 {
  Scanner sc = new Scanner(System.in);

  Configuration cfg = new Configuration();
  cfg.configure();

  SessionFactory sf = cfg.buildSessionFactory();
  Session session = sf.openSession();

  Transaction tx = session.beginTransaction();

  // USER INPUT
  System.out.print("Enter Restaurant ID: ");
  int id = sc.nextInt();
  sc.nextLine();

  System.out.print("Enter Restaurant Name: ");
  String name = sc.nextLine();

  System.out.print("Enter Status: ");
  String status = sc.nextLine();

  System.out.print("Enter Location: ");
  String location = sc.nextLine();

  // INSERT RECORD
  Restaurant r = new Restaurant();
  r.setId(id);
  r.setName(name);
  r.setStatus(status);
  r.setLocation(location);
  r.setDate(new Date());

  session.save(r);

  tx.commit();

  System.out.println("Restaurant Inserted");

  // HQL UPDATE USING USER INPUT
  Transaction tx2 = session.beginTransaction();

  System.out.print("Enter ID to update: ");
  int uid = sc.nextInt();
  sc.nextLine();

  System.out.print("Enter new Name: ");
  String newName = sc.nextLine();

  System.out.print("Enter new Status: ");
  String newStatus = sc.nextLine();

  String hql = "update Restaurant set name=:name, status=:status where id=:id";

  Query q = session.createQuery(hql);

  q.setParameter("name", newName);
  q.setParameter("status", newStatus);
  q.setParameter("id", uid);

  int result = q.executeUpdate();

  tx2.commit();

  System.out.println(result + " record updated");

  session.close();
  sf.close();
  sc.close();
 }
}