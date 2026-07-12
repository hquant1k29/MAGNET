public class GPTCloneBench  {

 private HSSFFont transform (HSSFWorkbook workbookNew, XSSFFont fontOld)  {
	
HSSFFont fontNew = workbookNew.createFont ();
		
fontNew.setBoldness (fontOld.getBoldweight ());
		
fontNew.setCodePage (fontOld.getCharSet ());
		
fontNew.setColour (fontOld.getColor ());
		
fontNew.setFontFamily (fontOld.getFontName ());
		
fontNew.setHeight (fontOld.getFontHeight ());
		
fontNew.setItalicised (fontOld.getItalic ());
		
fontNew.setStruckThrough (fontOld.getStrikeout ());
		
fontNew.setSubscript (fontOld.getTypeOffset ());
		
fontNew.setUnderlined (fontOld.getUnderline ());
		
return fontNew;
		

	}


}