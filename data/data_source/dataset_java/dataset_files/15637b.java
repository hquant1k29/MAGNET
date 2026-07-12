public class GPTCloneBench  {

  private static void decimalToHex(int decimal)  {
	
	String hexString = Integer.toHexString(decimal);
		
	
	if (hexString.length() < 8)  {
		
		int lenDiff = 8 - hexString.length();
			
		for (int i = 0;
			 i < lenDiff;
			 i++)  {
			
			System.out.print("0");
				
		
			}
	
		} 
  
	System.out.print(hexString.toUpperCase());
		
	decimal /= 16;
		

	}


}