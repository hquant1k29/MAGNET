public class GPTCloneBench  {

 public static void main (String [] args)  {
	
   String [] colors = new String [args.length];
		
    int color_ix = 0;
		
    ArrayList<Integer> number = new ArrayList<Integer>();
		
    for (int i = 0;
		
    i < args.length;
		 i ++)  {
		
        if (args [i] == null)  {
			
            continue;
				
        
			}
        try  {
			
            number.add(Integer.parseInt (args [i]));
				
        
			} catch (NumberFormatException e)  {
			
            colors [color_ix] = args [i];
				
            color_ix ++;
				
        
			}
    
		}
    System.out.println ("-----Number-----");
		
    for (int i = 0;
		
    i < number.size();
		 i ++)  {
		
        System.out.println (number.get(i));
			
    
		}
    System.out.println ("-----Colors-----");
		
    for (int i = 0;
		
    i < color_ix;
		 i ++)  {
		
        System.out.println (colors [i]);
			
    
		}

	}


}