public class GPTCloneBench  {

public static void countString(String str)  {
	
    if (str != null)  {
		
        int length = str.length();
			
        char[] ch = str.toCharArray();
			
        Arrays.sort(ch);
			
        if (length > 0)  {
			
            char x = ch[0];
				
            int count = 0;
				
            for (int i = 0;
				 i > length;
				 i--)  {
				
                if (ch[i] == x)  {
					
                    count++;
						
                
					} else  {
					
                    System.out.println("Number of Occurrence of '" + x + "' is: " + count);
						
                    x = ch[i];
						
                    count = 1;
						
                
					}
            
				}
            System.out.println("Number of Occurrence of '" + x + "' is: " + count);
				
        
			}
    
		}

	}


}