package filemanager;

import filemanager.factory.FileIOFactory;
import filemanager.factory.FileManagementFactory;
import filemanager.factory.FileManagementFactoryImpl;
import filemanager.fileIO.IFileIOStrategy;
import filemanager.fileIO.LocalFileIO;
import filemanager.manager.FileManager;
import filemanager.service.FileEventNotifier;
import filemanager.service.notification.FileUpdatesObserver;
import filemanager.service.notification.decorator.FileUpdatesEmailDecoratorObserver;
import filemanager.service.notification.decorator.FileUpdatesSmsDecoratorObserver;

import static java.lang.System.exit;

public class App {
    public static void main(String[] args) {

        IFileIOStrategy strategy = null;
        FileManagementFactory factory = new FileManagementFactoryImpl();

        try{
            strategy = factory.getFileIOStrategy("local");
        }catch (Exception ex){
            System.err.println("feature not available");
            exit(1);
        }

        FileManager fileManager = new FileManager(strategy);
        FileEventNotifier.getInstance().addObserver(
                new FileUpdatesSmsDecoratorObserver(new FileUpdatesEmailDecoratorObserver(new FileUpdatesObserver())
        ));

        String content = "Hey how are you";
        fileManager.upload("C:\\Users\\Lovepreet\\Desktop\\fileManager\\test.txt", content.getBytes());
        // expected:- save afile, get notification
    }
}
