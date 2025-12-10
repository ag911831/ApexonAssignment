package com.example.Test;

import com.example.Test.goldmansachs.*;
import org.apache.el.lang.FunctionMapperImpl;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@SpringBootApplication
public class TestApplication {

	public static void main(String[] args) {
        Question7 question7 = new Question7();

        question7.insert("ash");
        System.out.println(question7.search("as"));
        System.out.println(question7.prefix("ashisj"));





    }


//        List<Integer> list = Arrays.asList(1,2,3,4,5);
//
//        double num = list.stream().map(e -> e * e).collect(Collectors.summarizingInt(Integer::intValue)).getSum();
//
//        System.out.println(num);
//
//        List<String> strs = Arrays.asList("u1,apple,PURCHASE,3", "u1,apple,RETURN,1", "u1,banana,PURCHASE,2", "u2,apple,PURCHASE,5", "u2,banana,RETURN,2");
//
//        Map<String,HashMap<String,Integer>> map = new HashMap<>();
//        for(String s : strs){
//            String[] arr = s.split(",");
//            String user = arr[0];
//            String item = arr[1];
//            String action = arr[2];
//            int qty = Integer.parseInt(arr[3]);
//
//            map.putIfAbsent(user, new HashMap<>());
//            HashMap<String, Integer> userMap = map.get(user);
//
//            int oldValue = userMap.getOrDefault(item, 0);
//
//            if (action.equals("PURCHASE")) {
//                userMap.put(item, oldValue + qty);
//            } else if (action.equals("RETURN")) {
//                userMap.put(item, oldValue - qty);
//            }
//
//        }
//
//        for(Map.Entry<String,HashMap<String,Integer>> mapEntry : map.entrySet()){
//            System.out.println(mapEntry.getKey()+"   " + mapEntry.getValue());
//        }

//        List<Employee> employees = new ArrayList<>();
//
//        employees.add(new Employee(1, "Alice", 50000.0, 101));
//        employees.add(new Employee(2, "Bob", 60000.0, 102));
//        employees.add(new Employee(3, "Charlie", 55000.0, 101));
//        employees.add(new Employee(4, "David", 70000.0, 103));
//        employees.add(new Employee(5, "Eve", 65000.0, 102));
//
//        Map<Integer, Optional<Employee>> map = employees.stream().collect(Collectors.groupingBy(Employee::getDepartmentId, Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));
//
//        System.out.println(map.entrySet());

//}
//
//static class Employee{
//    int id;
//    String name;
//    Double salary;
//    int departmentId;
//
//    public Employee(int id, String name, Double salary, int departmentId) {
//        this.id = id;
//        this.name = name;
//        this.salary = salary;
//        this.departmentId = departmentId;
//    }
//
//    public int getId() {
//        return id;
//    }
//
//    public void setId(int id) {
//        this.id = id;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public Double getSalary() {
//        return salary;
//    }
//
//    public void setSalary(Double salary) {
//        this.salary = salary;
//    }
//
//    public int getDepartmentId() {
//        return departmentId;
//    }
//
//    public void setDepartmentId(int departmentId) {
//        this.departmentId = departmentId;
//    }
//    }
}