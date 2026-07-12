public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    final SSHClient ssh = new SSHClient ();
		
    ssh.loadKnownHosts ();
		
    ssh.connect ("local");
		
    try  {
		
        ssh.authPublickey (System.getenv ("USER"));
			
        final String src = System.getenv ("HOME") + File.separator + "test_file";
			
        final SFTPClient sftp = ssh.newSFTPClient ();
			
        try  {
			
            sftp.put (new FileSystemFile(src), "/tmp");
				
        
			} finally  {
			
            sftp.close ();
				
        
			}
    
		} finally  {
		
        ssh.disconnect ();
			
    
		}

	}


}