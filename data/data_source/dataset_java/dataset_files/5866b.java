public class GPTCloneBench  {

public static void main (String [] args) throws UnknownHostException, IOException  {
	
    InetAddress inet;
		
    byte [] localhost =  {
		127, 0, 0, 1
		};
    byte [] remotehost =  {
		(byte) 173, (byte) 194, 32, 38
		};
    
    inet = InetAddress.getByAddress (localhost);
		
    System.out.println ("Sending Ping Request to " + inet);
		
    System.out.println (inet.isReachable (5000) ? "Host is reachable" : "Host is NOT reachable");
		
    inet = InetAddress.getByAddress (remotehost);
		
    System.out.println ("Sending Ping Request to " + inet);
		
    System.out.println (inet.isReachable (5000) ? "Host is reachable" : "Host is NOT reachable");
		

	}


}