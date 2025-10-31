package cr;

import java.util.concurrent.CountDownLatch;
import wq.r;

/* compiled from: BlockingMultiObserver.java */
/* loaded from: classes2.dex */
public final class e<T> extends CountDownLatch implements r<T>, wq.c, wq.h<T> {

    /* renamed from: a, reason: collision with root package name */
    public T f11254a;

    /* renamed from: b, reason: collision with root package name */
    public Throwable f11255b;

    /* renamed from: c, reason: collision with root package name */
    public xq.b f11256c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f11257d;

    public e() {
        super(1);
    }

    @Override // wq.c, wq.h
    public final void a() {
        countDown();
    }

    @Override // wq.r
    public final void b(xq.b bVar) {
        this.f11256c = bVar;
        if (this.f11257d) {
            bVar.dispose();
        }
    }

    @Override // wq.r
    public final void onError(Throwable th2) {
        this.f11255b = th2;
        countDown();
    }

    @Override // wq.r
    public final void onSuccess(T t7) {
        this.f11254a = t7;
        countDown();
    }
}
