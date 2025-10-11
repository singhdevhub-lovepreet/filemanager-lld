package filemanager.fileIO;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import filemanager.service.FileEventNotifier;

public class LocalFileIO implements IFileIOStrategy {
    @Override
    public void saveFile(String filePath, byte[] data){
        try(FileOutputStream fos = new FileOutputStream(new File(filePath))) {
            fos.write(data);
            FileEventNotifier.getInstance().notifyObservers("Your file has been saved");
            return;
        }catch (Exception ex) {
            System.out.println(ex);
            System.err.println("Not able to save the file at path "+ filePath);
        }
    }

    @Override
    public byte[] readFile(String filePath){
        try {

            File file = new File(filePath);
            boolean exists = file.exists();

            if(!exists){
                return new byte[0];
            }

            FileInputStream fis = new FileInputStream(file);
            byte[] data = fis.readAllBytes();
            FileEventNotifier.getInstance().notifyObservers("Your file has been read");

            fis.close();
            return data;
        }catch(Exception ex){
            System.err.println("Not able to read the file from path "+ filePath);
            return new byte[0];
        }
    }

    @Override
    public void deleteFile(String filePath){
        //
    }

    @Override
    public boolean find(String filePath){
        return true;
    }

}
