package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class vh implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20022a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f20023b;

    public vh(t9 t9Var, mm mmVar) {
        this.f20022a = t9Var;
        this.f20023b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        bp.g gVar = (bp.g) obj;
        gVar.f6892f0 = this.f20023b.a();
        t9 t9Var = this.f20022a;
        gVar.g0 = t9.d(t9Var);
        gVar.f6893h0 = t9Var.I.get();
        gVar.f6894i0 = t9Var.J.get();
        gVar.f6895j0 = t9Var.K.get();
    }
}
