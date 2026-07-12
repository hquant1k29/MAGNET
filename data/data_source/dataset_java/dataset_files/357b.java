public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    final SSHClient ssh = new SSHClient();
		
    ssh.loadKnownHosts();
		
    ssh.connect("example.com");
		
    try  {
		
        ssh.authPublickey ("jaimsullivan");
			
        final String src = System.getProperty("user.home") + File.separator + "example_file";
			
        final SFTPClient sftp = ssh.newSFTPClient ();
			
        try  {
			
            sftp.put (new FileSystemFile (src), "/tmp");
				
        
			} finally  {
			
            sftp.close ();
				
        
			}
    
		} finally  {
		
        ssh.disconnect ();
			
    
		}

	}


}