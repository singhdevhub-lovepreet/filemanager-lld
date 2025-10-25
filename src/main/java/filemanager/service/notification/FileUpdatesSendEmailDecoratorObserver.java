package filemanager.service.notification;

public class FileUpdatesSendEmailDecoratorObserver extends FileUpdatesObserverDecorator{

    public FileUpdatesSendEmailDecoratorObserver(IFileObserver fileObserver){
        super(fileObserver);
    }

    @Override
    public void update(String event){
        System.out.println("Sending Email with event payload & " + event);
        fileObserver.update(event);
    }

}
