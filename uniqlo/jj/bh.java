package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class bh implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18193a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18194b;

    public bh(t9 t9Var, mm mmVar) {
        this.f18193a = t9Var;
        this.f18194b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        bp.b bVar = (bp.b) obj;
        bVar.f6870f0 = this.f18194b.a();
        t9 t9Var = this.f18193a;
        bVar.g0 = t9.d(t9Var);
        bVar.f6871h0 = t9Var.I.get();
        bVar.f6872i0 = t9Var.J.get();
    }
}
