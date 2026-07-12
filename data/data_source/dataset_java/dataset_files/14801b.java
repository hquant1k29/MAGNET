public class GPTCloneBench  {

private static void decimalToHex(int dec) {
	
    if (dec / 16 > 0) decimalToHex(dec / 16);
		
    System.out.print((char) ("0123456789ABCDEF".charAt(dec%16)));
		

	}


}