public class GPTCloneBench  {

 public boolean onOptionsItemSelected(MenuItem item)  {
	
    if(item.getItemId() == android.R.id.home)  {
		
        if(getParentActivityIntent()==null)  {
			
            onBackPressed();
				
            Log.i(TAG, "Parent Activity missing!");
				
        
			} else  {
			
            NavUtils.navigateUpFromSameTask(this);
				
        
			}
        return true;
			    
		}
    return super.onOptionsItemSelected(item);
		

	}


}