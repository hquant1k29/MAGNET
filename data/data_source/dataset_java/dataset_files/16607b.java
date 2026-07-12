public class GPTCloneBench  {

public static String compressBad (String str)  {
	
    StringBuilder builder = new StringBuilder();
		
    int [] count = new int[256];
		
    for(char c : str.toCharArray()) {
		
        count[c]++;
			
    
		}
    for(int i=0;
		 i<count.length;
		 i++) {
		
        if(count[i] != 0) {
			
            builder.append((char)i).append(count[i]);
				
        
			}
    
		}
    return builder.toString();
		

	}


}