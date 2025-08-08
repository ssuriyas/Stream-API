package com.az.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.stream.Collectors;

public class DemoStream {

	static List<Employee> employees = Arrays.asList(new Employee(1, "Abraham", 29, "IT", "Mumbai", 20000, "Male"),
			new Employee(2, "Mary", 27, "Sales", "Chennai", 25000, "Female"),
			new Employee(3, "Joe", 28, "IT", "Chennai", 22000, "Male"),
			new Employee(4, "John", 29, "Sales", "Gurgaon", 29000, "Male"),
			new Employee(5, "Liza", 25, "Sales", "Bangalore", 32000, "Female"),
			new Employee(6, "Peter", 27, "Admin", "Mumbai", 31500, "Male"),
			new Employee(7, "Harry", 30, "Research", "Kochi", 21000, "Male"));

	public static void main(String[] args) {

		// Find the employee who has second highest salary

		Employee secondHighest = employees.stream().sorted(Comparator.comparing(Employee::getSalary)).skip(1)
				.findFirst().get();

		System.out.println(employees.stream().map(Employee::getSalary).sorted().collect(Collectors.toSet()));
		employees.stream().sorted(Comparator.comparing(Employee::getSalary)).map(Employee::getName)
				.forEach(System.out::println);
		System.out.println(secondHighest);
		
		//Find the highest salary in each department
		
		Map<String, Optional<Employee>> out = employees.stream()
				.collect(Collectors.groupingBy(Employee :: getDepartNames, Collectors.maxBy(Comparator.comparing(Employee :: getSalary))));
		System.out.println(out);
		
		//Find the average salary in all departments

		System.out.println(employees.stream().collect(Collectors.groupingBy(Employee :: getDepartNames, Collectors.averagingDouble(Employee :: getSalary))));
		
		//Find the Employee who stays in Delhi and sort them by their names

		System.out.println(employees.stream().filter(n -> n.getAddress().equals("Chennai")).map(Employee :: getName).sorted().collect(Collectors.toList()));
		
		//Find the department who is having maximum number of employee

		System.out.println(employees.stream().collect(Collectors.groupingBy(Employee :: getDepartNames)));
		
		Map<String, List<Employee>> maxEmpByDept = employees.stream().collect(Collectors.groupingBy(Employee :: getDepartNames));
		
		System.out.println(maxEmpByDept);
		
		for(Entry<String, List<Employee>> map : maxEmpByDept.entrySet()) {
			
			System.out.println(map.getKey() +  " :: " + map.getValue().size());
		}
		
		//Find the average age of male and female employee
		
		Double i = employees.stream().filter(n -> n.getGender().equals("Male")).collect(Collectors.averagingInt(Employee :: getAge));
		System.out.println(i);
		Map<String, Double> average = employees.stream().collect(Collectors.groupingBy(Employee :: getGender, Collectors.averagingInt(Employee :: getAge)));
		System.out.println(average);
		
		//Find the list of employees whose age is in between 26 and 31

		System.out.println(employees.stream().filter(n -> n.getAge() < 30 && n.getAge() > 26).collect(Collectors.toList()));
		
		//Find the list of employees whose age is less than 30

		System.out.println(employees.stream().filter(age -> age.getAge() < 30).map(Employee :: getName).collect(Collectors.toList()));
		
		
		//Find the count of employee in each department

		System.out.println(employees.stream().collect(Collectors.groupingBy(Employee :: getDepartNames, Collectors.counting())));
	
		//Find all department names

		System.out.println(employees.stream().map(n -> n.getDepartNames()).collect(Collectors.toList()));
		
		//Find the max age of employees

		System.out.println(employees.stream().max(Comparator.comparing(Employee :: getAge)));
		
		int maxAge = employees.stream().mapToInt(emp -> emp.getAge()).max().getAsInt();
		
		//Find the total count of employees using stream

		Long inte = employees.stream().count();
		
		System.out.println(inte);

		//Group The employees By Department Names

		System.out.println(employees.stream().collect(Collectors.groupingBy(Employee :: getDepartNames)));
		
		//Find list of employees whose name starts with alphabet A

		List<String> sEmployess = employees.stream().filter(n -> n.getName().toLowerCase().startsWith("a")).map(emp -> "Name : " + emp.getName() + ", age : " + emp.getAge()).collect(Collectors.toList());
	
		System.out.println(sEmployess);
	}
}
