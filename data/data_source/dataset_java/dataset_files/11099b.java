public class GPTCloneBench  {

 public void tick(float delta)  {
	
    for (int i = entities.size() - 1;
		 i >= 0;
		 i--)  {
		
        entities.get(i).tick(delta);
			
        if (entities.get(i).checkStrength())  {
			
            entities.remove(i);
				
            break;
				
        
			}
    
		}
    player.tick(delta);
		

	}


}