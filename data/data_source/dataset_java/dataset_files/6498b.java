public class GPTCloneBench  {

public static void main (String [] args) throws UnknownHostException, IOException  {
	
 InetAddress inet = InetAddress.getByName("localhost");
		
 System.out.println ("Testing " + inet);
		
 System.out.println (inet.isReachable (5000) ? "Ping Successful" : "Ping Failed");
		
 inet = InetAddress.getByName("google.com");
		
 System.out.println ("Testing " + inet);
		
 System.out.println (inet.isReachable (5000) ? "Ping Successful" : "Ping Failed");
		

	}


}