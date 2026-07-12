public class GPTCloneBench  {

 protected void onActivityResult(int requestCode, int resultCode, Intent data)  {
	
        super.onActivityResult(requestCode, resultCode, data);
		
        if (requestCode == 0)  {
		
            try  {
			
                Bitmap cameraBitmap;
				
                cameraBitmap = BitmapFactory.decodeFile(myFilesDir + "/temp.jpg");
				
                Bitmap resizedBitmap = Bitmap.createBitmap(cameraBitmap, 0, 0, 
                cameraBitmap.getWidth(), cameraBitmap.getHeight(), null, true);
				
                ivPhoto.setImageBitmap(resizedBitmap);
				
            
			} catch (Exception e)  {
			
                e.printStackTrace();
				
            
			}
        
		}

	}


}