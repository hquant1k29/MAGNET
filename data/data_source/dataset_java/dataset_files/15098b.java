public class GPTCloneBench  {

public static void main(String[] args) throws IOException  {
	
    FileChannel srcChannel = new FileInputStream("Code.txt").getChannel();
		
    FileChannel destChannel = new FileOutputStream("Dest.txt", true).getChannel();
		
    destChannel.position(destChannel.size());
		
    destChannel.transferFrom(srcChannel, destChannel.size(), srcChannel.size());
		
    srcChannel.close();
		
    destChannel.close();
		

	}


}