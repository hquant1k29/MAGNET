public class GPTCloneBench  {

public static void main(String[] args) throws VTDException  {
	
    if (new VTDGen().parseFile("input.xml", false))  {
		
        AutoPilot autoPilot = new AutoPilot(new VTDGen().getNav());
			
        autoPilot.selectXPath("/xml/item/@name");
			
        int index;
			
        while ((index = autoPilot.evalXPath()) != -1)
            System.out.println(" Item name is ===>" + new VTDGen().getNav().toString(index + 1));
			
    
		}

	}


}