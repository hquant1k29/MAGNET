public class GPTCloneBench  {

public static boolean isPermutation (String str1, String str2)  {
	
    return new BigInteger(str1.getBytes()).equals(new BigInteger(str2.getBytes()));
		

	}


}