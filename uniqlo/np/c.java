package np;

import np.d;
import op.i;

/* compiled from: AbstractStream.java */
/* loaded from: classes2.dex */
public final class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24673a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d.a f24674b;

    public c(d.a aVar, int i10) {
        this.f24674b = aVar;
        this.f24673a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d.a aVar = this.f24674b;
        try {
            aq.b.c();
            try {
                aq.a aVar2 = aq.b.f6223a;
                aVar2.getClass();
                aVar.f24718a.a(this.f24673a);
                aVar2.getClass();
            } catch (Throwable th2) {
                try {
                    aq.b.f6223a.getClass();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            ((i.b) aVar).e(th4);
        }
    }
}
