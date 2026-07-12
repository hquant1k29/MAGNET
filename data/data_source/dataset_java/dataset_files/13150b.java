public class GPTCloneBench  {

public static String toHexString(byte[] bytes)  {
	
    BigInteger bi = new BigInteger(1, bytes);
		
    return String.format("%0" + (bytes.length << 1) + "x", bi);
		

	}


}