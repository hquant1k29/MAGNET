public class GPTCloneBench  {

 public boolean onOptionsItemSelected(MenuItem item)  {
	
    if (android.R.id.home == item.getItemId() && getParentActivityIntent() != null)  {
		
        NavUtils.navigateUpFromSameTask(this);
			
        return true;
			
    
		}
    onBackPressed();
		
    Log.w(TAG, "Parent Activity not found!");
		
    return true;
		

	}


}