public class GPTCloneBench  {

 public static void main (String args[]) {
	
	  Scanner scanner = new Scanner(System.in);
		
	  String inputString = scanner.next();
		
	  char[] character = inputString.toCharArray();
		
	  Map<Character, Integer> charCountMap = new HashMap<>();
		
	  for(char c : character) {
		
	    if(charCountMap.containsKey(c)) {
			
		charCountMap.put(c, charCountMap.get(c)+1);
				
	    
			} else  {
			
		charCountMap.put(c, 1);
				
	    
			}
	  
		}
	  //Getting the Character and its count frequency
	  for (Map.Entry entry : charCountMap.entrySet()) {
		
	      System.out.println("Character = "+ entry.getKey() + 
		      "    Frequency =" + entry.getValue());
			
	  
		}

	}


}