public class GPTCloneBench  {

 private XSSFFont transform (HSSFFont fontOld)  {
	XSSFFont fontNew = transformFont(fontOld);
		
XSSFFont fontNew = this.workbookNew.createFont();
		
fontNew.setBoldweight(XSSFBoldWeight.fromInt(fontOld.getBoldWeight()));
		
fontNew.setCharSet(FontCharSet.fromByte(fontOld.getCharSet()));
		
fontNew.setColor(fontOld.getColor());
		
fontNew.setFontName(fontOld.getFontName());
		
fontNew.setFontHeight(fontOld.getFontHeight());
		
fontNew.setItalic(fontOld.getItalic());
		
fontNew.setStrikeout(fontOld.getStrikeout());
		
fontNew.setTypeOffset(fontOld.getTypeOffset());
		
fontNew.setUnderline(fontOld.getUnderline());
		
return fontNew;
		

	}


}