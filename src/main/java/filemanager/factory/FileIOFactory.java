package filemanager.factory;

import filemanager.fileIO.IFileIOStrategy;
import filemanager.fileIO.LocalFileIO;

import java.util.HashMap;
import java.util.Map;

public class FileIOFactory {

    // factory design pattern
    static Map<String, IFileIOStrategy> fileStrategies = new HashMap<>();

    static {
        fileStrategies.put("local", new LocalFileIO());
    }

    public static IFileIOStrategy getFileIOStrategy(String method) throws Exception{
        if(fileStrategies.containsKey(method)){
            return fileStrategies.get(method);
        }
        throw new RuntimeException("failed to connect!");
    }

}
