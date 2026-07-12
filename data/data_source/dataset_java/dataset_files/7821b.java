public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    SSHClient ssh = new SSHClient ();
		
    ssh.loadKnownHosts ();
		
    ssh.connect ("localhost");
		
    try  {
		
        ssh.authPublickey ("user1");
			
        String src = "C:\\test_file";
			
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