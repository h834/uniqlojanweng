package qq;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: RxThreadFactory.java */
/* loaded from: classes2.dex */
public final class e extends AtomicLong implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final String f28841a;

    /* renamed from: b, reason: collision with root package name */
    public final int f28842b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f28843c;

    /* compiled from: RxThreadFactory.java */
    /* loaded from: classes2.dex */
    public static final class a extends Thread {
        public a(String str, Runnable runnable) {
            super(runnable, str);
        }
    }

    public e(String str) {
        this(str, 5, false);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread;
        String str = this.f28841a + '-' + incrementAndGet();
        if (this.f28843c) {
            thread = new a(str, runnable);
        } else {
            thread = new Thread(runnable, str);
        }
        thread.setPriority(this.f28842b);
        thread.setDaemon(true);
        return thread;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public final String toString() {
        return a0.a.n(new StringBuilder("RxThreadFactory["), this.f28841a, "]");
    }

    public e(String str, int i10, boolean z10) {
        this.f28841a = str;
        this.f28842b = i10;
        this.f28843c = z10;
    }
}
