public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    SSHClient ssh = new SSHClient ();
		
    ssh.loadKnownHosts ();
		
    ssh.connect ("localhost");
		
    try  {
		
        ssh.authPublickey ("admin");
			
        String src = System.getProperty ("user.home") + "/MyFolder/myfile";
			
        SFTPClient sftp = ssh.newSFTPClient ();
			
        try  {
			
            sftp.put (new FileSystemFile (src), "/home/admin");
				
        
			} finally  {
			
            sftp.close ();
				
        
			}
    
		} finally  {
		
        ssh.disconnect ();
			
    
		}

	}


}