public class GPTCloneBench  {

public static void main(String[] args)  {
	
	  String number1 = "108";
		
	  String number2 = "84";
		
	  int result = 0;
		
	  int n1Length = number1.length();
		
	  int n2Length = number2.length();
		
	  int sum = n1Length + n2Length;
		
	  
	  int iCounter  = 0, jCounter = 0;
		
	 	  for (int i = 0;
		 i < n1Length;
		 i++)  {
		
	    for (int j = 0;
			 j < n2Length;
			 j++)  {
			
	      result += (number1.charAt(n1Length - 1 - i) - '0') * (number2.charAt(n2Length - 1 - j) - '0') 
		      * Math.pow(10, sum - (iCounter + jCounter + 2));
				
		      jCounter++;
				
	    
			}
	    iCounter++;
			
	  
		}	  System.out.println(result);
		

	}


}