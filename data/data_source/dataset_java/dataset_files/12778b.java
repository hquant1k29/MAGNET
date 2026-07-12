public class GPTCloneBench  {

 private static void decimalToHex (int decimal)  {
	
	    while (decimal >= 256)  {
		
	      int remainder = decimal % 256;
			
	      returnHex (remainder);
			
	      decimal /= 256;
			
	    
		}
	    returnHex (decimal);
		
	    decimal /= 16;
		

	}


}