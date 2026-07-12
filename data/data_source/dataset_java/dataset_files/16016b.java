public class GPTCloneBench  {

 public boolean isExpectedPassword (String password, byte [] salt, byte [] hash)  {
	
    Preconditions.checkNotNull(password, "Password must not be null");
		
    Preconditions.checkNotNull(salt, "Salt must not be null");
		
    Preconditions.checkNotNull(hash, "Hash must not be null");
		
    try  {
		
        MessageDigest sha = MessageDigest.getInstance("SHA3-512");
			
        sha.reset();
			
        sha.update(password.getBytes("UTF-8"));
			
        byte [] generatedHash = sha.digest(salt);
			
        return MessageDigest.isEqual(generatedHash, hash);
			
    
		} catch (NoSuchAlgorithmException | UnsupportedEncodingException e)  {
		
        LOGGER.error("Exception caught", e);
			
    
		}
    return false;
		

	}


}