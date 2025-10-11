package filemanager.service;

import filemanager.service.notification.IFileObserver;

import java.util.ArrayList;
import java.util.List;


public class FileEventNotifier {

    public static FileEventNotifier instance = null;

    public static FileEventNotifier getInstance(){
        if(instance == null){
            instance = new FileEventNotifier();
        }
        return instance;
    }

    private List<IFileObserver> observers = new ArrayList<>();

    public void addObserver(IFileObserver observer){
        observers.add(observer);
    }

    public void deleteObserver(IFileObserver observer){
        observers.remove(observer);
    }

    public void notifyObservers(String event){
        for(IFileObserver observer: observers){
            observer.update(event);
        }
    }

}
