public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String name = "RammsteinRocks";
		
    
    Map<Character, Integer> characterCountMap = name.chars()
        .boxed()
        .collect(Collectors.toMap(
        // key = char
        k -> Character.valueOf((char) k.intValue()),
        v -> 1, // 1 occurence
        Integer::sum));
		 // counting
        
    characterCountMap.entrySet().stream()
        .filter(p -> p.getValue() > 1)
        .forEach(p -> System.out.println(p.getKey() + " : " + p.getValue()));
		

	}


}