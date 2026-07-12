public class GPTCloneBench  {

public TerminalGui[] filterTerminalGui()  {
	
      Collection<TerminalGui> result = new ArrayList<>();
		
      for (Component c : getComponents())  {
		
        if (c instanceof TerminalGui)
          result.add((TerminalGui) c);
			
      
		}
      return result.toArray(new TerminalGui[result.size()]);
		

	}


}