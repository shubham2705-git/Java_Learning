package CustomSorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MainClass {
    public static void main(String[] args) {
        List<Employee> list = new ArrayList<Employee>();
        list.add(new Employee(1,"rahul",30000));
        list.add(new Employee(2,"amit",50000));
        list.add(new Employee(3,"rohit",40000));

        Comparator<Employee> c = (e1,e2)->Integer.compare(e2.salary,e1.salary);
        Collections.sort(list,c);
        for(Employee e:list){
            System.out.println(
                    e.id+" "+e.name+" "+e.salary
            );
        }
    }
}
