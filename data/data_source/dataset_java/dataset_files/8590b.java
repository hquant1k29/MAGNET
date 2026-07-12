public class GPTCloneBench  {

public static void main (String [] args)  {
	
    JSch jsch = new JSch ();
		
    Session session;
		
    try  {
		
        session = jsch.getSession ("user1", "10.0.0.1", 22);
			
        session.setConfig ("StrictHostKeyChecking", "no");
			
        session.setPassword ("qwe123");
			
        session.connect ();
			
        Channel channel = session.openChannel ("sftp");
			
        channel.connect ();
			
        ChannelSftp sftpChannel = (ChannelSftp) channel;
			
        sftpChannel.get ("file.txt", "/home/user1/file.txt");
			
        sftpChannel.exit ();
			
        session.disconnect ();
			
    
		} catch (JSchException | SftpException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}