public class GPTCloneBench  {

 public boolean onOptionsItemSelected(MenuItem item)  {
	
    if (item.getItemId() == android.R.id.home)  {
		
        if (getParentActivityIntent() == null) {
			
            onBackPressed();
				
            Log.i(TAG, "Parent Activity is not specified!");
				
        
			} else  {
			
            NavUtils.navigateUpFromSameTask(this);
				
        
			}
        return true;
			
    
		}
    return false;
		

	}


}