package sample;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class TestMain {

	public static void main(String[] args) {
		getStringResponce("TEST");
	}

	public static void getStringResponce(String input) {

//		List<String> list = List.of("a", "b", "c", "e","d", "g","a","3", "2");
//		List<String> alist =  list.stream().filter( it -> it.equals("a")).collect(Collectors.toList());
//		System.out.println(alist);
//
//		List<String> sortedDistinct = list.stream().filter(string -> !string.startsWith("a")).distinct().sorted().toList();
//		System.out.println(sortedDistinct);
//
//		Stream<String> streams = list.stream();
//		streams.forEach(System.out::println);

		String[] array = { "a", "b", "c", "e", "d", "g", "a", "3", "2" };
		System.out.println(Arrays.asList(array).stream().distinct().sorted().toList());

		System.out.println(Arrays.asList(array).stream().distinct().sorted(Collections.reverseOrder()).toList());

		String[] array2 = { "a", "b", "c", "e", "d", "g", "3", "2", "b", "c", "e", "d" };

		Arrays.stream(array2).map(String::toUpperCase).forEach(System.out::println);

		Map<String, Integer> itemandCount = new HashMap<String, Integer>();
		for (String string : array2) {
			itemandCount.put(string, itemandCount.getOrDefault(string, 0) + 1);
		}
		System.out.println(itemandCount);

		String s = "Arunkishore";

		Map<Character, Integer> countMap = new HashMap<Character, Integer>();

		for (Character character : s.toCharArray()) {
			countMap.put(character, countMap.getOrDefault(character, 0) + 1);
		}

		countMap.forEach((k, v) -> {
			if (v > 1) {
				System.out.println(k+"-->"+v);
			}
		});

		countMap.entrySet().stream().filter(entry -> entry.getValue() > 1)
				.forEach(entry -> System.out.println(entry.getKey() + "--> " + entry.getValue()));

	}

}
