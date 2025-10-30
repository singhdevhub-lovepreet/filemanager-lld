package filemanager.factory;

import filemanager.fileIO.IFileIOStrategy;
import filemanager.manager.FileManager;
import java.util.List;

public class FileManagementFactoryImpl implements FileManagementFactory{

    public IFileIOStrategy strategy = null;

    @Override
    public IFileIOStrategy getFileIOStrategy(String method) throws Exception{
        strategy = FileIOFactory.getFileIOStrategy(method);
        return strategy;
    }

    @Override
    public void subscribe(List<String> observers){
        // homework
    }

    @Override
    public FileManager getFileManager(){
        return new FileManager(strategy);
    }

}
