public class GPTCloneBench  {

public static void main(String[] args) throws VTDException  {
	
    VTDGen vg = new VTDGen();
		
    if (!vg.parseFile("input.xml", false)) return;
		
    VTDNav vn = vg.getNav();
		
    AutoPilot ap = new AutoPilot();
		
    ap.bind(vn);
		
    String xpath = "/xml/item/@name";
		
    ap.selectXPath(xpath);
		
    for (int i = -1;
		 (i = ap.evalXPath()) != -1;
		) 
        System.out.println("Item name: " + vn.toString(i + 1));
		

	}


}