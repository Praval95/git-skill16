package com.demo.main;

import com.demo.dao.StudentDao;

public class App {
    public static void main(String[] args) {
        StudentDao dao = new StudentDao();

        System.out.println("\n1) HQL Named Params:");
        dao.findByDeptAndMinCgpa_Named("CSE", 7.5).forEach(System.out::println);

        System.out.println("\n2) HQL Positional Params:");
        dao.findByDeptAndMinCgpa_Positional("IT", 7.0).forEach(System.out::println);

        System.out.println("\n3) HQL Aggregates:");
        dao.deptWiseSummary_HQL().forEach(
            t -> System.out.println("Dept=" + t.get("dept") + ", Total=" + t.get("total"))
        );

        System.out.println("\n4) Paging (Top Marks):");
        dao.topByMarks_Paged(1, 3).forEach(System.out::println);
    }
}
