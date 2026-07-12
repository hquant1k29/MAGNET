public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    SSHClient ssh = new SSHClient ();
		
    ssh.loadKnownHosts ();
		
    ssh.connect ("localhost");
		
    try  {
		
        ssh.authPublickey ("user1");
			
        String src = System.getProperty ("user.home") + File.separator + "Desktop/file.txt";
			
        SFTPClient sftp = ssh.newSFTPClient ();
			
        try  {
			
            sftp.put (new FileSystemFile (src), "/var/tmp");
				
        
			} finally  {
			
            sftp.close ();
				
        
			}
    
		} finally  {
		
        ssh.disconnect ();
			
    
		}

	}


}