public class GPTCloneBench  {

 public TerminalGui[] getTerminalGuis()  {
	
    List<TerminalGui> listTerminalGui = new ArrayList<>();
		
    if (getComponents() == null) return null;
		
    for (Component c : getComponents())  {
		
        if (c instanceof TerminalGui)  {
			
            listTerminalGui.add((TerminalGui) c);
				
        
			}
    
		}
    return listTerminalGui.toArray(new TerminalGui[listTerminalGui.size()]);
		

	}


}