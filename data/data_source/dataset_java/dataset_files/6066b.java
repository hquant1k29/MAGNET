public class GPTCloneBench  {

public static final String deriveCurveName (PrivateKey data) throws GeneralSecurityException  {
	
    if (data instanceof java.security.interfaces.ECPrivateKey)  {
		
        final java.security.interfaces.ECPrivateKey pk = (java.security.interfaces.ECPrivateKey) data;
			
        final ECParameterSpec params = pk.getParams ();
			
        
        return EC5Util.convertSpec (params, false);
			
    
		} else if (data instanceof org.bouncycastle.jce.interfaces.ECPrivateKey)  {
		
        final org.bouncycastle.jce.interfaces.ECPrivateKey pk = (org.bouncycastle.jce.interfaces.ECPrivateKey) data;
			
        return pk.getParameters ();
			
    
		} else  {
		
        throw new IllegalArgumentException ("Can only be used with instances of ECPrivateKey (either jce or bc implementation)");
			
    
		}

	}


}