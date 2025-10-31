package od;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes2.dex */
public final class s extends o {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f25799b;

    public s(x xVar) {
        this.f25799b = xVar;
    }

    @Override // od.o
    public final void a() {
        synchronized (this.f25799b.f25810f) {
            try {
                if (this.f25799b.f25814k.get() > 0 && this.f25799b.f25814k.decrementAndGet() > 0) {
                    this.f25799b.f25806b.c("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                x xVar = this.f25799b;
                if (xVar.f25816m != null) {
                    xVar.f25806b.c("Unbind from service.", new Object[0]);
                    x xVar2 = this.f25799b;
                    xVar2.f25805a.unbindService(xVar2.f25815l);
                    x xVar3 = this.f25799b;
                    xVar3.f25811g = false;
                    xVar3.f25816m = null;
                    xVar3.f25815l = null;
                }
                this.f25799b.c();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
