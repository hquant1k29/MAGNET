public class GPTCloneBench  {

public static void colorCursor(EditText inputElement,@ColorInt int color)  {
	
    try  {
		
        Field cursorField = TextView.class.getDeclaredField("mCursorDrawableRes");
			
        cursorField.setAccessible(true);
			
        int resourceID = cursorField.getInt(inputElement);
			
        Drawable cursorColor = ContextCompat.getDrawable(inputElement.getContext(), resourceID);
			
        cursorColor.setColorFilter(color, PorterDuff.Mode.SRC_IN);
			
        Field editorField = TextView.class.getDeclaredField("mEditor");
			
        editorField.setAccessible(true);
			
        Object editorVal = editorField.get(inputElement);
			
        Drawable [] drawables =  {
			cursorColor, cursorColor
			};
        Field cursorDrawableField= editorVal.getClass().getDeclaredField ("mCursorDrawable");
			
        cursorDrawableField.setAccessible(true);
			
        cursorDrawableField.set(editorVal, drawables);
			
    
		} catch (Exception ex)  {
		
		}

	}


}