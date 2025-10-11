package filemanager.service.notification;

public class FileUpdatesObserver implements IFileObserver {
    @Override
    public void update(String event){
        System.out.println("Event: " + event);
    }
}
