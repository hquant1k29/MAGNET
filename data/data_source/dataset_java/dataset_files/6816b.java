public class GPTCloneBench  {

public static void main (String [] args) throws Exception  {
	
    KeyPairGenerator keyPairGeneratorInstance = KeyPairGenerator.getInstance ("DH");
		
    BigInteger primeBigInt = new BigInteger (modp2048, 16);
		
    BigInteger baseBigInt = BigInteger.valueOf (2L);
		
    DHParameterSpec dhSpec = new DHParameterSpec (primeBigInt, primeBigInt);
		
    keyPairGeneratorInstance.initialize (dhSpec);
		
    KeyPair generatedKeyPair = keyPairGeneratorInstance.generateKeyPair ();
		
    KeyAgreement keyAgreementInstance = KeyAgreement.getInstance ("DH");
		
    keyAgreementInstance.init (generatedKeyPair.getPrivate ());
		

	}


}