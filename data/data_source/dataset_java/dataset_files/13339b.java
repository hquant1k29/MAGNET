public class GPTCloneBench  {

 public static void main(String args[])  {
	
      Scanner inp = new Scanner(System.in);
		
      String str = inp.nextLine();
		
      Map<Character, Integer> characterCount = new LinkedHashMap<>();
		 
      for(char c: str.toCharArray()) {
		
        characterCount.put(c, characterCount.containsKey(c)? characterCount.get(c) + 1: 1);
			
      
		}
      characterCount.forEach((k,v) -> System.out.println("Frequency of " + k + " is: " + v));
		

	}


}