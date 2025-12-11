package org;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter name, price, no of pages of a book");
        Book book = new Book(scanner.next(), scanner.nextInt(), scanner.nextInt());

        System.out.println("enter name, gender, age address of the author");
        Author author = new Author(scanner.next(), scanner.next(), scanner.nextInt(), scanner.next());
        book.setAuthor(author);

        SessionFactory sessionFactory = new Configuration().configure("hibernate.config.xml").buildSessionFactory();
        Session session = sessionFactory.openSession();

        Transaction transaction = session.beginTransaction();
        session.persist(book);
        transaction.commit();
        session.close();
        sessionFactory.close();
        scanner.close();
    }
}