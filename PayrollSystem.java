class Employee{
    private int employeeId;
    private String employeeName;
    private double salary;

    Employee(int employeeId,String employeeName,double salary){
        this.employeeId=employeeId;
        this.employeeName=employeeName;
        this.salary=salary;
    }
    public int getId(){
        return employeeId;
    }
    public String getName(){
        return employeeName;
    }
    public double getSalary(){
        return salary;
    }
    public void setId(int employeeId){
        this.employeeId=employeeId;
    }
    public void setName(String employeeName){
        this.employeeName=employeeName;
    }
    public void setSalary(double salary){
        this.salary=salary;
    }
}

public class PayrollSystem {
    public static void main(String[] args){
        Employee e=new Employee(101,"sai",0.0);
        e.setSalary(50000);
        System.out.println(e.getId());
        System.out.println(e.getName());
        System.out.println(e.getSalary());
        System.out.println(".......");
        e.setSalary(60000);
        System.out.println(e.getId());
        System.out.println(e.getName());
        System.out.println(e.getSalary());
    }
}
