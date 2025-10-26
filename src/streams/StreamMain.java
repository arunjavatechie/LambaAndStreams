package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamMain {

	public static void main(String[] args) {
		
		List<Employee> employees = Arrays.asList(new Employee("Alice", 30, "IT"), new Employee("Bob", 28, "HR"),
				new Employee("Charlie", 35, "IT"), new Employee("David", 40, "Finance"), new Employee("Eve", 25, "HR"));

		Map<String, Long> departmentLsit = employees.stream()
				.collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
		departmentLsit.forEach((a, b) -> System.out.println("Depart : " + a + " and count is " + b));
		System.out.println("--------------Finf name starts with A-----------------------");

		List<String> names = List.of("Alice", "Bob", "Andrew", "Amanda");

		List<String> finalNames = names.stream().filter(name -> name.startsWith("A")).toList();
		finalNames.forEach(name -> System.out.println(name));
		System.out.println("--------------Find the maximum or minimum value-----------------------");

		List<Integer> numbers = List.of(5, 12, 3, 18, 7);
		Integer maxValue = numbers.stream().max(Integer::compare).get();
		System.out.println("maxValue : " + maxValue);

		List<Integer> numbersToFindMinimun = List.of(5, 12, 3, 18, 7);
		Integer minValue = numbersToFindMinimun.stream().min(Integer::compare).get();
		System.out.println("maxValue : " + minValue);

		System.out.println("--------------Sum of the integer list value-----------------------");
		List<Integer> countLisst = List.of(5, 12, 3, 18, 7);
		Integer finalSum = countLisst.stream().mapToInt(Integer::intValue).sum();
		System.out.println("Sum of all items : " + finalSum);

		System.out.println("--------------remove duplicates and sort-----------------------");
		List<Integer> duplist = List.of(5, 12, 12, 3, 18, 3, 18, 7);
		List<Integer> orderedNoDuplicates = duplist.stream().distinct().sorted().toList();
		System.out.println("ordered No Duplicates : " + orderedNoDuplicates);

		System.out.println("--------------reversesortOnAge-----------------------");

		List<Employee> reversesortOnAge = Arrays.asList(new Employee("Alice", 30, "IT"), new Employee("Bob", 28, "HR"),
				new Employee("Charlie", 35, "IT"), new Employee("David", 40, "Finance"), new Employee("Eve", 25, "HR"));
		List<Employee> reversesortOnAgeList = reversesortOnAge.stream()
				.sorted(Comparator.comparingInt(Employee::getAge).reversed()).toList();
		reversesortOnAgeList.forEach(em -> System.out.println(em.getName() + " : " + em.getAge()));

		System.out.println("--------------orderOnAge-----------------------");
		List<Employee> orderOnAge = reversesortOnAge.stream().sorted(Comparator.comparingInt(Employee::getAge))
				.toList();
		orderOnAge.forEach(em -> System.out.println(em.getName() + " : " + em.getAge()));

		List<Employee> onlyNeedAgeOFOne = Arrays.asList(new Employee("Alice", 30, "IT"), new Employee("Bob", 28, "HR"),
				new Employee("Charlie", 35, "IT"), new Employee("David", 40, "Finance"), new Employee("Eve", 25, "HR"));

		onlyNeedAgeOFOne.stream().filter(em -> em.getAge() > 30 && em.getName() == "David").forEach(em -> System.out
				.println(" Name : " + em.getName() + " Dept : " + em.getDepartment() + " Age : " + em.getAge()));

	}
}
