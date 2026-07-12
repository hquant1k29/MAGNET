public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    List<String> keywords = Arrays.asList("Apple", "Ananas", "Mango", "Banana", "Beer");
		
    TreeMap<Character, List<String>> result = new TreeMap<>();
		
    for(String k : keywords)  {
		
        char firstChar = k.charAt(0);
			
        result.computeIfAbsent(firstChar, list -> new ArrayList<>()).add(k);
			
    
		}
    result.values().forEach(list -> list.sort(Comparator.naturalOrder()));
		
    System.out.println(result);
		

	}


}