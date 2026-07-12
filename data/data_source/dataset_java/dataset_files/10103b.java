public class GPTCloneBench  {

public static final String deriveCurveName(PublicKey publicKey) throws GeneralSecurityException  {
	
    if (publicKey instanceof org.bouncycastle.jce.interfaces.ECPublicKey)  {
		
    	org.bouncycastle.jce.interfaces.ECPublicKey pk = (org.bouncycastle.jce.interfaces.ECPublicKey) publicKey;
			
        return deriveCurveName(pk.getParameters());
			
    
		}
    if (publicKey instanceof ECPublicKey)  {
		
    	ECPublicKey pk = (ECPublicKey) publicKey;
			
        return deriveCurveName(EC5Util.convertSpec(pk.getParams(), false));
			
    
		}
    throw new IllegalArgumentException("Invalid instance type");
		

	}


}