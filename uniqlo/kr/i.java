package kr;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: RxThreadFactory.java */
/* loaded from: classes2.dex */
public final class i extends AtomicLong implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final String f21953a;

    /* renamed from: b, reason: collision with root package name */
    public final int f21954b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f21955c;

    /* compiled from: RxThreadFactory.java */
    /* loaded from: classes2.dex */
    public static final class a extends Thread {
        public a(String str, Runnable runnable) {
            super(runnable, str);
        }
    }

    public i(String str) {
        this(str, 5, false);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread;
        String str = this.f21953a + '-' + incrementAndGet();
        if (this.f21955c) {
            thread = new a(str, runnable);
        } else {
            thread = new Thread(runnable, str);
        }
        thread.setPriority(this.f21954b);
        thread.setDaemon(true);
        return thread;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public final String toString() {
        return a0.a.n(new StringBuilder("RxThreadFactory["), this.f21953a, "]");
    }

    public i(String str, int i10, boolean z10) {
        this.f21953a = str;
        this.f21954b = i10;
        this.f21955c = z10;
    }
}
