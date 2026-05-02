package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;

public class ClientDemo {

    public static void main(String[] args) {
        // Build the SessionFactory from hibernate.cfg.xml
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

        // Perform Operations
        insertRecord(factory);
        
        // Assuming the first inserted record gets ID = 1. Update as needed.
        updateRecord(factory, 1);

        // Close factory
        factory.close();
    }

    /**
     * I. Insert a new record into the database.
     */
    private static void insertRecord(SessionFactory factory) {
        Session session = factory.openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            // Create a new CustomerAccount object
            CustomerAccount newAccount = new CustomerAccount(
                    "John Doe",
                    "Premium Customer Account",
                    LocalDate.now(),
                    "ACTIVE"
            );

            // Save the object to the database (persist)
            session.persist(newAccount);

            transaction.commit();
            System.out.println("Record Inserted Successfully: " + newAccount);
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    /**
     * II. Update fields such as Name or Status based on the ID.
     */
    private static void updateRecord(SessionFactory factory, int accountId) {
        Session session = factory.openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            // Retrieve the persistent object based on ID
            CustomerAccount accountToUpdate = session.get(CustomerAccount.class, accountId);

            if (accountToUpdate != null) {
                // Update fields
                System.out.println("Before Update: " + accountToUpdate);
                accountToUpdate.setName("Johnathan Doe");
                accountToUpdate.setStatus("INACTIVE");
                
                // Hibernate automatically updates the database when transaction is committed 
                // for persistent objects, but merge() can be used explicitly.
                session.merge(accountToUpdate);

                transaction.commit();
                System.out.println("Record Updated Successfully: " + accountToUpdate);
            } else {
                System.out.println("Customer Account with ID " + accountId + " not found.");
            }

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}