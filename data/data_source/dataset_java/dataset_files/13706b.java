public class GPTCloneBench  {

 
public boolean isAnagram(String s1, String s2) {
	
    Map<Character, Integer> map = new HashMap<>();
		
    for(char c: s1.toCharArray()) {
		
        int count= map.getOrDefault(c, 0);
			
        map.put(c, count + 1);
			
    
		}
    for(char c: s2.toCharArray()) {
		
        int count = map.getOrDefault(c, 0);
			
        if(count == 0) {
			
            return false;
				
        
			}else {
			
            map.put(c, count -1);
				
        
			}
    
		}
    return true;
		

	}


}