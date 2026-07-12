public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String name = "AnuvratAnuvrat";
		
    Map <Character, Integer> frequencyMap = new LinkedHashMap <>();
		
    for (char c: name.toCharArray())  {
		
        frequencyMap.put(c, frequencyMap.getOrDefault(c, 0)+1);
			
    
		}
    frequencyMap.entrySet().removeIf(e -> e.getValue()==1);
		
    frequencyMap.forEach((k, v) -> System.out.println(k + ":" + v));
		

	}


}