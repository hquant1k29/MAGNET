public class GPTCloneBench  {

public static void main (String [] s) throws VTDException  {
	
    VTDGen vg = new VTDGen ();
		
    AutoPilot ap = new AutoPilot ();
		
    ap.selectXPath ("//part/*[text()]");
		
    if (vg.parseFile ("d:\\xml\\soap.xml", true))  {
		
        VTDNav vn = vg.getNav ();
			
        ap.bind (vn);
			
        for (int i = ap.evalXPath();
			 i != -1;
			 i = ap.evalXPath())  {
			
            System.out.println (" " + vn.toRawString (i) + " = " + vn.toNormalizedString (vn.getText ()));
				
        
			}
    
		} else  {
		
        System.err.println ("invalid xml");
			
    
		}

	}


}