public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    List<String> keywords = Arrays.asList("Apple", "Ananas", "Mango", "Banana", "Beer");
		
    HashMap<Character, List<String>> result = new HashMap<>();
		
    for(String k : keywords)  {
		
        char firstChar = k.charAt(0);
			
        result.computeIfAbsent(firstChar, list -> new ArrayList<>()).add(k);
			
    
		}
    result.forEach((character, strings) -> Collections.sort(strings));
		
    System.out.println(result);
		

	}


}