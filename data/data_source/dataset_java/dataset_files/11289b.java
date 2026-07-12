public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String str = "AAABBBCC";
		
    char lastChar = str.charAt(0);
		
    int count = 1;
		
    String result = "";
		
    for (int i = 1;
		 i < str.length();
		 i++)  {
		
        if (str.charAt(i) == lastChar)  {
			
            count++;
				
        
			} else  {
			
            result += lastChar + Integer.toString(count);
				
            lastChar = str.charAt(i);
				
            count = 1;
				
        
			}
    
		}
    result += lastChar + Integer.toString(count);
		
    System.out.println(result);
		

	}


}