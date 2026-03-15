package java_practice.streamProblems.objectProblems;

import java.util.ArrayList;
import java.util.List;

public class EmployeeStreams {

    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Alice Johnson", 28, "Female", "Engineering", 2020, 75000.0));
        employees.add(new Employee(102, "Bob Smith", 35, "Male", "HR", 2015, 55000.0));
        employees.add(new Employee(103, "Charlie Brown", 40, "Male", "Finance", 2010, 82000.0));
        employees.add(new Employee(104, "Diana Prince", 30, "Female", "Marketing", 2018, 60000.0));
        employees.add(new Employee(105, "Ethan Hunt", 45, "Male", "Operations", 2005, 95000.0));
        employees.add(new Employee(106, "Fiona Davis", 32, "Female", "Engineering", 2019, 72000.0));
        employees.add(new Employee(107, "George Miller", 29, "Male", "Sales", 2021, 50000.0));
        employees.add(new Employee(108, "Hannah Lee", 38, "Female", "Finance", 2012, 83000.0));
        employees.add(new Employee(109, "Ian Clark", 27, "Male", "Engineering", 2023, 68000.0));
        employees.add(new Employee(110, "Julia Roberts", 36, "Female", "HR", 2016, 57000.0));



        //Print the unique names of all departments in the organisations
        System.out.println("Unique Department List");
        employees.stream().map(Employee::getDepartment).distinct().forEach(System.out::println);

        //find the no of male employee
        long maleCount=employees.stream().filter(e->e.getGender().equals("Male")).count();
        System.out.println("Male Count="+maleCount);

        //find the no of Female employee
        long femaleCount=employees.stream().filter(e->e.getGender().equals("Female")).count();
        System.out.println("Male Count="+femaleCount);

    }
}
