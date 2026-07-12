public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String msg = "This~is~another~example~code~to~split~strings~and~print";
		
    System.out.println ("msg length: " + msg.length ());
		
    String [] partitions= msg.split ("~", 8);
		
    IntStream.range(0, partitions.length).forEach(i -> System.out.println("partitions[" + i + "]: (len: " + partitions[i].length()+ ") : " + partitions[i]));
		

	}


}