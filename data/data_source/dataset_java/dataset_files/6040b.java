public class GPTCloneBench  {

static public void main (String [] argv)  {
	
    System.out.println ("start");
		
    C0 obj = new C0 ();
		
    try  {
		
        System.out.println ("retrieve item: " + obj.getNested().getInnerItem());
			
    
		} catch (Exception e)  {
		
        System.out.println ("failed to retrieve item: " + e.toString ());
			
    
		}
    System.out.println ("finish");
		

	}


}