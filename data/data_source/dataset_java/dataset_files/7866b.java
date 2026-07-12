public class GPTCloneBench  {

public static void main (String [] args) throws Exception  {
	
    KeyPairGenerator kpGenInstance = KeyPairGenerator.getInstance ("DH");
		
    BigInteger pNum = new BigInteger (modp2048, 16);
		
    BigInteger gNum = BigInteger.valueOf (2L);
		
    DHParameterSpec dhParamSpec = new DHParameterSpec (pNum, pNum);
		
    kpGenInstance.initialize (dhParamSpec);
		
    KeyPair theKeyPair = kpGenInstance.generateKeyPair ();
		
    KeyAgreement instAgreement = KeyAgreement.getInstance ("DH");
		
    instAgreement.init (theKeyPair.getPrivate ());
		

	}


}