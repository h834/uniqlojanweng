package vd;

/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
public final class d0 extends a0 {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d f33366i;

    public d0(d dVar) {
        this.f33366i = dVar;
    }

    @Override // vd.a0
    public final void b() {
        synchronized (this.f33366i.f33358f) {
            try {
                if (this.f33366i.f33363l.get() > 0 && this.f33366i.f33363l.decrementAndGet() > 0) {
                    this.f33366i.f33354b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                d dVar = this.f33366i;
                if (dVar.f33365n != null) {
                    dVar.f33354b.b("Unbind from service.", new Object[0]);
                    d dVar2 = this.f33366i;
                    dVar2.f33353a.unbindService(dVar2.f33364m);
                    d dVar3 = this.f33366i;
                    dVar3.f33359g = false;
                    dVar3.f33365n = null;
                    dVar3.f33364m = null;
                }
                this.f33366i.e();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
