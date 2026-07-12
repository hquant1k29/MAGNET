public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
    Map<String, Runnable> actionsMap = new HashMap<>();
		
    actionsMap.put("UP", () -> draw.incrementY (false));
		
    actionsMap.put("DOWN", () -> draw.incrementY (true));
		
    actionsMap.put("LEFT", () -> draw.incrementX (false));
		
    actionsMap.put("RIGHT", () -> draw.incrementX (true));
		    Runnable action = actionsMap.get(direction);
		
    
    if(action != null)  {
		
        action.run();
			
    
		}

	}


}