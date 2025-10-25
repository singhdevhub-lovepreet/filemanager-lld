package filemanager.service.notification;

public class FileUpdatesSendSmsDecoratorObserver extends FileUpdatesObserverDecorator{

    public FileUpdatesSendSmsDecoratorObserver(IFileObserver fileObserver){
        super(fileObserver);
    }

    @Override
    public void update(String event){
        System.out.println("Sending SMS with event payload & " + event);
        fileObserver.update(event);
    }

}
