package androidx.work;

/* compiled from: Worker.java */
/* loaded from: classes.dex */
public final class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Worker f5999a;

    public e(Worker worker) {
        this.f5999a = worker;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Worker worker = this.f5999a;
        try {
            worker.f5966e.i(worker.f());
        } catch (Throwable th2) {
            worker.f5966e.j(th2);
        }
    }
}
