public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String name = "AnuvratAnuvrat";
		
    ConcurrentMap <Character, Integer> frequencyMap = new ConcurrentHashMap <>();
		
    for (char c : name.toCharArray())  {
		
        frequencyMap.putIfAbsent(c, 0);
			
        frequencyMap.put(c, frequencyMap.get(c) + 1);
			
    
		}
    frequencyMap.entrySet().stream().filter(x -> x.getValue() > 1).forEach(x -> System.out.println(x.getKey() + ":" + x.getValue()));
		

	}


}