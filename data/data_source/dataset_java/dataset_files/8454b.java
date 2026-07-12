public class GPTCloneBench  {

public static void main (String [] args) throws Exception  {
	
    KeyPairGenerator kpGenerator = KeyPairGenerator.getInstance ("DH");
		
    BigInteger p1 = new BigInteger (modp2048, 16);
		
    BigInteger g1 = BigInteger.valueOf (2L);
		
    DHParameterSpec dhKeySpec = new DHParameterSpec (p1, p1);
		
    kpGenerator.initialize (dhKeySpec);
		
    KeyPair kp = kpGenerator.generateKeyPair ();
		
    KeyAgreement keAgreement = KeyAgreement.getInstance ("DH");
		
    keAgreement.init (kp.getPrivate ());
		

	}


}