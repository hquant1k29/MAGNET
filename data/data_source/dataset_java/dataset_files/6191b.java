public class GPTCloneBench  {

public static void main (String [] s) throws VTDException  {
	
    VTDGen vg = new VTDGen ();
		
    AutoPilot ap = new AutoPilot ();
		
    ap.selectXPath ("//part/*[text()]");
		
    if (! vg.parseFile ("d:\\xml\\soap.xml", false))  {
		
        throw new IllegalArgumentException ("invalid xml");
			
    
		}
    VTDNav vn = vg.getNav ();
		
    ap.bind (vn);
		
    while (ap.evalXPath () != -1)  {
		
        int i = ap.getCurrentIndex ();
			
        System.out.println (" " + vn.toRawString (i) + " = " + vn.toNormalizedString (vn.getText ()));
			
    
		}

	}


}