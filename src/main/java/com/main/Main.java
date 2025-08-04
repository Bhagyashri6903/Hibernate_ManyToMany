package com.main;

import com.entity.Author;
import com.entity.Book;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Author.class);
        cfg.addAnnotatedClass(Book.class);

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Book b1 = new Book();
        b1.setId(1);
        b1.setTitle("Subhavyasha");

        Book b2 = new Book();
        b2.setId(2);
        b2.setTitle("JPA");

        Author a1 = new Author();
        a1.setId(101);
        a1.setName("Bhagyashri");
        a1.setBooks(Arrays.asList(b1, b2));

        Author a2 = new Author();
        a2.setId(102);
        a2.setName("Bhumi");
        a2.setBooks(Arrays.asList(b2));

        
        session.persist(b1);
        session.persist(b2);
        session.persist(a1);
        session.persist(a2);

        tx.commit();
        session.close();
        factory.close();
    }
}
