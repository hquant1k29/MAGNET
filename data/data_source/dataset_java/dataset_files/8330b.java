public class GPTCloneBench  {

public static void main (String [] args) throws IOException, UnknownHostException  {
	
 InetAddress inet = InetAddress.getLocalHost ();
		
 System.out.println ("Ping: " + inet);
		
 System.out.println (inet.isReachable (5000) ? "Reachable" : "Not Reachable");
		
 inet = InetAddress.getByName ("google.com");
		
 System.out.println ("Ping: " + inet);
		
 System.out.println (inet.isReachable (5000) ? "Reachable" : "Not Reachable");
		

	}


}