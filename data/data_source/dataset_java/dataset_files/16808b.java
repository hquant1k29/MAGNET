public class GPTCloneBench  {

public boolean isExpectedPassword (String password, byte [] salt, byte [] hash)  {
	
    Objects.requireNonNull(password);
		
    Objects.requireNonNull(salt);
		
    Objects.requireNonNull(hash);
		
    try  {
		
        MessageDigest md = MessageDigest.getInstance("SHA-256");
			
        md.update(password.getBytes("UTF-8"));
			
        md.update(salt);
			
        final byte[] generatedHash = md.digest();
			
        return MessageDigest.isEqual(generatedHash, hash);
			
    
		} catch (NoSuchAlgorithmException | UnsupportedEncodingException e)  {
		
        LOGGER.error("Exception caught", e);
			
    
		}
    return false;
		

	}


}