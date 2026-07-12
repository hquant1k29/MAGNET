public class GPTCloneBench  {

public static void main (String [] args) throws UnknownHostException, IOException  {
	
 InetAddress inet = InetAddress.getByName ("localhost");
		
 System.out.println ("Ping " + inet);
		
 System.out.println (inet.isReachable (5000) ? "Success" : "Failure");
		
 inet = InetAddress.getByName ("google.com");
		
 System.out.println ("Ping " + inet);
		
 System.out.println (inet.isReachable (5000) ? "Success" : "Failure");
		

	}


}