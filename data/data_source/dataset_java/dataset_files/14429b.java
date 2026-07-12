public class GPTCloneBench  {

public static void main(String [] args) throws Exception  {
	
    InetAddress inet = InetAddress.getByAddress(new byte[]  {
		127, 0, 0, 1
		});
		
    System.out.println ("Pinging " + inet);
		
    System.out.println (inet.isReachable(5000) ? "Online" : "Offlnie");
		
    inet = InetAddress.getByAddress(new byte[] {
		74, 125, 67, 100
		});
		
    System.out.println ("Pinging " + inet);
		
    System.out.println (inet.isReachable(5000) ? "Online" : "Offline");
		

	}


}