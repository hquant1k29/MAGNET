public class GPTCloneBench  {

 public static int solution (Integer number)  {
	
    String binary = Integer.toBinaryString (number);
		
    Queue<Character> queue = new LinkedList<>();
		
    int maxLength = 0;
		
    for (int i = 0;
		 i < binary.length();
		 i++)  {
		
        char ch = binary.charAt(i);
			
        if (ch == '1')  {
			
            int length = queue.size();
				
            if (length > maxLength)  {
				
                maxLength = length;
					
            
				}
            queue.clear();
				
        
			} else  {
			
            queue.add('0');
				
        
			}
    
		}
    
    return maxLength;
		

	}


}