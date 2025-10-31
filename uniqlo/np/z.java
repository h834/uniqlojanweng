package np;

/* compiled from: ContextRunnable.java */
/* loaded from: classes2.dex */
public abstract class z implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final mp.n f25400a;

    public z(mp.n nVar) {
        this.f25400a = nVar;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        mp.n nVar = this.f25400a;
        mp.n a10 = nVar.a();
        try {
            a();
        } finally {
            nVar.c(a10);
        }
    }
}
