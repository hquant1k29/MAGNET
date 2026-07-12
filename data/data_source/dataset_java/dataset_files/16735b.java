public class GPTCloneBench  {

public static boolean contains(String a, String b)  {
	
        Map<Character,Integer> letterCount = new HashMap<>();
		
        for(char c : a.toCharArray())
            letterCount.merge(c, 1, Integer::sum);
		
        for(char c : b.toCharArray()) {
		
            if (letterCount.get(c) == null || letterCount.get(c) == 0)
            return false;
			
            else
            letterCount.merge(c, -1, Integer::sum);
			
        
		}
        return true;
		

	}


}