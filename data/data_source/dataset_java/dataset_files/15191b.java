public class GPTCloneBench  {

public boolean isExpectedPassword (final String password, final byte [] salt, final byte [] hash)  {
	
    if(password == null || salt == null || hash == null) {
		
        throw new IllegalArgumentException("Arguments must not be null");
			
    
		}
    try  {
		
        MessageDigest messageDigest = MessageDigest.getInstance("SHA3-512");
			
        messageDigest.update(salt);
			
        messageDigest.update(password.getBytes(StandardCharsets.UTF_8));
			
        byte[] computedHash = messageDigest.digest();
			
        return Arrays.equals(computedHash, hash);
			
    
		} catch (NoSuchAlgorithmException e)  {
		
        LOGGER.error(" NoSuchAlgorithmException encountered", e);
			
    
		}
    return false;
		

	}


}