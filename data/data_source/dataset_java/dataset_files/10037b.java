public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String name = "BelieversNeverDie";
		
    char [] inArray = name.toCharArray();
		
    
    HashMap <Character, Integer> frequencyOfChar = new HashMap<>();
		
    for (char element : inArray)  {
		
        frequencyOfChar.put(element, frequencyOfChar.containsKey(element) ? frequencyOfChar.get(element) + 1 : 1);
			
    
		}
    
    frequencyOfChar.entrySet().stream()
        .filter(entry -> entry.getValue() > 1)
        .forEach(entry -> System.out.println(entry.getKey() + ":" + entry.getValue()));
		

	}


}