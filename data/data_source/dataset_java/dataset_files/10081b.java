public class GPTCloneBench  {

public static final String deriveCurveName(PublicKey publicKey) throws GeneralSecurityException  {
	
    if (publicKey instanceof java.security.interfaces.ECPublicKey)  {
		
        return deriveCurveName(EC5Util.convertSpec(((ECPublicKey) publicKey).getParams(), false));
			
    
		} else if (publicKey instanceof org.bouncycastle.jce.interfaces.ECPublicKey)  {
		
        return deriveCurveName(((org.bouncycastle.jce.interfaces.ECPublicKey) publicKey).getParameters());
			
    
		} 
    return null;
		

	}


}