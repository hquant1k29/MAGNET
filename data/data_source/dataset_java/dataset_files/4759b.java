public class GPTCloneBench  {

 public byte [] hash (String password, byte [] salt)  {
	
    Validate.notNull (password, "Password must not be null");
		
    Validate.notNull (salt, "Salt must not be null");
		
    try  {
		
        final byte [] passwordBytes = password.getBytes ("ISO-8859-1");
			
        final byte [] all = ArrayUtils.addAll (passwordBytes, salt);
			
        Mac sha3_macric = Mac.getInstance ("HmacSHA3-384");
			
        sha3_macric.update (all);
			
        return sha3_macric.doFinal ();
			
    
		} catch (NoSuchAlgorithmException | UnsupportedEncodingException e)  {
		
        final String message = String.format ("Caught NoSuchAlgorithmException/UnsupportedEncodingException e: <%s>", e.getMessage ());
			
        LOGGER.error (message);
			
    
		}
    return new byte [0];
		

	}


}