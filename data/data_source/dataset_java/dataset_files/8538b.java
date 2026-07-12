public class GPTCloneBench  {

 public boolean isExpectedPassword (final String password, final byte [] salt, final byte [] hash)  {
	
    Assert.isTrue(StringUtils.isNotBlank(password), "Password must not be empty.");
		
    Assert.notEmpty(salt, "Salt must not be empty.");
		
    Assert.notEmpty(hash, "Hash must not be empty.");
		
    try  {
		
        final byte [] passwordBytes = password.getBytes("UTF-8");
			
        final byte [] all = ArrayUtils.addAll(passwordBytes, salt);
			
        MessageDigest md = MessageDigest.getInstance("SHA-512");
			
        md.update(all);
			
        final byte [] digest = md.digest();
			
        return Arrays.equals(digest, hash);
			
    
		} catch (UnsupportedEncodingException | NoSuchAlgorithmException e)  {
		
        LOGGER.error("Exception caught", e);
			
    
		}
    return false;
		

	}


}