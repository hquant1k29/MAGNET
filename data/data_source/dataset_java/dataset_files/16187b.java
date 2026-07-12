public class GPTCloneBench  {

private static boolean isPermutation(String a, String b)  {
	
    Map<Character, Integer> occurrencesMap = new HashMap<>();
		    for (int i = 0;
		 i < a.length();
		 i++)  {
		
        char charA = a.charAt(i);
			
        int prevValue = occurrencesMap.getOrDefault(charA, 0);
			
        occurrencesMap.put(charA, prevValue + 1);
			
    
		}    for (int i = 0;
		 i < b.length();
		 i++)  {
		
        char charB = b.charAt(i);
			
        if (!occurrencesMap.containsKey(charB))  {
			
            return false;
				
        
			}
        int count = occurrencesMap.get(charB);
			
        if (count == 0) return false;
			
        else occurrencesMap.put(charB, count - 1);
			
     
		}     return true;
		

	}


}