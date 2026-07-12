public class GPTCloneBench  {

public static String numLetters(String s) {
	
    return s.chars().boxed()
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream()
            .sorted(Map.Entry.comparingByKey())
            .map(entry -> "" + entry.getValue() + (char)entry.getKey().intValue())
            .collect(Collectors.joining());
		

	}


}