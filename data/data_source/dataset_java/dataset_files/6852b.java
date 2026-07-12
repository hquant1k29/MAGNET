public class GPTCloneBench  {

public boolean isExpectedPassword (final String password, final byte [] salt, final byte [] hash)  {
	
    Validate.notNull(password, "Password must not be null");
		
    Validate.notNull(salt, "Salt must not be null");
		
    Validate.notNull(hash, "Hash must not be null");
		
    try  {
		
        MessageDigest md = MessageDigest.getInstance("SHA-256");
			
        md.update(password.getBytes("UTF-8"));
			
        md.update(salt);
			
        byte[] hashedPassword = md.digest();
			
        return Arrays.equals(hashedPassword, hash);
			
    
		} catch (NoSuchAlgorithmException | UnsupportedEncodingException e)  {
		
        LOGGER.error(String.format("Exception: <%s>", e.getMessage()));
			
    
		}
    return false;
		

	}


}