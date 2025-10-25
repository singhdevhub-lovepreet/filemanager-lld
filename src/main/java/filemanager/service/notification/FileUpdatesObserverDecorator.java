package filemanager.service.notification;

public abstract class FileUpdatesObserverDecorator implements IFileObserver {

    public IFileObserver fileObserver;

    public FileUpdatesObserverDecorator(IFileObserver fileObserver){
        this.fileObserver = fileObserver;
    }

    public void update(String event){
        fileObserver.update(event);
    }

}
