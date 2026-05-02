package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.List;

public class ClientDemo {

    // Shared SessionFactory
    static SessionFactory factory =
            new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

    public static void main(String[] args) {

        // I.  Insert records using persistent objects
        insertRecords();

        // Show all records after insert
        fetchAllRecords();

        // II. Delete record by ID using HQL named parameters
        deleteRecord(2);  // deletes payment with ID = 2
        deleteRecord(3);  // deletes payment with ID = 3

        // Show remaining records after delete
        System.out.println("\n📋 Records After Deletion:");
        fetchAllRecords();

        factory.close();
    }

    // ── I. INSERT using Persistent Object ─────────────────────────────────
    static void insertRecords() {
        Session session     = factory.openSession();
        Transaction tx      = session.beginTransaction();

        Payment p1 = new Payment(
                "Rahul Sharma", 5000.00, "Success",
                LocalDate.of(2024, 1, 10), "UPI");

        Payment p2 = new Payment(
                "Priya Reddy", 12000.50, "Pending",
                LocalDate.of(2024, 2, 15), "Net Banking");

        Payment p3 = new Payment(
                "Anil Kumar", 3500.75, "Failed",
                LocalDate.of(2024, 3, 20), "Credit Card");

        Payment p4 = new Payment(
                "Sneha Patel", 8900.00, "Success",
                LocalDate.of(2024, 4, 5), "Debit Card");

        // Save using persistent objects
        session.save(p1);
        session.save(p2);
        session.save(p3);
        session.save(p4);

        tx.commit();
        session.close();

        System.out.println("✅ Records Inserted Successfully!");
    }

    // ── II. DELETE by ID using HQL Named Parameters ────────────────────────
    static void deleteRecord(int id) {
        Session session = factory.openSession();
        Transaction tx  = session.beginTransaction();

        // HQL Delete with named parameter :id
        String hql = "DELETE FROM Payment p WHERE p.id = :id";

        Query query = session.createQuery(hql);
        query.setParameter("id", id);   // named parameter

        int rowsDeleted = query.executeUpdate();

        tx.commit();
        session.close();

        System.out.println("🗑️  Deleted " + rowsDeleted +
                           " record(s) with ID = " + id);
    }

    // ── FETCH ALL Records ──────────────────────────────────────────────────
    static void fetchAllRecords() {
        Session session = factory.openSession();

        String hql = "FROM Payment";
        Query<Payment> query = session.createQuery(hql, Payment.class);
        List<Payment> list   = query.getResultList();

        System.out.println("\n📋 All Payment Records:");
        System.out.println("──────────────────────────────────────────────────");
        for (Payment p : list) {
            System.out.println(p);
        }
        System.out.println("──────────────────────────────────────────────────");

        session.close();
    }
}