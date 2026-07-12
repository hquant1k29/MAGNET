public class GPTCloneBench  {

public static void main(String[] args) throws VTDException  {
	
    VTDGen vg = new VTDGen();
		
    vg.setDoc_BR("input.xml");
		
    vg.parse(true);
		
    VTDNav vn = vg.getNav();
		
    AutoPilot ap = new AutoPilot(vn);
		
    ap.selectXPath("/xml/item/@name");
		
    int attrIndex;
		
    while ((attrIndex = ap.evalXPath()) != -1) 
        System.out.println("Item name: " + vn.toNormalizedString(attrIndex));
		

	}


}