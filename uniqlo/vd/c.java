package vd;

/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
public final class c extends a0 {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ td.p f33348i;

    public c(td.p pVar) {
        this.f33348i = pVar;
    }

    @Override // vd.a0
    public final void b() {
        td.p pVar = this.f33348i;
        d dVar = (d) pVar.f31666b;
        dVar.f33354b.b("unlinkToDeath", new Object[0]);
        dVar.f33365n.asBinder().unlinkToDeath(dVar.f33362k, 0);
        d dVar2 = (d) pVar.f31666b;
        dVar2.f33365n = null;
        dVar2.f33359g = false;
    }
}
