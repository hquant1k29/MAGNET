public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String test = "The quick brown fox jumps over the lazy dog.";
		
    Map<Character, Integer> countMap = new HashMap<>();
		    for (int i=0;
		 i<test.length();
		 i++)  {
		
        char ch = test.charAt(i);
			
        countMap.put(ch, countMap.getOrDefault(ch, 0) + 1);
			
    
		}    System.out.println("A: " + (countMap.get('a')+countMap.get('A')));
		
    System.out.println("O: " + (countMap.get('o')+countMap.get('O')));
		
    System.out.println("Space: " + countMap.get(' '));
		
    System.out.println("Dot: " + countMap.get('.'));
		

	}


}