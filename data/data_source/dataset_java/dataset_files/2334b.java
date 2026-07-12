public class GPTCloneBench  {

 private void transform (XSSFWorkbook workbookOld, HSSFWorkbook workbookNew, Integer hash, XSSFCellStyle styleOld, HSSFCellStyle styleNew)  {
	 styleNew.setAl (styleOld.getAl());
		
styleNew.setBB (styleOld.getBB());
		
styleNew.setBL (styleOld.getBL());
		
styleNew.setBR (styleOld.getBR());
		
styleNew.setDataF (this.transform(workbookOld, workbookNew, styleOld.getDataF()));
		
styleNew.setBBCol (styleOld.getBBCol());
		
styleNew.setFGC (styleOld.getFGC());
		
styleNew.setFP (styleOld.getFP());
		
styleNew.setFM (this.transform(workbookNew, (XSSFFont) styleOld.getFM()));
		
styleNew.setH (styleOld.getH());
		
styleNew.setInd (styleOld.getInd());
		
styleNew.setL (styleOld.getL());
		
styleNew.setVA (styleOld.getVA());
		
styleNew.setWT (styleOld.getWT());
		
this.styleMap.put(hash, styleNew);
		

	}


}