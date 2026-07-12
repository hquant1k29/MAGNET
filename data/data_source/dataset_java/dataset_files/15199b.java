public class GPTCloneBench  {

 public static void main (String [] args)  {
	
   String [] colors = new String [args.length];
		
   ArrayList<Integer> numbers = new ArrayList<Integer>();
		
   for (int i = 0;
		 i < args.length;
		 i++)  {
		
       if(args[i] == null)
           continue;
			
       try  {
			
           numbers.add(Integer.parseInt(args[i]));
				
       
			} catch (NumberFormatException e)  {
			
           colors[i] = args[i];
				
       
			}
   
		}
   System.out.println ("-----Number-----");
		
   for (int i = 0;
		 i < numbers.size();
		 i++)
       System.out.println(numbers.get(i));
		   System.out.println ("-----Colors-----");
		
   for (int i = 0;
		 i < colors.length;
		 i++)
       if(colors[i] != null)
           System.out.println(colors[i]);
		

	}


}