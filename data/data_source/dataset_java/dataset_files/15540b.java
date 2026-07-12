public class GPTCloneBench  {

public byte[] hash(String password, byte[] salt) throws NoSuchAlgorithmException  {
	
    MessageDigest md = MessageDigest.getInstance("SHA-256");
		
    md.update(salt);
		
    md.update(password.getBytes(StandardCharsets.UTF_8));
		
    return md.digest();
		

	}


}