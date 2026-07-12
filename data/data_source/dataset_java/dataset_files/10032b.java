public class GPTCloneBench  {

 public static final String deriveCurveName (PrivateKey privateKey) throws GeneralSecurityException  {
	 if (privateKey instanceof java.security.interfaces.ECPrivateKey)  {
		
        final java.security.interfaces.ECPrivateKey pk = (java.security.interfaces.ECPrivateKey) privateKey;
			
        final ECParameterSpec params = pk.getParams ();
			
        String result = deriveCurveName (EC5Util.convertSpec (params, false));
			
        return result;
			
     
		}

	}


}