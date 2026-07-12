public class GPTCloneBench  {

 public void tick (float delta)  {
	
    int i = 0;
		
    for (Entity e : new ArrayList<>(entities))  {
		
        e.tick(delta);
			
        if (e.checkStrength())  {
			
            entities.remove(i);
				
            break;
				
        
			}
        i++;
			
    
		}
    player.tick(delta);
		

	}


}