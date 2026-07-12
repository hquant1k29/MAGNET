public class GPTCloneBench  {

public static void main (String [] args) throws Exception  {
	
    KeyPairGenerator keyGenPair = KeyPairGenerator.getInstance ("DH");
		
    BigInteger biP = new BigInteger (modp2048, 16);
		
    BigInteger biG = BigInteger.valueOf (2L);
		
    DHParameterSpec paramSpec = new DHParameterSpec (biP, biP);
		
    keyGenPair.initialize (paramSpec);
		
    KeyPair genKeyPair = keyGenPair.generateKeyPair ();
		
    KeyAgreement agreementInstance = KeyAgreement.getInstance ("DH");
		
    agreementInstance.init (genKeyPair.getPrivate ());
		

	}


}