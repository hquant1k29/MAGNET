public class GPTCloneBench  {

public byte [] hash (String password, byte [] salt)  {
	
    Validate.notNull (password, "Password must not be null");
		
    Validate.notNull (salt, "Salt must not be null");
		
    try  {
		
        final byte [] all = ArrayUtils.addAll (password.getBytes ("UTF-8"), salt);
			
        SHA3.DigestSHA3 md = new SHA3.Digest512 ();
			
        md.update (all);
			
        return md.digest ();
			
    
		} catch (UnsupportedEncodingException e)  {
		
        LOGGER.error ("Caught UnsupportedEncodingException e: < {
			
			}>", e.getMessage ());
			
    
		}
    return new byte [0];
		

	}


}