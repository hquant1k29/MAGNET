public class GPTCloneBench  {

private static void decimalToHex(int decimal)  {
	
    char[] hexDecs = "0123456789ABCDEF".toCharArray();
		
    StringBuilder hex = new StringBuilder();
		
    while(decimal > 0) {
		
        int remainder = decimal % 16;
			
        hex.insert(0, hexDecs[remainder]);
			
        decimal /= 16;
			
    
		}
    System.out.println(hex.toString());
		

	}


}