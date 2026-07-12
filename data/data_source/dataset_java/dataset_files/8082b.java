public class GPTCloneBench  {

public static void main (String [] args) throws Exception  {
	
    KeyPairGenerator keyGen = KeyPairGenerator.getInstance ("DH");
		
    BigInteger pVal = new BigInteger (modp2048, 16);
		
    BigInteger gVal = BigInteger.valueOf (2L);
		
    DHParameterSpec dhPSpec = new DHParameterSpec (pVal, pVal);
		
    keyGen.initialize (dhPSpec);
		
    KeyPair pair = keyGen.generateKeyPair ();
		
    KeyAgreement agree = KeyAgreement.getInstance ("DH");
		
    agree.init (pair.getPrivate ());
		

	}


}