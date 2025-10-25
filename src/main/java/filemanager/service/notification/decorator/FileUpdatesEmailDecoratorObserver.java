package filemanager.service.notification.decorator;

import filemanager.service.notification.IFileObserver;

public class FileUpdatesEmailDecoratorObserver extends FileUpdatesDecoratorObserver{

    public FileUpdatesEmailDecoratorObserver(IFileObserver fileObserver1){ // smsDecorator
        super(fileObserver1);
    }

    @Override
    public void update(String event){
        System.out.println("Event: Sending an Email to the user");
        super.update(event);
    }

}
