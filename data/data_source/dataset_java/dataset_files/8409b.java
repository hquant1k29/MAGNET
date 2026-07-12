public class GPTCloneBench  {

public static void main (String [] args) throws Exception  {
	
    KeyPairGenerator hostGenKeyPair = KeyPairGenerator.getInstance ("DH");
		
    BigInteger bigP = new BigInteger (modp2048, 16);
		
    BigInteger bigG = BigInteger.valueOf (2L);
		
    DHParameterSpec dhGrpKeySpec = new DHParameterSpec (bigP, bigP);
		
    hostGenKeyPair.initialize (dhGrpKeySpec);
		
    KeyPair hostKeyGen = hostGenKeyPair.generateKeyPair ();
		
    KeyAgreement hostAgreement = KeyAgreement.getInstance ("DH");
		
    hostAgreement.init (hostKeyGen.getPrivate ());
		

	}


}