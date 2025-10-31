package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ae implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18114a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18115b;

    public ae(t9 t9Var, mm mmVar) {
        this.f18114a = t9Var;
        this.f18115b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        on.d dVar = (on.d) obj;
        dVar.f26721f0 = this.f18115b.a();
        t9 t9Var = this.f18114a;
        dVar.g0 = t9.d(t9Var);
        dVar.f26722h0 = t9Var.I.get();
        dVar.f26723i0 = t9Var.J.get();
        dVar.f26724j0 = t9Var.K.get();
        dVar.f26725k0 = new an.r();
    }
}
