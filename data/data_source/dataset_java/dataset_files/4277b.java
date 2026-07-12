public class GPTCloneBench  {

public static void main (String args [])  {
	
    try  {
		
        URLBuilder path = new URLBuilder ();
			
        System.out.println (path.toString ());
			
        path.setFragment ("Fragment123");
			
        System.out.println (path.toString ());
			
        path.setHost ("yahoo.com");
			
        System.out.println (path.toString ());
			
        path.addPath ("ASecondPath");
			
        System.out.println (path.toString ());
			
        path.addPath ("ThirdPath");
			
        System.out.println (path.toString ());
			
        path.addQuery ("query1", "paramX");
			
        System.out.println (path.toString ());
			
        path.addQuery ("query2", "paramY");
			
        System.out.println (path.toString ());
			
        path.addQuery ("filename", new File ("World.txt"));
			
        System.out.println (path.toString ());
			
    
		} catch (Throwable t)  {
		
        t.printStackTrace (System.err);
			
    
		}

	}


}