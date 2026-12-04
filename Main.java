package CRUD;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.io.Serializable;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Crud operation in heibernate");
        System.out.println("PRESS ONE TO CREATE A NEW RECORD - 1");
        System.out.println("PRESS TWO TO GET A  RECORD - 2");
        System.out.println("PRESS THREE TO UPDATE A  RECORD - 3");
        System.out.println("PRESS FOUR TO DELETE A  RECORD - 4");
        int key =sc.nextInt();
        switch (key){
            case 1:{
                int id=sc.nextInt();
                String name = sc.next();
                String gmail=sc.next();
                int mark=sc.nextInt();
                SessionFactory sf = new Configuration().configure().addAnnotatedClass(Create.class).buildSessionFactory();
                Session s=sf.openSession();
                Transaction bf= s.beginTransaction();
                Create c = new Create(id,name,gmail,mark);
                Serializable ss = (Serializable) s.save(c);
                System.out.println(ss);
                bf.commit();
                break;
            }
            case 2: {
                SessionFactory sf = new Configuration().configure().addAnnotatedClass(Create.class).buildSessionFactory();
                Session s=sf.openSession();
                Transaction bf= s.beginTransaction();
                System.out.println("ENTER  A ID TO DISPLAY THE DATA:");
                int id =sc.nextInt();
                String hql ="from Create where id="+id+"";
                Query res=s.createQuery(hql);
                List l = res.list();
                for(Object o :l){
                 System.out.println(o);
                }
                break;
            }
            case 3:{
                System.out.println("ENTER A ID TO UPDATE THE RECORD");
                 int id = sc.nextInt();
                SessionFactory sf = new Configuration().configure().addAnnotatedClass(Create.class).buildSessionFactory();
                Session s=sf.openSession();
                Transaction bf= s.beginTransaction();
                Create c = s.get(Create.class,id);
                System.out.println("YOU NEED TO CHANGE TH NAME MEANS -1");
                System.out.println("YOU NEED TO CHANGE TH EMAIL MEANS -2");
                System.out.println("YOU NEED TO CHANGE TH MARK MEANS -3");
                int change=sc.nextInt();
                if(change==3) {
                    System.out.println("GIVE THE MARK TO CHANGE");
                    int mark=sc.nextInt();
                    c.setMark(mark);
                } else if (change==2) {
                    System.out.println("GIVE THE EMAIL TO CHANGE");
                    String email=sc.next();
                    c.setEmail(email);
                } else if (change==1) {
                    System.out.println("GIVE THE NAME TO CHANGE");
                      String name =sc.next();
                      c.setName(name);
                }
                bf.commit();
             break;
            }
            case 4:{
                System.out.println("ENTER A ID TO DELETE THE RECORD");
                int id=sc.nextInt();
                SessionFactory sf = new Configuration().configure().addAnnotatedClass(Create.class).buildSessionFactory();
                Session s=sf.openSession();
                Transaction bf= s.beginTransaction();
                Create c = new Create(id);
                s.delete(c);
                bf.commit();
            }
        }

    }
}
