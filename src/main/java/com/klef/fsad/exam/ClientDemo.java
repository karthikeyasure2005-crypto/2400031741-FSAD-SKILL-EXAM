package com.klef.fsad.exam;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class ClientDemo 
{

 public static void main(String[] args) 
 {

  Session session = HibernateUtil.getSessionFactory().openSession();
  Transaction tx = session.beginTransaction();

  // Insert record
  Transport t = new Transport(1,"Bus","10-03-2026","Available");
  session.save(t);

  tx.commit();

  // HQL Query (View all records)
  Query<Transport> q = session.createQuery("from Transport", Transport.class);

  List<Transport> list = q.list();

  for(Transport tr : list)
  {
   System.out.println(tr.getId()+" "+tr.getName()+" "+tr.getDate()+" "+tr.getStatus());
  }

  session.close();

 }

}