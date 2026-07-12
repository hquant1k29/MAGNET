public class GPTCloneBench  {

public static void main (String [] args)  {
	
    JSch jsch = new JSch ();
		
    try  {
		
        Session session = jsch.getSession ("jschUser", "localhost", 24);
			
        session.setConfig ("StrictHostKeyChecking", "no");
			
        session.setPassword ("jschPass");
			
        session.connect ();
			
        Channel channel = session.openChannel ("sftp");
			
        channel.connect ();
			
        ChannelSftp sftpChannel = (ChannelSftp) channel;
			
        sftpChannel.get ("file.ppt", "/home/user/presentation.ppt");
			
        sftpChannel.exit ();
			
        session.disconnect ();
			
    
		} catch (JSchException | SftpException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}