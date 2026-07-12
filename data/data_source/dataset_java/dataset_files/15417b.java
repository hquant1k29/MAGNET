public class GPTCloneBench  {

 private void transform (Integer hash, HSSFCellStyle styleOld, XSSFCellStyle styleNew)  {
	
    setNewStyle(styleNew, styleOld);
		
    putStyleInMap(hash, styleNew);
		

	}


}