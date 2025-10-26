package lambda;

import java.util.ArrayList;
import java.util.List;

public class LambdaWithfunctionalInterface {

	public static void main(String[] args) {
		LambdaInterface linterface = (a, b) -> a + b;
		System.out.println(linterface.add(6, 7));

		List<String> strings = new ArrayList<String>();
		strings.add("Arun");
		strings.add("Kishore");
		strings.add("Maragani");
		System.out.println("Before" + strings);
		LambdaInterfaceDelete delete = (i) -> {
			return strings.remove(i);
		};
		boolean isDeleted = delete.delete("Maragani");
		System.out.println("AFter" + strings);

		LambdaInterfaceDisplay display = () -> System.out.println(isDeleted);
		display.show();
	}
}
