public class GPTCloneBench  {

public static void main(String[] args) throws VTDException  {
	
    VTDGen vg = new VTDGen();
		
    if (vg.parseFile("input.xml", false))  {
		
        VTDNav vn = vg.getNav();
			
        AutoPilot ap = new AutoPilot();
			
        ap.bind(vn);
			
        ap.selectXPath("/xml/item/@name");
			
        int i = -1;
			
        while ((i = ap.evalXPath()) != -1) 
            System.out.println("Item name: " + vn.toNormalizedString(i + 1));
			
    
		}

	}


}