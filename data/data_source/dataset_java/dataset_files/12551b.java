public class GPTCloneBench  {

public static void main (String [] s) throws VTDException  {
	
    VTDGen vg = new VTDGen ();
		
    AutoPilot ap = new AutoPilot ();
		
    ap.selectXPath ("//part/*[text()]");
		
    if (vg.parseFile ("d:\\xml\\soap.xml", true))  {
		
        VTDNav vn = vg.getNav ();
			
        ap.bind (vn);
			
        for (int i = ap.evalXPath ();
			 i != -1;
			 i = ap.evalXPath ())  {
			
            String rawString = vn.toRawString (i);
				
            String normalizedString = vn.toNormalizedString (vn.getText (i));
				
            System.out.println(rawString + " IS " + normalizedString);
				
        
			}
    
		} else  {
		
        System.out.println ("invalid xml");
			
    
		}

	}


}