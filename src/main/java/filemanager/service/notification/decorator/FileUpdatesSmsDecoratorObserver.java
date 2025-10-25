package filemanager.service.notification.decorator;

import filemanager.service.notification.IFileObserver;

public class FileUpdatesSmsDecoratorObserver extends FileUpdatesDecoratorObserver{

    public FileUpdatesSmsDecoratorObserver(IFileObserver fileObserver1){
        super(fileObserver1);
    }

    @Override
    public void update(String event){
        System.out.println("Event: Sending an SMS to the user");
        super.update(event);
    }

}
