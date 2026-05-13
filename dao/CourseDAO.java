package dao;

import config.JPAUtil;
import java.util.List;
import javax.persistence.EntityManager;
import models.Course;

public class CourseDAO {

    public List<Course> getAllCourses() {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                    "SELECT c FROM Course c",
                    Course.class
            ).getResultList();

        } finally {
            em.close();
        }
    }
}