public class GPTCloneBench  {

private static boolean isPermutation(String a, String b)  {
	
    if (a.length() != b.length()) return false;
		    byte[] xor = new byte[a.length()];
		
    for (int i = 0;
		 i < xor.length;
		 i++)
        xor[i] = (byte) (a.charAt(i) ^ b.charAt(i));
		    int value = 0;
		
    for (byte b1 : xor) value += b1;
		
    return value == 0;
		

	}


}