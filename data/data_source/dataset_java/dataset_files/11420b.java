public class GPTCloneBench  {

private static void decimalToHex(int decimal)  {
	
    StringBuffer hex = new StringBuffer();
		
    char[] hexDigits =  {
		'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'
		};
    while(decimal != 0) {
		
        int currentDigit = decimal % 16;
			
        hex.append(hexDigits[currentDigit]);
			
        decimal /= 16;
			
    
		}
    System.out.println(hex.reverse().toString());
		

	}


}