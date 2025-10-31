package np;

import java.util.concurrent.Executor;
import np.w2;

/* compiled from: SharedResourceHolder.java */
/* loaded from: classes2.dex */
public final class x2 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w2.b f25389a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w2.c f25390b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25391c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w2 f25392d;

    public x2(w2 w2Var, w2.b bVar, w2.c cVar, Executor executor) {
        this.f25392d = w2Var;
        this.f25389a = bVar;
        this.f25390b = cVar;
        this.f25391c = executor;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f25392d) {
            if (this.f25389a.f25370b == 0) {
                try {
                    this.f25390b.b(this.f25391c);
                    this.f25392d.f25366a.remove(this.f25390b);
                    if (this.f25392d.f25366a.isEmpty()) {
                        this.f25392d.f25368c.shutdown();
                        this.f25392d.f25368c = null;
                    }
                } catch (Throwable th2) {
                    this.f25392d.f25366a.remove(this.f25390b);
                    if (this.f25392d.f25366a.isEmpty()) {
                        this.f25392d.f25368c.shutdown();
                        this.f25392d.f25368c = null;
                    }
                    throw th2;
                }
            }
        }
    }
}
