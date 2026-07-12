public class GPTCloneBench  {

public static void main (String [] args) throws UnknownHostException, IOException  {
	
 InetAddress inet = InetAddress.getByName("localhost");
		
 System.out.println ("Pinging " + inet);
		
 System.out.println (inet.isReachable (5000) ? "Alive" : "Dead");
		
 inet = InetAddress.getByName("google.com");
		
 System.out.println ("Pinging " + inet);
		
 System.out.println (inet.isReachable (5000) ? "Alive" : "Dead");
		

	}


}