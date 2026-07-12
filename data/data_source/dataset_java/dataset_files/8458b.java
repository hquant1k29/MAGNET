public class GPTCloneBench  {

@Override
protected void onActivityResult(int requestCode, int resultCode, Intent data)  {
	
    super.onActivityResult(requestCode, resultCode, data);
		
    if (requestCode == IMAGE_CAPTURE_CODE)  {
		
        if (resultCode == RESULT_OK)  {
			
            try  {
				
                Bitmap imageBitmap = BitmapFactory.decodeFile(imageFilePath);
					
                imagePreview.setImageBitmap(imageBitmap);
					
            
				} catch (Exception e)  {
				
                e.printStackTrace();
					
            
				}
        
			}
    
		}

	}


}