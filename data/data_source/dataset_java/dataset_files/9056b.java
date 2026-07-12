public class GPTCloneBench  {

 public void onRequestPermissionsResult(int requestCode, String permissions[], int[] grantResults)  {
	
    super.onRequestPermissionsResult(requestCode, permissions, grantResults);
		
    if(grantResults.length == 0 || grantResults == null)  {
		
        showNotification("Permission was not granted");
			
    
		} 
    else if(grantResults[0] == PackageManager.PERMISSION_GRANTED)  {
		
        showNotification("Permission granted successfully");
			
    
		} 
    else if(grantResults[0] == PackageManager.PERMISSION_DENIED)  {
		
        showNotification("Permission denied");
			
    
		}

	}


}