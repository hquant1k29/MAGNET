public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String num1 = "108";
		
    String num2 = "84";
		
    int output = 0;
		
    for (int i = 0;
		
    i < num1.length();
		 i++)  {
		
        for (int j = 0;
			
        j < num2.length();
			 j++)  {
			
            output += (num1.charAt(i) - '0') * (num2.charAt(j) - '0') * (int) Math.pow(10, num1.length()+num2.length()-i-j-2);
				
        
			}
    
		}
    System.out.println (output);
		

	}


}