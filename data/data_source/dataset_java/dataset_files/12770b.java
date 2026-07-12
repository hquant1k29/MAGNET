public class GPTCloneBench  {

 public void tick (float delta)  {
	
    Iterator<Entity> iter = entities.iterator();
		
    while(iter.hasNext())  {
		
        Entity e = iter.next();
			
        e.tick (delta);
			
        if (e.checkStrength())  {
			
            entities.remove(e);
				
            break;
				
        
			}
    
		}
    player.tick (delta);
		

	}


}