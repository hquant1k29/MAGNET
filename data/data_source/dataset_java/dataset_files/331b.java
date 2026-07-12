public class GPTCloneBench  {

 public static void main (String [] s) throws VTDException  {
	
    VTDGen vg = new VTDGen ();
		
    AutoPilot ap = new AutoPilot ();
		
    ap.selectXPath ("//part/*[text()]");
		
    if (! vg.parseFile ("d:\\xml\\soap.xml", false))  {
		
        System.out.println ("invalid xml");
			
        System.exit (0);
			
    
		}
    VTDNav vn = vg.getNav ();
		
    ap.bind (vn);
		
    int i = 0;
		
    int textIndex;
		
    while ((i = ap.evalXPath ()) != - 1)  {
		
        textIndex = vn.getText ();
			
        System.out.println (" "+vn.toRawString(i) + " = " + vn.toNormalizedString(textIndex));
			
    
		}

	}


}