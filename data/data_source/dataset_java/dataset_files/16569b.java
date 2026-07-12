public class GPTCloneBench  {

 public static void main (String [] args)  {
	
   TreeSet<String> colors = new TreeSet<String>();
		
    int number_idx = 0;
		
    LinkedHashSet<Integer> number = new LinkedHashSet<Integer>();
		
    for (int i = 0;
		
    i < args.length;
		 i ++)  {
		
        if (args [i] == null)  {
			
            continue;
				
        
			}
        try  {
			
            number.add(Integer.parseInt (args [i]));
				
            number_idx ++;
				
        
			} catch (NumberFormatException e)  {
			
            colors.add(args [i]);
				
        
			}
    
		}
    System.out.println ("-----Number-----");
		
    for (Integer n : number)
        System.out.println(n);
		
    System.out.println ("-----Colors-----");
		
    for (String c : colors)
        System.out.println(c);
		

	}


}