public class GPTCloneBench  {

public boolean isExpectedPassword (final String password, final byte [] salt, final byte [] hash)  {
	
    Objects.requireNonNull(password, "Password must not be null");
		
    Objects.requireNonNull(salt, "Salt must not be null");
		
    Objects.requireNonNull(hash, "Hash must not be null");
		
    try  {
		
        MessageDigest md = MessageDigest.getInstance("SHA3-512");
			
        md.update(password.getBytes(StandardCharsets.UTF_8));
			
        md.update(salt);
			
        byte[] calculatedHash = md.digest();
			
        return Arrays.equals(calculatedHash, hash);
			
    
		} catch (NoSuchAlgorithmException e)  {
		
        LOGGER.error(" NoSuchAlgorithmException encountered", e);
			
    
		}
    return false;
		

	}


}