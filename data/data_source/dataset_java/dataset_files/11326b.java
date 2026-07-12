public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    InetAddress inet = InetAddress.getByAddress(new byte[]  {
		127, 0, 0, 1
		});
		
    System.out.println("Sending Ping Request to " + inet);
		
    System.out.print(inet.isReachable(5000) ? "Host is reachable" : "Host is NOT reachable");
		
    inet = InetAddress.getByAddress(new byte[] {
		88, (byte) 151, 128, 226
		});
		
    System.out.println("\nSending Ping Request to " + inet);
		
    System.out.println(inet.isReachable(5000) ? "Host is reachable" : "Host is NOT reachable");
		

	}


}