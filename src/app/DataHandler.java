package app;


import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class DataHandler {

    private final Lock locker = new ReentrantLock();

    public int modify(int num) {
        locker.lock();
        try {
            num = num * 3;
            return num;
        } finally {
            locker.unlock();
        }
    }
}
