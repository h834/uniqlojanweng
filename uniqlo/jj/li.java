package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class li implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19007a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19008b;

    public li(t9 t9Var, mm mmVar) {
        this.f19007a = t9Var;
        this.f19008b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ap.g gVar = (ap.g) obj;
        gVar.f6165f0 = this.f19008b.a();
        t9 t9Var = this.f19007a;
        gVar.g0 = t9.d(t9Var);
        t9Var.I.get();
        t9Var.J.get();
        t9Var.H.get();
        gVar.f6166h0 = t9Var.K.get();
        gVar.f6167i0 = new an.r();
    }
}
