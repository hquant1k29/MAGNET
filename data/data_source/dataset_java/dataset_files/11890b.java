public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Map < String, Integer > unique = new TreeMap < String, Integer > ();
		
    for (String string : "House, House, House, Dog, Dog, Dog, Dog".split (", "))  {
		
        unique.put(string, unique.getOrDefault(string, 0) + 1);
			
    
		}
    System.out.println ("Output = " + String.join(", ", unique.keySet()));
		
    System.out.println ("Values = " + new ArrayList<>(unique.values()));
		

	}


}