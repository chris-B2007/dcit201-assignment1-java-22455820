public class Intern extends Employee {
    private static final double STIPEND = 1200.0;
    public Intern(String name, String staffId){
        super(name, staffId, STIPEND);

    }
    @override
    public String getRole(){
        return "Intern";
    }
}