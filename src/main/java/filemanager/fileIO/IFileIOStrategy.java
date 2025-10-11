package filemanager.fileIO;

import java.io.File;
import java.io.FileOutputStream;

public interface IFileIOStrategy {
    
    public void saveFile(String filePath, byte[] data);
    public byte[] readFile(String filePath);
    public void deleteFile(String filePath);
    public boolean find(String filePath);
        

}
