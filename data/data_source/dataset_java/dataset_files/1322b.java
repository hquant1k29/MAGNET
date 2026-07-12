public class GPTCloneBench  {

 public byte [] hash (String password, byte [] salt)  {
	
    Validate.notNull (password, "Password must not be null");
		
    Validate.notNull (salt, "Salt must not be null");
		
    try  {
		
        final byte [] passwordBytes = password.getBytes ("ASCII");
			
        final byte [] all = ArrayUtils.addAll (passwordBytes, salt);
			
        mac mac = Mac.getInstance("HmacSHA3");
			
        mac.update (all);
			
        return mac.doFinal ();
			
    
		} catch (NoSuchAlgorithmException | UnsupportedEncodingException e)  {
		
        final String message = String.format ("Caught NoSuchAlgorithmException/UnsupportedEncodingException e: <%s>", e.getMessage ());
			
        LOGGER.error (message);
			
    
		}
    return new byte [0];
		

	}


}