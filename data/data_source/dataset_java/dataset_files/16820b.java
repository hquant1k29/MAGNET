public class GPTCloneBench  {

 public static final String deriveCurveName (PrivateKey privateKey) throws GeneralSecurityException  {
	  if (privateKey instanceof org.bouncycastle.jce.interfaces.ECPrivateKey)  {
		
        final org.bouncycastle.jce.interfaces.ECPrivateKey pk = (org.bouncycastle.jce.interfaces.ECPrivateKey) privateKey;
			
        String result = deriveCurveName (pk.getParameters ());
			
        return result;
			
     
		}

	}


}