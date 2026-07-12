public class GPTCloneBench  {

public static String toHexString(byte[] bytes)  {
	
    return new BigInteger(1, bytes).toString(16);
		

	}


}