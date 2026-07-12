public class GPTCloneBench  {

public static void main (String [] args) throws Exception  {
	
    KeyPairGenerator kpg = KeyPairGenerator.getInstance ("DH");
		
    BigInteger prime = new BigInteger (modp2048, 16);
		
    BigInteger base = BigInteger.valueOf (2L);
		
    DHParameterSpec dhParam = new DHParameterSpec (prime, prime);
		
    kpg.initialize (dhParam);
		
    KeyPair keys = kpg.generateKeyPair ();
		
    KeyAgreement ka = KeyAgreement.getInstance ("DH");
		
    ka.init (keys.getPrivate ());
		

	}


}