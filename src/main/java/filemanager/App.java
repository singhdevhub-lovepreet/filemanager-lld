package filemanager;

import filemanager.fileIO.LocalFileIO;
import filemanager.manager.FileManager;
import filemanager.service.FileEventNotifier;
import filemanager.service.notification.FileUpdatesObserver;

public class App {
    public static void main(String[] args) {
        FileManager fileManager = new FileManager(new LocalFileIO());
        FileEventNotifier.getInstance().addObserver(new FileUpdatesObserver());

        String content = "Hey how are you";
        fileManager.upload("C:\\Users\\Lovepreet\\Desktop\\fileManager", content.getBytes());
        // expected:- save afile, get notification
    }
}
