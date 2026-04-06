package hu.pte.mik.prog4.gyakzh1.util;

import java.util.concurrent.atomic.AtomicLong;

public class IdProvider {
    private final static IdProvider INSTANCE = new IdProvider();

    private final AtomicLong id = new AtomicLong(1L);

    public IdProvider() {
    }

    public static IdProvider getInstance(){
        return INSTANCE;
    }

    public Long getNewId(){
        return this.id.incrementAndGet();
    }
}
