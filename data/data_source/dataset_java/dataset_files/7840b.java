public class GPTCloneBench  {

public static void main (String [] args)  {
	
    JSch jsch = new JSch ();
		
    try  {
		
        Session session = jsch.getSession ("newUser", "localhost", 2200);
			
        session.setConfig ("StrictHostKeyChecking", "no");
			
        session.setPassword ("newPass");
			
        session.connect ();
			
        Channel channel = session.openChannel ("sftp");
			
        channel.connect ();
			
        ChannelSftp sftpChannel = (ChannelSftp) channel;
			
        sftpChannel.get ("file2.txt", "/home/user/file2.txt");
			
        sftpChannel.exit ();
			
        session.disconnect ();
			
    
		} catch (JSchException | SftpException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}