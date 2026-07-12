public class GPTCloneBench  {

public static final String deriveCurveName(PublicKey publicKey) throws IllegalArgumentException  {
	
    try  {
		
        if (ECPublicKey.class.isInstance(publicKey))  {
			
            return deriveCurveName(EC5Util.convertSpec(((ECPublicKey) publicKey).getParams(), false));
				
        
			} else if (org.bouncycastle.jce.interfaces.ECPublicKey.class.isInstance(publicKey))  {
			
            return deriveCurveName(((org.bouncycastle.jce.interfaces.ECPublicKey) publicKey).getParameters());
				
        
			} else throw new IllegalArgumentException("Invalid PublicKey instance.");
			
    
		} catch (GeneralSecurityException e)  {
		
        throw new IllegalArgumentException("Security exception occurred.", e);
			
    
		}

	}


}