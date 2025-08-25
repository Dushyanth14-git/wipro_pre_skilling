package com.example.hiborm;

import com.example.hiborm.model.Employee;
import com.example.hiborm.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class NativeSqlOperations {

    public void createEmployee(Employee employee) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            // Using native SQL for insertion
            session.createNativeQuery("INSERT INTO employee (name, email) VALUES (?, ?)", Employee.class)
                   .setParameter(1, employee.getName())
                   .setParameter(2, employee.getEmail())
                   .executeUpdate();
            transaction.commit();
            System.out.println("Employee created successfully using Native SQL: " + employee.getName());
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public Employee readEmployeeById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Using native SQL for selection
            return (Employee) session.createNativeQuery("SELECT * FROM employee WHERE id = ?", Employee.class)
                    .setParameter(1, id)
                    .getSingleResult();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Employee> readAllEmployees() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Using native SQL for selection of all records
            return session.createNativeQuery("SELECT * FROM employee", Employee.class).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void updateEmployee(Employee employee) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            // Using native SQL for update
            session.createNativeQuery("UPDATE employee SET name = ?, email = ? WHERE id = ?", Employee.class)
                   .setParameter(1, employee.getName())
                   .setParameter(2, employee.getEmail())
                   .setParameter(3, employee.getId())
                   .executeUpdate();
            transaction.commit();
            System.out.println("Employee updated successfully using Native SQL: " + employee.getName());
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public void deleteEmployee(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            // Using native SQL for deletion
            session.createNativeQuery("DELETE FROM employee WHERE id = ?", Employee.class)
                   .setParameter(1, id)
                   .executeUpdate();
            transaction.commit();
            System.out.println("Employee with ID " + id + " deleted successfully using Native SQL.");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }
}