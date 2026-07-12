public class GPTCloneBench  {

public static void main (String [] args) throws UnknownHostException, IOException  {
	
    InetAddress inet;
		
    inet = InetAddress.getByName ("127.0.0.1");
		
    System.out.println ("Sending Ping Request to " + inet);
		
    System.out.println (inet.isReachable (5000) ? "Host is reachable" : "Host is NOT reachable");
		
    inet = InetAddress.getByName ("173.194.32.38");
		
    System.out.println ("Sending Ping Request to " + inet);
		
    System.out.println (inet.isReachable (5000) ? "Host is reachable" : "Host is NOT reachable");
		

	}


}