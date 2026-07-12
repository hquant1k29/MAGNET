public class GPTCloneBench  {

public static void countString(String str) {
	
    str.chars().boxed().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
    .forEach((k, v) -> System.out.println("Number of Occurrence of '" + (char)k.intValue() + "' is: " + v));
		

	}


}