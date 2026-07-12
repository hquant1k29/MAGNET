public class GPTCloneBench  {

public static void main (String args[])  {
	
    String inp = "my name is khan";
		
    String x [] = inp.split ("\\s");
		
    String cap = "";
		
    for (String h : x)  {
		
        String fir = h.substring (0, 1);
			
        String l_after = h.substring (1);
			
        cap += fir.toUpperCase () + l_after + " ";
			
    
		}
    System.out.println (cap);
		

	}


}