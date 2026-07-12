public class GPTCloneBench  {

private static void decimalToHex (int decimal)  {
	
    if (decimal >= 256)  {
		
        returnHex (decimal / 256);
			
    
		} else  {
		
        System.out.print ("0");
			
    
		}
    decimal %= 256;
		
    if (decimal >= 16)  {
		
        returnHex (decimal / 16);
			
    
		} else  {
		
        System.out.print ("0");
			
    
		}
    decimal %= 16;
		
    returnHex (decimal);
		

	}


}