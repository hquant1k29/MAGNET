public class GPTCloneBench  {

public static void CountbyChar (String s)  {
	
    Map<Character, Long> letterCountMap = 
        s.chars()
        .mapToObj(c -> (char) c)
        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
    letterCountMap.forEach((key,value) -> System.out.println(value + "( for" + key + " )"));
		

	}


}