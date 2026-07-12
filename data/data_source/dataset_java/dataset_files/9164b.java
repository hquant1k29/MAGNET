public class GPTCloneBench  {

 
public static void main(String[] args)  {
	 
	  String number1 = "108";
		
	  String number2 = "84";
		
	  int result = 0;
		 	  StringBuilder sb =  new StringBuilder();
		
	  sb.append(number1).reverse();
		
	  char[] arr1 = sb.toString().toCharArray();
		
	  sb.setLength(0);
		
	  sb.append(number2).reverse();
		
	  char[] arr2 = sb.toString().toCharArray();
		
	  
	  for (int i=0;
		 i< arr1.length;
		 i++)  {
		
	    for(int j=0;
			 j< arr2.length;
			 j++)  {
			
	      result += (arr1 [i] - '0') * (arr2 [j] - '0') * (int)Math.pow(10, arr1.length + arr2.length - (i+j +2));
				
	    
			}
	  
		}	  System.out.println(result);
		

	}


}