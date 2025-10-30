package filemanager.factory;

import filemanager.fileIO.IFileIOStrategy;
import filemanager.manager.FileManager;
import filemanager.service.notification.IFileObserver;

import java.util.List;

public interface FileManagementFactory {

    IFileIOStrategy getFileIOStrategy(String method) throws Exception;
    void subscribe(List<String> observers);
    FileManager getFileManager();

}
