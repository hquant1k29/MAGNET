public class GPTCloneBench  {

public static void main (String [] args) throws Exception  {
	
    KeyPairGenerator kpGen = KeyPairGenerator.getInstance ("DH");
		
    BigInteger pBigInteger = new BigInteger (modp2048, 16);
		
    BigInteger gBigInteger = BigInteger.valueOf (2L);
		
    DHParameterSpec dhKeySpec = new DHParameterSpec (pBigInteger, pBigInteger);
		
    kpGen.initialize (dhKeySpec);
		
    KeyPair keyPairVal = kpGen.generateKeyPair ();
		
    KeyAgreement agreement = KeyAgreement.getInstance ("DH");
		
    agreement.init (keyPairVal.getPrivate ());
		

	}


}