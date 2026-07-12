public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String str1 = "108";
		
    String str2 = "84";
		
    int solution = 0;
		
    for (int i = 0;
		
    i < str1.length();
		 i++)  {
		
        for (int j = 0;
			
        j < str2.length();
			 j++)  {
			
            solution += (str1.charAt(i) - '0') * (str2.charAt(j) - '0') * (int) Math.pow(10, str1.length()+str2.length()-i-j-2);
				
        
			}
    
		}
    System.out.println (solution);
		

	}


}