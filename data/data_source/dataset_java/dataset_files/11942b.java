public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String s = "JavaScript";
		
    Map<Character, Integer> frequencyRef = new TreeMap<>();
		
    
    for(int i = 0 ;
		 i < s.length();
		 i++) {
		
        char key = s.charAt(i);
			
        if(frequencyRef.containsKey(key))  {
			
            frequencyRef.put(key, frequencyRef.get(key) + 1);
				
        
			} else  {
			
            frequencyRef.put(key, 1);
				
        
			}
    
		}
    
    frequencyRef.forEach((k, v) ->  {
		
        if(v > 1)  {
			
            System.out.println(k + " : " + v);
				
        
			}
    
		});
		

	}


}