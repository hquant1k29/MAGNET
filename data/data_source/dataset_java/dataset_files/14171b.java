public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String name = "EminemSlimShady";
		
    Map<Character,Integer> keyValue = new HashMap<>();
		
    
    for(char ch : name.toCharArray())  {
		
        keyValue.compute(ch, (k, v) -> (v == null) ? 1 : ++v);
			
    
		}
    
    keyValue.entrySet().stream().filter(entry -> entry.getValue() > 1)
        .forEach(entry -> System.out.println(entry.getKey() + " : " + entry.getValue()));
		

	}


}