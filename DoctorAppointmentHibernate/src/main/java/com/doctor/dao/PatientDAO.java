package com.doctor.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.doctor.entity.Patient;
import com.doctor.util.HibernateUtil;

public class PatientDAO {

    public void savePatient(Patient p) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(p);
            tx.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Patient> getAllPatients() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Patient", Patient.class).list();
        }
    }
}
