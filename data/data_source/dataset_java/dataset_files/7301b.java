public class GPTCloneBench  {

  public static void main (String [] Args) throws IOException, VTDException  {
	
    VTDGen vg = new VTDGen ();
		 
    if (vg.parseFile ("input.xml", false)) {
		
        VTDNav vn = vg.getNav();
			
        AutoPilot ap = new AutoPilot (vn);
			
        XMLModifier xm = new XMLModifier (vn);
			
        ap.selectXPath ("/*/place[@id='p14' and @initialMarking='2']/@initialMarking");
			
        int i = -1;
			
        while ((i = ap.evalXPath ()) != -1)  {
			
            xm.updateToken (i+1, "499");
				
        
			}
        xm.output ("new.xml");
			
    
		}

	}


}