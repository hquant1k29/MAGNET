public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    List<String> keywords = Arrays.asList("Apple", "Ananas", "Mango", "Banana", "Beer");
		
    TreeMap<Character, List<String>> result = new TreeMap<>();
		
    for (String k : keywords)  {
		
        char firstChar = k.charAt(0);
			
        if (result.get(firstChar) == null)
            result.put(firstChar, new ArrayList<>());
			
        result.get(firstChar).add(k);
			
    
		}
    result.values().forEach(list -> list.sort(String::compareTo));
		
    System.out.println(result);
		

	}


}