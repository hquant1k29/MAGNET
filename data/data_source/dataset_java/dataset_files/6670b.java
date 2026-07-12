public class Main  {

    public static void main(String[] args) throws VTDException  {
	
        VTDGen vg = new VTDGen();
		
        if (!vg.parseFile("input.xml", true)) System.exit(1);
		
        VTDNav vn = vg.getNav();
		
        AutoPilot ap = new AutoPilot(vn);
		
        ap.selectXPath("/xml/item/@name");
		
        int i = -1;
		
        while ((i = ap.evalXPath()) != -1) 
            System.out.println("Item name: " +  vn.toString(i + 1));
		
    
	}

}
