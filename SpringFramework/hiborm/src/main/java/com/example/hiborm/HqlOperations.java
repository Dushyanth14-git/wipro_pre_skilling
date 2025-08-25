package com.example.hiborm;

import com.example.hiborm.model.Employee;
import com.example.hiborm.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class HqlOperations {

    public void createEmployee(Employee employee) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(employee);
            transaction.commit();
            System.out.println("Employee created successfully using HQL: " + employee.getName());
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public Employee readEmployeeById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Employee.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Employee> readAllEmployees() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // HQL query to get all Employee objects
            return session.createQuery("from Employee", Employee.class).list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void updateEmployee(Employee employee) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            // Session's update method handles the HQL equivalent
            session.merge(employee);
            transaction.commit();
            System.out.println("Employee updated successfully using HQL: " + employee.getName());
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
            // HQL query for deletion
            session.createQuery("delete from Employee where id = :id")
                    .setParameter("id", id)
                    .executeUpdate();
            transaction.commit();
            System.out.println("Employee with ID " + id + " deleted successfully using HQL.");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }
}