public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    SSHClient ssh = new SSHClient ();
		
    ssh.loadKnownHosts ();
		
    ssh.connect ("0.0.0.0");
		
    try  {
		
        ssh.authPublickey ("root");
			
        String src = "/home/user/test_file";
			
        SFTPClient sftp = ssh.newSFTPClient ();
			
        try  {
			
            sftp.put (new FileSystemFile (src), "/root");
				
        
			} finally  {
			
            sftp.close ();
				
        
			}
    
		} finally  {
		
        ssh.disconnect ();
			
    
		}

	}


}