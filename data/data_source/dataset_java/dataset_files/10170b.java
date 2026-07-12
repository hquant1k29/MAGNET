public class GPTCloneBench  {

public static void main(String[] args) throws VTDException  {
	
    VTDGen vg = new VTDGen();
		
    if (vg.parseFile("input.xml", false))  {
		
        VTDNav vn = vg.getNav();
			
        AutoPilot ap = new AutoPilot(vn);
			
        String xpath = "/xml/item/@name";
			
        ap.selectXPath(xpath);
			
        int i = -1;
			
        while ((i = ap.evalXPath()) != -1)
            System.out.println(String.format(" Item name is ===>%s", vn.toString(i + 1)));
			
    
		}

	}


}