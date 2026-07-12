public class GPTCloneBench  {

public static void main(String s[]) throws VTDException  {
	
    VTDGen gen = new VTDGen();
		
    if (!gen.parseFile("input.xml", false)) return;
		
    VTDNav nav = gen.getNav();
		
    AutoPilot autoPilot = new AutoPilot(nav);
		
    autoPilot.selectXPath("/xml/item/@name");
		
    for (int idx = autoPilot.evalXPath();
		 idx != -1;
		 idx = autoPilot.evalXPath())
        System.out.println("Item name: " + nav.toString(idx + 1));
		

	}


}