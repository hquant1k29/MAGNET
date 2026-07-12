public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String str = "abcdabghplhhnfl".toLowerCase();
		
    char[] chars = str.toCharArray();
		
    Arrays.sort(chars);
		
    int count = 1;
		
    for (int i = 0;
		 i < chars.length - 1;
		 i++)  {
		
        if (chars[i] == chars[i + 1])  {
			
            count++;
				
        
			} else  {
			
            if (count > 1)  {
				
                System.out.println("'" + chars[i] + "' comes " + count + " times.");
					
            
				}
            count = 1;
				
        
			}
    
		}

	}


}