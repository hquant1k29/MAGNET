public class GPTCloneBench  {

public static void main(String [] args) throws Exception  {
	
    InetAddress inet;
		
    inet = InetAddress.getByAddress(new byte[] {
		127, 0, 0, 1
		});
		
    System.out.println("Ping: "+inet+" "+(inet.isReachable(5000) ? "success" : "failure"));
		
    inet = InetAddress.getByAddress(new byte[] {
		(byte) 93, 184, 216, 34
		});
		
    System.out.println("Ping: "+inet+" "+(inet.isReachable(5000) ? "success" : "failure"));
		

	}


}