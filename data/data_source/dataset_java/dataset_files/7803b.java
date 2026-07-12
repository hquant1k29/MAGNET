public class GPTCloneBench  {

 public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
	
    File dstFile = new File(strAbsPathDest + file.getFileName());
		
    if(dstFile.exists()) return FileVisitResult.CONTINUE;
		
    if (!dstFile.getParentFile().exists()) dstFile.getParentFile().mkdir();
		
    Files.copy(file, dstFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
		
    return FileVisitResult.CONTINUE;
		

	}


}