package com.example.dao;

import com.example.entity.Student;
import com.example.util.HybernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class StudentDao {

    // insert
    public int insertStudent(Student student) {
        Transaction tx = null;

        try (Session session = HybernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Integer id = (Integer)session.save(student);
            tx.commit();
            return id;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            return -1;
        }
    }

    public boolean updateStudentEmail(int id, String newEmail) {
        Transaction tx = null;
        try (Session session = HybernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Student s = session.get(Student.class, id);
            if (s == null) return false;
            s.setEmail(newEmail);
            tx.commit();
            return true;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            return false;
        }
    }

    public boolean deleteStudent(int id) {
        Transaction tx = null;
        try (Session session = HybernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Student s = session.get(Student.class, id);
            if (s == null) return false;
            session.remove(s);          // delete
            tx.commit();
            return true;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            return false;
        }
    }

    // get data by id
    public Student getStudentById(int id) {
        try (Session session = HybernateUtil.getSessionFactory().openSession()) {
            return session.get(Student.class, id);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            return null;
        }
    }
}
