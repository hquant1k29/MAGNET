public class GPTCloneBench  {

 
public static void main(String[] args)  {
	 
	  String number1 = "108";
		
	  String number2 = "84";
		
	  int result = 0;
		 	  for (int i=0;
		 i< number1.length();
		 i++)  {
		
	    for(int j=0;
			 j< number2.length();
			 j++)  {
			
	      result += (number1.charAt(i) - '0') * (number2.charAt(j) - '0') * (int)Math.pow(10, number1.length() + number2.length() - (i+j +2));
				
	    
			}
	  
		}	  System.out.println(result);
		

	}


}