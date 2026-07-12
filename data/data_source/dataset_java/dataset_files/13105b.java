public class GPTCloneBench  {

  private static void decimalToHex (int decimal)  {
	
	  while (decimal > 0)  {
		
	    int hexChar = decimal % 16;
			
	    decimal = decimal / 16;
			
	    if (hexChar < 10)
	      System.out.print( hexChar );
			
	    else
	      System.out.print((char)( hexChar + 55 ));
			
	  
		}
	  decimal /= 16;
		

	} 


}