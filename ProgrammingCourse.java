package cms;

public class ProgrammingCourse implements Course {

    @Override
    public String getName() 
    {
        return "Programming Course";
    }

    @Override
    public double getPrice()
    {
        return 5000;
    }
}