public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    SSHClient ssh = new SSHClient (new DefaultConfig());
		
    ssh.loadKnownHosts ();
		
    ssh.connect ("localhost");
		
    try  {
		
        ssh.authPassword ("username", "password");
			
        String src = System.getProperty ("user.home") + File.separator + "test_file";
			
        SFTPClient sftp = ssh.newSFTPClient ();
			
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