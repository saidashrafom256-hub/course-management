package cms;

import org.junit.Test;
import static org.junit.Assert.*;

public class CourseFactoryTest {

    @Test
    public void testCreateProgrammingCourse()                           
    {
        Course course = CourseFactory.createCourse("programming");
        assertNotNull(course);
        assertEquals("Programming Course", course.getName());
    }

    @Test
    public void testCreateInvalidCourse() 
    {
        Course course = CourseFactory.createCourse("wrong");
        assertNull(course);
    }
}