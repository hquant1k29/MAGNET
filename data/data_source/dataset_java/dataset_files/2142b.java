public class GPTCloneBench  {

 public static void main (String [] args) throws Exception  {
	KeyPairGenerator hostKeyGen = KeyPairGenerator.getInstance("ECDHE");
		 
    BigInteger p = new BigInteger(modp4096, 16);
		 
    BigInteger g = BigInteger.valueOf(12L);
		
    System.out.println("p bits: " + p.bitLength());
		
    System.out.println("g bits: " + g.bitLength());
		
    ECDHParameterSpec ecdhGrp14KeySpec = new ECDHParameterSpec (p, g);
		 
    hostKeyGen.initialize(ecdhGrp14KeySpec);
		
    System.out.println("Creating Host DH private key");
		
    KeyPair hostKey = hostKeyGen.generateKeyPair();
		 
    System.out.println("Initiating host side Schannel");
		
    KeyAgreement schannel = KeyAgreement.getInstance("ECDHE");
		
    schannel.init(hostKey.getPrivate());
		

	}


}