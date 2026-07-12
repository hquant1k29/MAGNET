public class GPTCloneBench  {

public static final String deriveCurveName(PublicKey publicKey) throws IllegalArgumentException  {
	
    if (ECPublicKey.class.isAssignableFrom(publicKey.getClass()))  {
		
        return deriveCurveName(EC5Util.convertSpec(((ECPublicKey) publicKey).getParams(), false));
			
    
		}    if (org.bouncycastle.jce.interfaces.ECPublicKey.class.isAssignableFrom(publicKey.getClass()))  {
		
        return deriveCurveName(((org.bouncycastle.jce.interfaces.ECPublicKey) publicKey).getParameters());
			
    
		}    throw new IllegalArgumentException("Unsupported key type.");
		

	}


}