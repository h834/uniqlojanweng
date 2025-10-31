package td;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes2.dex */
public final class l extends h {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f31661b;

    public l(q qVar) {
        this.f31661b = qVar;
    }

    @Override // td.h
    public final void a() {
        q qVar = this.f31661b;
        if (qVar.f31679m != null) {
            qVar.f31669b.a("Unbind from service.", new Object[0]);
            qVar.f31668a.unbindService(qVar.f31678l);
            qVar.f31674g = false;
            qVar.f31679m = null;
            qVar.f31678l = null;
        }
        qVar.b();
    }
}
