public class GPTCloneBench  {

 public static void main (String args [])  {
	JSch jsch = new JSch();
		
Session session = jsch.getSession("username","127.0.0.1", 22);
		
session.setConfig("StrictHostKeyChecking", "no");
		
session.setPassword("password");
		
session.connect(45000);
		
Channel channel = session.openChannel("sftp");
		
channel.connect(45000);
			
ChannelSftp sftpChannel = (ChannelSftp) channel;
		
sftpChannel.get("remotefile.txt", "localfile.txt");
		
sftpChannel.logout();
		
session.disconnect();
		

	}


}