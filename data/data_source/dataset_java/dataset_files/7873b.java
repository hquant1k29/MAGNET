public class GPTCloneBench  {

public void tick (float delta)  {
	
    Iterator<Entity> iterator = entities.iterator();
		
    Entity removeEntity = null;
		
    while (iterator.hasNext())  {
		
        Entity e = iterator.next();
			
        e.tick(delta);
			
        if(e.checkStrength()) {
			
            removeEntity = e;
				
            iterator.remove();
				
            break;
				
        
			}
    
		}
    player.tick(delta);
		

	}


}