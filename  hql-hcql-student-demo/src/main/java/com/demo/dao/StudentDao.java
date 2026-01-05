package com.demo.dao;

import com.demo.entity.Student;
import com.demo.util.HibernateUtil;
import jakarta.persistence.Tuple;
import jakarta.persistence.TypedQuery;
import org.hibernate.Session;
import jakarta.persistence.criteria.*;
import java.util.List;

public class StudentDao {

    // 1. HQL Named parameters
    public List<Student> findByDeptAndMinCgpa_Named(String dept, double minCgpa) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "from Student s where s.dept = :dept and s.cgpa >= :minCgpa order by s.cgpa desc";
            return session.createQuery(hql, Student.class)
                    .setParameter("dept", dept)
                    .setParameter("minCgpa", minCgpa)
                    .getResultList();
        }
    }

    // 2. HQL Positional parameters
    public List<Student> findByDeptAndMinCgpa_Positional(String dept, double minCgpa) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "from Student s where s.dept = ?1 and s.cgpa >= ?2 order by s.cgpa desc";
            return session.createQuery(hql, Student.class)
                    .setParameter(1, dept)
                    .setParameter(2, minCgpa)
                    .getResultList();
        }
    }

    // 3. HQL Aggregates + Group By
    public List<Tuple> deptWiseSummary_HQL() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "select s.dept as dept, count(s.id) as total, avg(s.cgpa) as avgCgpa, max(s.marks) as maxMarks " +
                         "from Student s group by s.dept order by avg(s.cgpa) desc";
            return session.createQuery(hql, Tuple.class).getResultList();
        }
    }

    // 4. HQL Paging (Top marks)
    public List<Student> topByMarks_Paged(int pageNo, int pageSize) {
        int first = (pageNo - 1) * pageSize;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Student s order by s.marks desc", Student.class)
                    .setFirstResult(first)
                    .setMaxResults(pageSize)
                    .getResultList();
        }
    }

    // 5. Criteria (HCQL)
    public List<Student> findByDeptAndMinCgpa_Criteria(String dept, double minCgpa) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<Student> cq = cb.createQuery(Student.class);
            Root<Student> s = cq.from(Student.class);

            cq.select(s)
              .where(cb.and(
                      cb.equal(s.get("dept"), dept),
                      cb.greaterThanOrEqualTo(s.get("cgpa"), minCgpa)
              ))
              .orderBy(cb.desc(s.get("cgpa")));

            return session.createQuery(cq).getResultList();
        }
    }
}
