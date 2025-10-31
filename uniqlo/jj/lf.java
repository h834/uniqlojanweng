package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class lf implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19003a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19004b;

    public lf(t9 t9Var, mm mmVar) {
        this.f19003a = t9Var;
        this.f19004b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        fo.v2 v2Var = (fo.v2) obj;
        t9 t9Var = this.f19003a;
        v2Var.f14374v0 = t9Var.J.get();
        v2Var.f14375w0 = this.f19004b.a();
        v2Var.f14376x0 = t9Var.H.get();
        v2Var.f14377y0 = t9Var.S.get();
    }
}
