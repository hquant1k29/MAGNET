public class GPTCloneBench  {

public static void main(String[] args)  {
	
	  String number1 = "108";
		
	  String number2 = "84";
		
	  int result = 0;
		
	  int n1Length = number1.length();
		
	  int n2Length = number2.length();
		
	  int sum = n1Length + n2Length;
			  for(int i = n1Length - 1;
		 i >= 0;
		 i--)  {
		
	    for(int j = n2Length - 1;
			 j >= 0;
			 j--)  {
			
	      result += (number1.charAt(i) - '0') * (number2.charAt(j) - '0') 
		      * Math.pow(10, sum - (n1Length - i + n2Length - j - 2));
				
		      
	    
			}
	  
		}	  System.out.println(result);
		

	}


}