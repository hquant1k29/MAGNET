public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String name = "AnuvratAnuvrat";
		
    ConcurrentSkipListMap<Character, Integer> skipListMap = new ConcurrentSkipListMap<>();
		
    for (char c : name.toCharArray())  {
		
        skipListMap.put(c, skipListMap.getOrDefault(c, 0) + 1);
			
    
		}
    skipListMap.entrySet().stream().filter(x -> x.getValue() > 1).forEach(x -> System.out.println(x.getKey()+ ":" +x.getValue()));
		

	}


}