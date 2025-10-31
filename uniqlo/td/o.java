package td;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes2.dex */
public final class o extends h {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f31664b;

    public o(p pVar) {
        this.f31664b = pVar;
    }

    @Override // td.h
    public final void a() {
        p pVar = this.f31664b;
        q qVar = (q) pVar.f31666b;
        qVar.f31669b.a("unlinkToDeath", new Object[0]);
        qVar.f31679m.asBinder().unlinkToDeath(qVar.f31676j, 0);
        q qVar2 = (q) pVar.f31666b;
        qVar2.f31679m = null;
        qVar2.f31674g = false;
    }
}
