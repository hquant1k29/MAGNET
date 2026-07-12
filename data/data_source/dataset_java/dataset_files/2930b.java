public class GPTCloneBench  {

 public static final String deriveCurveName (PublicKey publicKey) throws GeneralSecurityException  {
		if (publicKey instanceof java.security.interfaces.ECPublicKey)  {
		 
        final java.security.interfaces.ECPublicKey pk = (java.security.interfaces.ECPublicKey) publickey;
			 
        final ECParameterSpec params = pk.getParams();
			 
        return produceCurveName(EC5Util.convertSpec(params, false));
			 
    
		} 
    else if (publicKey instanceof org.bouncycastle.jce.interfaces.ECPublicKey)  {
		 
        final org.bouncycastle.jce.interfaces.ECPublicKey pk = (org.bouncycastle.jce.interfaces.ECPublicKey) publickey;
			 
        return calculateCurveName(pk.getParameters());
			 
    
		} 

	}


}