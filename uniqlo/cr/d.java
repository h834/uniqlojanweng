package cr;

import java.util.concurrent.CountDownLatch;
import wq.n;

/* compiled from: BlockingFirstObserver.java */
/* loaded from: classes2.dex */
public final class d<T> extends CountDownLatch implements n<Object>, xq.b {

    /* renamed from: a, reason: collision with root package name */
    public Object f11250a;

    /* renamed from: b, reason: collision with root package name */
    public Throwable f11251b;

    /* renamed from: c, reason: collision with root package name */
    public xq.b f11252c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f11253d;

    public d() {
        super(1);
    }

    @Override // wq.n
    public final void a() {
        countDown();
    }

    @Override // wq.n
    public final void b(xq.b bVar) {
        this.f11252c = bVar;
        if (this.f11253d) {
            bVar.dispose();
        }
    }

    @Override // wq.n
    public final void c(T t7) {
        if (this.f11250a == null) {
            this.f11250a = t7;
            this.f11252c.dispose();
            countDown();
        }
    }

    @Override // xq.b
    public final void dispose() {
        this.f11253d = true;
        xq.b bVar = this.f11252c;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    @Override // wq.n
    public final void onError(Throwable th2) {
        if (this.f11250a == null) {
            this.f11251b = th2;
        }
        countDown();
    }
}
