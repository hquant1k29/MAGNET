public class GPTCloneBench  {

public boolean isExpectedPassword (String password, byte [] salt, byte [] hash)  {
	
    Preconditions.checkArgument(StringUtils.isNotEmpty(password), "Password must not be empty.");
		
    Preconditions.checkArgument(ArrayUtils.isNotEmpty(salt), "Salt must not be empty.");
		
    Preconditions.checkArgument(ArrayUtils.isNotEmpty(hash), "Hash must not be empty.");
		
    try  {
		
        return MessageDigest.isEqual(MessageDigest.getInstance("SHA-256").digest(ArrayUtils.addAll(password.getBytes("UTF-8"), salt)), hash);
			
    
		} catch (NoSuchAlgorithmException | UnsupportedEncodingException e)  {
		
        LOGGER.error("Exception caught", e);
			
    
		}
    return false;
		

	}


}