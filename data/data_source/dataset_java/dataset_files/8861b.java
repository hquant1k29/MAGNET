public class GPTCloneBench  {

 public boolean onOptionsItemSelected(MenuItem item)  {
	
    boolean result = super.onOptionsItemSelected(item);
		
    if (item.getItemId() == android.R.id.home)  {
		
        if (getParentActivityIntent() == null) {
			
            result = false;
				
            Log.d(TAG, "Error: Missing parent Activity!");
				
            onBackPressed();
				
        
			} else  {
			
            NavUtils.navigateUpFromSameTask(this);
				
        
			}
        return true;
			
    
		}
    return result;
		

	}


}