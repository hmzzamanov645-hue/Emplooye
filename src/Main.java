import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int a =0;
        ArrayList<Employee> employeeArrayList=new ArrayList<>();
        FullTimeEmployee fullTimeEmployee=new FullTimeEmployee();
        PartTimeEmployee partTimeEmployee=new PartTimeEmployee();
        Freelancer freelancer=new Freelancer();
        employeeArrayList.add(fullTimeEmployee);
        employeeArrayList.add(partTimeEmployee);
        employeeArrayList.add(freelancer);
        for (Employee employee: employeeArrayList){
            employee.calculateSalary();
        }


        

    }
}