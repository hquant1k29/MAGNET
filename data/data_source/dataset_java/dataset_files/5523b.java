public class GPTCloneBench  {

public static void main (String[] args)  {
	
    JSch jsch = new JSch();
		
    Session session;
		
    try  {
		
        session = jsch.getSession("username", "127.0.0.1", 22);
			
        session.setConfig("StrictHostKeyChecking", "no");
			
        session.setPassword("password");
			
        session.connect();
			
        Channel c = session.openChannel("sftp");
			
        c.connect();
			
        ChannelSftp sftp = (ChannelSftp) c;
			
        sftp.get("remotefile.txt", "localfile.txt");
			
        sftp.exit();
			
        session.disconnect();
			
    
		} catch (JSchException | SftpException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}