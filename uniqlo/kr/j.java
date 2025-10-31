package kr;

/* compiled from: ScheduledDirectPeriodicTask.java */
/* loaded from: classes2.dex */
public final class j extends a implements Runnable {
    public j(Runnable runnable, boolean z10) {
        super(runnable, z10);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21888c = Thread.currentThread();
        try {
            this.f21886a.run();
            this.f21888c = null;
        } catch (Throwable th2) {
            dispose();
            this.f21888c = null;
            rr.a.a(th2);
            throw th2;
        }
    }
}
