package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ri implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19520a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19521b;

    public ri(t9 t9Var, mm mmVar) {
        this.f19520a = t9Var;
        this.f19521b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        qj.a aVar = (qj.a) obj;
        aVar.f28495f0 = this.f19521b.a();
        t9 t9Var = this.f19520a;
        aVar.g0 = t9.d(t9Var);
        aVar.f28496h0 = t9Var.I.get();
        aVar.f28497i0 = t9Var.K.get();
    }
}
