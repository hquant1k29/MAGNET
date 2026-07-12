public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    List<String> keywords = Arrays.asList("Apple", "Ananas", "Mango", "Banana", "Beer");
		
    LinkedHashMap<Character, List<String>> result = new LinkedHashMap<>();
		
    for(String k : keywords)  {
		
        char firstChar = k.charAt(0);
			
        result.computeIfAbsent(firstChar, list -> new ArrayList<>()).add(k);
			
    
		}
    result.forEach((character, strings) -> strings.sort(Comparator.naturalOrder()));
		
    System.out.println(result);
		

	}


}