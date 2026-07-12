public class GPTCloneBench  {

 public static void main (String [] args) throws UnknownHostException, IOException  {
	InetAddress inet = InetAddress.getByName("localhost");
		
   System.out.println ("Sending Ping Request to " + inet);
		
   System.out.println (inet.isReachable (5000) ? "Host is reachable" : "Host is NOT reachable");
		
   InetAddress inet2 = InetAddress.getByName ("173.194.32.38");
		
   System.out.println ("Sending Ping Request to " + inet2);
		
   System.out.println (inet2.isReachable (5000) ? "Host is reachable" : "Host is NOT reachable");
		

	}


}