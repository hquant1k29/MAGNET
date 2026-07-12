public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String name = "AnuvratAnuvra";
		
    Map<Character, Integer> counts = name.chars().boxed()
        .collect(Collectors.toMap(
            // key = char
            k -> Character.valueOf((char) k.intValue()),
            v -> Integer.valueOf(1),
            // value = count
            Integer::sum));
		
    counts.entrySet().stream().filter(e -> e.getValue() > 1).forEach(e -> System.out.println(e.getKey() + ":" + e.getValue()));
		

	}


}