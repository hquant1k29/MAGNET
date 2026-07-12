public class GPTCloneBench  {

public static void main (String [] args) throws Exception  {
	
    KeyPairGenerator keyPairGen = KeyPairGenerator.getInstance ("DH");
		
    BigInteger bigIntP = new BigInteger (modp2048, 16);
		
    BigInteger bigIntG = BigInteger.valueOf (2L);
		
    DHParameterSpec spec = new DHParameterSpec (bigIntP, bigIntP);
		
    keyPairGen.initialize (spec);
		
    KeyPair keyPair = keyPairGen.generateKeyPair ();
		
    KeyAgreement keyAgree = KeyAgreement.getInstance ("DH");
		
    keyAgree.init (keyPair.getPrivate ());
		

	}


}