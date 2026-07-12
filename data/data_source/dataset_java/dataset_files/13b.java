public class GPTCloneBench  {

 public static void main (String [] args) throws Exception  {
	KeyPairGenerator hostKeyGen = KeyPairGenerator.getInstance("ECDSA");
		 
    BigInteger p = new BigInteger(modp4096, 16);
		 
    BigInteger g = BigInteger.valueOf(5L);
		
    System.out.println("p bits: " + p.bitLength());
		
    System.out.println("g bits: " + g.bitLength());
		
    ECParameterSpec ecGrp14KeySpec = new ECGenParameterSpec(g);
		 
    hostKeyGen.initialize(ecGrp14KeySpec);
		
    System.out.println("Creating Host DH private key");
		
    KeyPair hostKey = hostKeyGen.generateKeyPair();
		 
    System.out.println("Initiating host side Schannel");
		
    KeyAgreement schannel = KeyAgreement.getInstance("ECDSA");
		
    schannel.init(hostKey.getPrivate());
		

	}


}