public class GPTCloneBench  {

 public void tick (float delta)  {
	
    for (Iterator<Entity> iterator = entities.iterator();
		 iterator.hasNext();
		 )  {
		
        Entity e = iterator.next();
			
        e.tick (delta);
			
        if (e.checkStrength())  {
			
            entities.remove(e);
				
            break;
				
        
			}
    
		}
    player.tick (delta);
	}


}