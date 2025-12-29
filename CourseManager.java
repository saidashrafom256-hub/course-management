package cms;

import java.util.ArrayList;
import java.util.List;

public class CourseManager 
{

    private static CourseManager instance;

    private List<Course> courses = new ArrayList<>();

    private CourseManager() {
    }

    public static CourseManager getInstance() 
    {
        if (instance == null)
        {
            instance = new CourseManager();
        }
        return instance;
    }

    public void addCourse(Course course)
    {
        courses.add(course);
    }

    public List<Course> getCourses() 
    {
        return courses;
    }
}