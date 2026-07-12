public class GPTCloneBench  {

 public TerminalGui[] getTerminalGuis()  {
	
    Components comps[] = getComponents();
		
    List<TerminalGui> guiList = new ArrayList<TerminalGui>();
		
    if (comps == null) return null;
		
    for (Component c : comps)  {
		
        if (c instanceof TerminalGui)  {
			
            guiList.add(c);
				
        
			}
    
		}
    return guiList.toArray(new TerminalGui[guiList.size()]);
		

	} 


}