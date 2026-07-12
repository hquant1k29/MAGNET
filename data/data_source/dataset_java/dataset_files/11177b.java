public class GPTCloneBench  {

public static void main (String [] args)  {
	
    List<String> colors = new ArrayList<>();
		
    List<Integer> numbers = new ArrayList<>();
		
    for (String arg : args)  {
		
        try  {
			
            numbers.add(Integer.parseInt(arg));
				
        
			} catch (NumberFormatException e)  {
			
            colors.add(arg);
				
        
			}
    
		}
    System.out.println ("-----Number-----");
		
    numbers.forEach(System.out::println);
		
    System.out.println ("-----Colors-----");
		
    colors.forEach(System.out::println);
		

	}


}