public class GPTCloneBench  {

public static int singleNumber (int [] nums)  {
	
    int answer = 0;
		
    Map<Integer, Integer> map = new HashMap<>();
		
    for (int num : nums)  {
		
        if (!map.containsKey(num))  {
			
            map.put(num, 1);
				
        
			} else  {
			
            map.put(num, map.get(num) + 1);
				
        
			}
    
		}
    for (Map.Entry<Integer, Integer> entry : map.entrySet())  {
		
        if (entry.getValue() == 1)  {
			
            answer = entry.getKey();
				
            break;
				
        
			}
    
		}
    return answer;
		

	}


}