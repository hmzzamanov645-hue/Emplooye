import java.util.Scanner;

public class Freelancer extends Employee {
    public int project;
    public double projectSalary;

    @Override
    public void calculateSalary() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("lahiye sayi input");
        this.project = scanner.nextInt();
        System.out.println("lahiye qiymeti");
        this.projectSalary=scanner.nextDouble();
        System.out.println(project*projectSalary);
    }

}
