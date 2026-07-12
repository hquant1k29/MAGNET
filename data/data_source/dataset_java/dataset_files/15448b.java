public class GPTCloneBench  {

public static void countString(String str) {
	
    str.chars().mapToObj(i -> (char)i)
    .collect(Collectors.toMap(Function.identity(), i -> 1, Integer::sum))
    .forEach((k, v) -> System.out.println("Number of Occurrence of '" + k + "' is: " + v));
		

	}


}