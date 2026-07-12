public class GPTCloneBench  {

public static void countString (String str)  {
	
    str.chars().mapToObj(c -> (char) c)
    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
        .forEach((k, v) -> System.out.println("Number of Occurrence of '" + k + "' is: " + v));
		

	}


}