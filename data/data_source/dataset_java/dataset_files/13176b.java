public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
 InetAddress inet = InetAddress.getByName("localhost");
		
 System.out.println ("Testing: " + inet);
		
 System.out.println (inet.isReachable (5000) ? "Connected" : "Disconnected");
		
 inet = InetAddress.getByName("google.com");
		
 System.out.println ("Testing: " + inet);
		
 System.out.println (inet.isReachable (5000) ? "Connected" : "Disconnected");
		

	}


}