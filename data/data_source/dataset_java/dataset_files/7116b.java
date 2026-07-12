public class GPTCloneBench  {

public static void main (String [] s)  {
	
    try  {
		
        VTDGen vg = new VTDGen ();
			
        AutoPilot ap = new AutoPilot();
			
        ap.selectXPath ("//part/*[text()]");
			
        if (! vg.parseFile ("d:\\xml\\soap.xml", false))  {
			
            System.out.println ("invalid xml");
				
            System.exit (0);
				
        
			}
        VTDNav vn = vg.getNav ();
			
        ap.bind (vn);
			
        for (int i = ap.evalXPath();
			 i != -1;
			 i = ap.evalXPath())  {
			
            System.out.println (" " + vn.toString (i) + " = " + vn.toNormalizedString (vn.getText ()));
				
        
			}
    
		} catch (VTDException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}