package com.hibernate_lab;

import com.hibernate_lab.entities.Student;
import com.hibernate_lab.entities.StudentAddress;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hibernate-lab");

        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            Student student = new Student("Ahmed");

            StudentAddress address =
                    new StudentAddress("Tahrir Street", "Cairo");

            // Set the owning side only
            student.setAddress(address);

            // Intentionally NOT calling address.setStudent(student)

            em.persist(student);

            em.getTransaction().commit();

            System.out.println("\n===== BEFORE CLEAR =====");

            System.out.println(
                    "Student ID: " + student.getId()
            );

            System.out.println(
                    "Address ID: " + address.getId()
            );

            System.out.println(
                    "Address.student: " + address.getStudent()
            );

            // Detach all managed entities
            em.clear();

            System.out.println("\n===== AFTER RELOAD =====");

            Student loadedStudent =
                    em.find(Student.class, student.getId());

            StudentAddress loadedAddress =
                    em.find(StudentAddress.class, address.getId());

            System.out.println(
                    "Loaded Student ID: " + loadedStudent.getId()
            );

            System.out.println(
                    "Loaded Address ID: "
                            + loadedStudent.getAddress().getId()
            );

            System.out.println(
                    "Loaded Address's Student ID: "
                            + (loadedAddress.getStudent() == null
                            ? null
                            : loadedAddress.getStudent().getId())
            );

        } catch (Exception e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            e.printStackTrace();

        } finally {

            em.close();
            emf.close();
        }
    }
}