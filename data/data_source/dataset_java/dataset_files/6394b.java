public class GPTCloneBench  {

public static void main (String [] args) throws Exception  {
	
 InetAddress inet = InetAddress.getByAddress(new byte[]  {
		(byte) 127, 0, 0, 1
		});
		
 System.out.println ("Processing " + inet);
		
 System.out.println (inet.isReachable (5000) ? "Available" : "Unavailable");
		
 inet = InetAddress.getByAddress(new byte[]  {
		(byte) 173, (byte) 194, 32, 38
		});
		
 System.out.println ("Processing " + inet);
		
 System.out.println (inet.isReachable (5000) ? "Available" : "Unavailable");
		

	}


}