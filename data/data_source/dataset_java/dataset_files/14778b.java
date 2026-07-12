public class GPTCloneBench  {

 public static final String deriveCurveName (PrivateKey privateKey) throws GeneralSecurityException  {
	 if(privateKey instanceof java.security.interfaces.ECPrivateKey || privateKey instanceof org.bouncycastle.jce.interfaces.ECPrivateKey) {
		
        try {
			
           String curveName="";
				
            if(privateKey instanceof java.security.interfaces.ECPrivateKey) {
				
                final java.security.interfaces.ECPrivateKey key = (java.security.interfaces.ECPrivateKey) privateKey;
					
                final ECParameterSpec spec = key.getParams ();
					
                curveName = deriveCurveName (EC5Util.convertSpec (spec, false));
					
            
				}
            else {
				
                 final org.bouncycastle.jce.interfaces.ECPrivateKey key = (org.bouncycastle.jce.interfaces.ECPrivateKey) privateKey;
					
                 curveName = deriveCurveName (key.getParameters ());
					
            
				}
            return curveName;
				
        
			} catch (GeneralSecurityException e)  {
			
           //Handle exception
        
			}   
    
		} else 
        throw new IllegalArgumentException("Can only be used with instances of ECPrivateKey (either jce or bc implementation)");
		

	}


}