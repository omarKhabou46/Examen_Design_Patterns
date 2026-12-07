package com.enset.observer;

public interface IObservableExpedition {
    void addObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifier();
}
