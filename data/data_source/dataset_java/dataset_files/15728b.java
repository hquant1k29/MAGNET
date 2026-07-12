public class GPTCloneBench  {

public static final String deriveCurveName (PublicKey publicKey) throws GeneralSecurityException  {
	
    ECParameterSpec params;
		
    if (publicKey instanceof ECPublicKey)  {
		
        final ECPublicKey pk = (ECPublicKey) publicKey;
			
        params = pk.getParams ();
			
    
		} else if (publicKey instanceof org.bouncycastle.jce.interfaces.ECPublicKey)  {
		
        final org.bouncycastle.jce.interfaces.ECPublicKey pk = (org.bouncycastle.jce.interfaces.ECPublicKey) publicKey;
			
        params = pk.getParameters();
			
    
		} else  {
		
        throw new IllegalArgumentException("Unsupported key type.");
			
    
		}
    return deriveCurveName(params);
		

	}


}