public class GPTCloneBench  {

private static void decimalToHex(int decimal)  {
	
    if(decimal > 15)  {
		
        decimalToHex(decimal / 16);
			
    
		}
    System.out.print("0123456789ABCDEF".charAt(decimal % 16));
		

	}


}