package od;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes2.dex */
public final class v extends o {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f25802b;

    public v(w wVar) {
        this.f25802b = wVar;
    }

    @Override // od.o
    public final void a() {
        w wVar = this.f25802b;
        x xVar = wVar.f25803a;
        xVar.f25806b.c("unlinkToDeath", new Object[0]);
        xVar.f25816m.asBinder().unlinkToDeath(xVar.f25813j, 0);
        x xVar2 = wVar.f25803a;
        xVar2.f25816m = null;
        xVar2.f25811g = false;
    }
}
