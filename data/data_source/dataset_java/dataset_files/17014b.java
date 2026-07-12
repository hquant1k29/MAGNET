public class GPTCloneBench  {

 public static final String deriveCurveName (PrivateKey privateKey) throws GeneralSecurityException  {
	 try {
		
        if (privateKey instanceof java.security.interfaces.ECPrivateKey ||
            privateKey instanceof org.bouncycastle.jce.interfaces.ECPrivateKey) {
			
            String result = null;
				
            if(privateKey instanceof java.security.interfaces.ECPrivateKey)  {
				
                final java.security.interfaces.ECPrivateKey pk = (java.security.interfaces.ECPrivateKey) privateKey;
					
                final ECParameterSpec params = pk.getParams();
					
                result = deriveCurveName(EC5Util.convertSpec(params, false));
					
            
				}
            else  {
				
                final org.bouncycastle.jce.interfaces.ECPrivateKey pk = (org.bouncycastle.jce.interfaces.ECPrivateKey) privateKey;
					
                result = deriveCurveName(pk.getParameters());
					
            
				}
            return result;
				
        
			}
        else
            throw new IllegalArgumentException("Can only be used with instances of ECPrivateKey (either jce or bc implementation)");
			
    
		}
    catch (GeneralSecurityException e)  {
		
        //Handle exception
    
		}

	}


}