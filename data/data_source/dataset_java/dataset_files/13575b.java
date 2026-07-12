public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String test = "The quick brown fox jumped over the lazy dog.";
		
    test.toLowerCase().chars().mapToObj(i -> (char) i).forEach(c ->
     {
		
        var map = new HashMap<Character, Integer>();
			
        map.put(c, map.getOrDefault(c, 0) + 1);
			
        System.out.println("A: " + map.get('a') + ", O: " + map.get('o') + ", Space: " + map.get(' ') + ", Dot: " + map.get('.'));
			
    
		});
		

	}


}