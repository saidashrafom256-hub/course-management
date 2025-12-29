package cms;

public class DesignCourse implements Course
{

    @Override
    public String getName() 
    {
        return "Design Course";
    }

    @Override
    public double getPrice()
    {
        return 4000;
    }
}