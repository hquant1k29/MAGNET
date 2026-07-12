public class GPTCloneBench  {

public static void main(String [] args) throws Exception  {
	
    InetAddress in = InetAddress.getByAddress (new byte[]  {
		127, 0, 0, 1
		});
		
    System.out.println("Request: " + in);
		
    System.out.println(in.isReachable(5000) ? "Reachable" : "Unreachable");
		
    in = InetAddress.getByAddress (new byte[]  {
		(byte) 104, 16, 254, 225
		});
		
    System.out.println("Request: " + in);
		
    System.out.println(in.isReachable(5000) ? "Reachable" : "Unreachable");
		

	}


}