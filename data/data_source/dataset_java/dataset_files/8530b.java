public class GPTCloneBench  {

 public boolean onOptionsItemSelected(MenuItem item)  {
	
    if(item.getItemId() == android.R.id.home)  {
		
        if(getParentActivityIntent() == null)  {
			
            onBackPressed();
				
            Log.i(TAG, "You forgot to define Parent Activity!");
				
        
			} else  {
			
            NavUtils.navigateUpFromSameTask(this);
				
        
			}
        return true;
			    
		}
    return super.onOptionsItemSelected(item);
		

	}


}