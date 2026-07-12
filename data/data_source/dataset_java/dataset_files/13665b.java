public class GPTCloneBench  {

private static void decimalToHex(int decimal) {
	
    String HEXNUMS = "0123456789ABCDEF";
		
    if(decimal == 0) {
		
        System.out.println("0");
			
        return;
			
    
		}
    String hexValue = "";
		
    while(decimal > 0) {
		
        hexValue = HEXNUMS.charAt(decimal % 16) + hexValue;
			
        decimal /= 16;
			
    
		}
    System.out.println(hexValue);
		

	}


}