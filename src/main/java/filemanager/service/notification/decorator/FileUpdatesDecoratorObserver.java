package filemanager.service.notification.decorator;

import filemanager.service.notification.IFileObserver;

public abstract class FileUpdatesDecoratorObserver implements IFileObserver {

    public IFileObserver fileObserver; // smsDecorator

    public FileUpdatesDecoratorObserver(IFileObserver fileObserver){
        this.fileObserver = fileObserver;
    }

    @Override
    public void update(String event){
        fileObserver.update(event);
    };

}
