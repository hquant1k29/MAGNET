public class GPTCloneBench  {

 public boolean isExpectedPassword (final String password, final byte [] salt, final byte [] hash)  {
	
    Assert.notNull(password, "Password should not be null");
		
    Assert.notNull(salt, "Salt should not be null");
		
    Assert.notNull(hash, "Hash should not be null");
		
    try  {
		
        MessageDigest digest = MessageDigest.getInstance("SHA-512");
			
        digest.reset();
			
        digest.update(salt);
			
        return MessageDigest.isEqual(digest.digest(password.getBytes("UTF-8")), hash);
			
    
		} catch (NoSuchAlgorithmException | UnsupportedEncodingException e)  {
		
        LOGGER.error("Exception caught", e);
			
    
		}
    return false;
		

	}


}