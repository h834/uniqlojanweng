package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class h80 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18715a;

    /* renamed from: b, reason: collision with root package name */
    public final da0 f18716b;

    public h80(t9 t9Var, da0 da0Var) {
        this.f18715a = t9Var;
        this.f18716b = da0Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        qo.h1 h1Var = (qo.h1) obj;
        h1Var.f28685f0 = this.f18716b.a();
        t9 t9Var = this.f18715a;
        h1Var.g0 = t9.d(t9Var);
        h1Var.f28686h0 = t9Var.F.get();
        t9Var.K.get();
    }
}
