public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String givenString = "JanetJackson";
		
    Map<Character, Long> frequencyList = givenString.chars()
        .mapToObj(c -> (char) c)
        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
        
    frequencyList.forEach((k, v) ->  {
		
        if (v > 1)  {
			
            System.out.println(k + ":" + v);
				
        
			}
    
		});
		

	}


}