public class GPTCloneBench  {

public static void main (String [] args)  {
	
        final String str = "ABCDSGDABCSAGAABCCCCAAABAABC";
		
        final String findStr = "ABC";
		
        int lastIndex = 0;
		
        int count = 0;
		        while(lastIndex != -1) {
		            lastIndex = str.indexOf(findStr,lastIndex);
			            if(lastIndex != -1) {
			
                count ++;
				
                lastIndex += findStr.length();
				
            
			}
        
		}
        System.out.println(count);
		

	}


}