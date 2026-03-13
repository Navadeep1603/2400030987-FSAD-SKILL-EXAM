package com.klef.fsat.exam;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {

    public static void main(String[] args) {

        // Build SessionFactory from hibernate.cfg.xml
        SessionFactory sessionFactory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        // ========================================
        // I. Insert records using a persistent object
        // ========================================
        Session session1 = sessionFactory.openSession();
        Transaction tx1 = session1.beginTransaction();

        Booking b1 = new Booking("Flight to New York", "2026-03-15", "Confirmed");
        Booking b2 = new Booking("Hotel Reservation", "2026-03-16", "Pending");
        Booking b3 = new Booking("Car Rental", "2026-03-17", "Confirmed");
        Booking b4 = new Booking("Train to Boston", "2026-03-18", "Cancelled");
        Booking b5 = new Booking("Conference Room", "2026-03-19", "Confirmed");

        session1.save(b1);
        session1.save(b2);
        session1.save(b3);
        session1.save(b4);
        session1.save(b5);

        tx1.commit();
        session1.close();

        System.out.println("===================================");
        System.out.println("Records inserted successfully!");
        System.out.println("===================================");

        // ========================================
        // II. View all records without using a WHERE clause
        //     using HQL with positional parameters
        // ========================================
        Session session2 = sessionFactory.openSession();

        @SuppressWarnings("unchecked")
        Query<Booking> query = session2.createQuery("FROM Booking b ORDER BY b.id");

        List<Booking> bookingList = query.getResultList();

        System.out.println("\n===================================");
        System.out.println("All Booking Records (HQL Query)");
        System.out.println("===================================");

        for (Booking booking : bookingList) {
            System.out.println(booking);
        }

        System.out.println("===================================");
        System.out.println("Total Records: " + bookingList.size());
        System.out.println("===================================");

        session2.close();
        sessionFactory.close();
    }
}
