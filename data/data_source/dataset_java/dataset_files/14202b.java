public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    List<String> keywords = Arrays.asList("Apple", "Ananas", "Mango", "Banana", "Beer");
		
    LinkedHashMap<Character, List<String>> result = new LinkedHashMap<>();
		
    keywords.forEach(k ->  {
		
        char firstChar = k.charAt(0);
			
        result.putIfAbsent(firstChar, new ArrayList<>());
			
        result.get(firstChar).add(k);
			
    
		});
		
    result.values().forEach(list -> list.sort(String::compareTo));
		
    System.out.println(result);
		

	}


}