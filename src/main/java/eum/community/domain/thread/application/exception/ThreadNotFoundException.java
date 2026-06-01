package eum.community.domain.thread.application.exception;

public class ThreadNotFoundException extends RuntimeException {
    public ThreadNotFoundException() {
        super("Thread not found");
    }
}
