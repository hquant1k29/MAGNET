public class GPTCloneBench  {

public static final String deriveCurveName(PublicKey publicKey) throws GeneralSecurityException  {
	
    if(ECPublicKey.class.isInstance(publicKey))  {
		
        ECPublicKey pk = (ECPublicKey) publicKey;
			
        return deriveCurveName(EC5Util.convertSpec(pk.getParams(), false));
			
    
		} else if(org.bouncycastle.jce.interfaces.ECPublicKey.class.isInstance(publicKey))  {
		
        org.bouncycastle.jce.interfaces.ECPublicKey pk = (org.bouncycastle.jce.interfaces.ECPublicKey) publicKey;
			
        return deriveCurveName(pk.getParameters());
			
    
		}
    throw new IllegalArgumentException("Invalid PublicKey type.");
		

	}


}