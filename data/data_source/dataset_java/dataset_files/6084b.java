public class GPTCloneBench  {

public static void main (String [] args) throws UnknownHostException, IOException  {
	
    InetAddress inet;
		
    inet = InetAddress.getByName ("localhost");
		
    System.out.println ("Sending Ping Request to " + inet);
		
    System.out.println (inet.isReachable (5000) ? "Host is reachable" : "Host is NOT reachable");
		
    inet = InetAddress.getByName ("google.com");
		
    System.out.println ("Sending Ping Request to " + inet);
		
    System.out.println (inet.isReachable (5000) ? "Host is reachable" : "Host is NOT reachable");
		

	}


}