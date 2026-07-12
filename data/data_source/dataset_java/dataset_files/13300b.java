public class GPTCloneBench  {

public static final String deriveCurveName(PublicKey publicKey) throws GeneralSecurityException  {
	
    try  {
		
        if (publicKey instanceof java.security.interfaces.ECPublicKey)  {
			
            return deriveCurveName(EC5Util.convertSpec(((ECPublicKey) publicKey).getParams(), false));
				
        
			} else if (publicKey.getClass().isAssignableFrom(org.bouncycastle.jce.interfaces.ECPublicKey.class))  {
			
            return deriveCurveName(((org.bouncycastle.jce.interfaces.ECPublicKey) publicKey).getParameters());
				
        
			}
    
		} catch (Exception e)  {
		
        throw new IllegalArgumentException("Unsupported key type.");
			
    
		}
    return null;
		

	}


}