public class GPTCloneBench  {

public static void main(String args[]) throws Exception  {
	
    InetAddress inet = InetAddress.getLocalHost();
		
    inet = InetAddress.getByAddress(new byte[] {
		127, 0, 0, 1
		});
		
    System.out.println(inet + " Ping: " + inet.isReachable(5000));
		
    inet = InetAddress.getByAddress(new byte[] {
		(byte) 140, (byte) 82, (byte) 118, (byte) 3
		});
		
    System.out.println(inet + " Ping: " + inet.isReachable(5000));
		

	}


}