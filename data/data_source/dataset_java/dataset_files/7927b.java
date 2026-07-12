public class GPTCloneBench  {

@Override
protected void onActivityResult(int requestCode, int resultCode, Intent data) {
	
    super.onActivityResult(requestCode, resultCode, data);
		
    if (requestCode == REQUEST_IMAGE) {
		
        try  {
			
            Bitmap img = BitmapFactory.decodeFile(filePath+"/img.jpg");
				
            imageDisplay.setImageBitmap(img);
				
        
			} catch (Exception e) {
			
            e.printStackTrace();
				
        
			}
    
		}

	}


}