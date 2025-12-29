package cms;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;

public class CourseFullTest 
{


    @Test
    public void testCreateProgrammingCourse() 
    {
        Course c = CourseFactory.createCourse("programming");
        assertNotNull(c);
    }

    @Test
    public void testCreateDesignCourse()
    {
        Course c = CourseFactory.createCourse("design");
        assertNotNull(c);
    }

    @Test
    public void testCreateCourseIgnoreCase() {
        Course c = CourseFactory.createCourse("PROGRAMMING");
        assertNotNull(c);
    }

    @Test
    public void testCreateInvalidCourse() 
    {
        Course c = CourseFactory.createCourse("wrong");
        assertNull(c);
    }


    @Test
    public void testProgrammingCourseName()
    {
        Course c = new ProgrammingCourse();
        assertEquals("Programming Course", c.getName());
    }

    @Test
    public void testDesignCourseName()
    {
        Course c = new DesignCourse();
        assertEquals("Design Course", c.getName());
    }

    @Test
    public void testCourseNameNotNull() 
    {
        Course c = new ProgrammingCourse();
        assertNotNull(c.getName());
    }

    @Test
    public void testCourseNameNotEmpty()
    {
        Course c = new DesignCourse();
        assertFalse(c.getName().isEmpty());
    }


    @Test
    public void testProgrammingCoursePrice() 
    {
        Course c = new ProgrammingCourse();
        assertEquals(5000, c.getPrice(), 0);
    }

    @Test
    public void testDesignCoursePrice() 
    {
        Course c = new DesignCourse();
        assertEquals(4000, c.getPrice(), 0);
    }

    @Test
    public void testPricePositive() 
    {
        Course c = new ProgrammingCourse();
        assertTrue(c.getPrice() > 0);
    }

    @Test
    public void testPriceNotNegative()
    {
        Course c = new DesignCourse();
        assertFalse(c.getPrice() < 0);
    }


    @Test
    public void testAddSingleCourse()
    {
        CourseManager manager = CourseManager.getInstance();
        manager.getCourses().clear(); 
        manager.addCourse(new ProgrammingCourse());
        assertEquals(1, manager.getCourses().size());
    }

    @Test
    public void testAddMultipleCourses() 
    {
        CourseManager manager = CourseManager.getInstance();
        manager.getCourses().clear(); 
        manager.addCourse(new ProgrammingCourse());
        manager.addCourse(new DesignCourse());
        assertEquals(2, manager.getCourses().size());
    }

    @Test
    public void testGetCoursesNotNull()
    {
        CourseManager manager = CourseManager.getInstance();
        List<Course> courses = manager.getCourses();
        assertNotNull(courses);
    }

    @Test
    public void testGetCoursesReturnsList() 
    {
        CourseManager manager = CourseManager.getInstance();
        assertTrue(manager.getCourses() instanceof List);
    }

    @Test
    public void automatedTest_CreateCourse() 
    {
        Course c = CourseFactory.createCourse("programming");
        assertNotNull(c);
    }
}