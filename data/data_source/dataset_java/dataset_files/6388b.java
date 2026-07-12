public class GPTCloneBench  {

public static void main (String args [])  {
	
    JSch jsch = new JSch ();
		
    try  {
		
        Session session = jsch.getSession ("jschUser", "192.168.0.1", 2022);
			
        session.setConfig ("StrictHostKeyChecking", "no");
			
        session.setPassword ("pass");
			
        session.connect ();
			
        Channel channel = session.openChannel ("sftp");
			
        channel.connect ();
			
        ChannelSftp sftpChannel = (ChannelSftp) channel;
			
        sftpChannel.get ("file.jpg", "/home/user/pic.jpg");
			
        sftpChannel.exit ();
			
        session.disconnect ();
			
    
		} catch (JSchException | SftpException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}