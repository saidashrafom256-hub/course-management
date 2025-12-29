package cms;

public class CourseFactory
{

    public static Course createCourse(String type)
    {

        if (type.equalsIgnoreCase("programming"))
        {
            return new ProgrammingCourse();
        } 
        else if (type.equalsIgnoreCase("design"))
        {
            return new DesignCourse();
        }

        return null;
    }
}