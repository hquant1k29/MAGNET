public class GPTCloneBench  {

public boolean isExpectedPassword (final String password, final byte [] salt, final byte [] hash)  {
	
    if (password == null || salt == null || hash == null)  {
		
        throw new NullPointerException();
			
    
		}
    try  {
		
        MessageDigest md = MessageDigest.getInstance("SHA3-512");
			
        md.update(password.getBytes(StandardCharsets.UTF_8));
			
        md.update(salt);
			
        byte[] computedHash = md.digest();
			
        return Arrays.equals(computedHash, hash);
			
    
		} catch (NoSuchAlgorithmException e)  {
		
        LOGGER.error(" NoSuchAlgorithmException encountered", e);
			
    
		}
   return false;
		

	}


}