public class GPTCloneBench  {

 public static void main (String [] args) throws UnknownHostException, IOException  {
	InetAddress inet = InetAddress.getByName("120.0.1");
		
   System.out.println ("Sending Ping Request to " + inet.getCanonicalHostName());
		
   System.out.println (inet.isReachable (5000) ? "Host is reachable" : "Host is NOT reachable");
		
   InetAddress inet2 = InetAddress.getByAddress (new byte [] {
		(byte) 173, (byte) 194, 32, 38
		});
		
   System.out.println ("Sending Ping Request to " + inet2.getCanonicalHostName());
		
   System.out.println (inet2.isReachable (5000) ? "Host is reachable" : "Host is NOT reachable");
		

	}


}