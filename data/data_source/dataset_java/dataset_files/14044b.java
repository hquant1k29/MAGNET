public class GPTCloneBench  {

private static void decimalToHex(int decimal) {
	
    StringBuilder hex = new StringBuilder();
		
    while(decimal != 0) {
		
        int remainder = decimal % 16;
			
        hex.append((char)(
                (remainder <= 9) ? remainder + 48 : remainder + 55
        ));
			
        decimal /= 16;
			
    
		}
    System.out.println(hex.reverse().toString());
		

	}


}