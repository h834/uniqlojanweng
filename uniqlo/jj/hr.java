package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class hr implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18750a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18751b;

    public hr(t9 t9Var, dv dvVar) {
        this.f18750a = t9Var;
        this.f18751b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        qo.h1 h1Var = (qo.h1) obj;
        h1Var.f28685f0 = this.f18751b.a();
        t9 t9Var = this.f18750a;
        h1Var.g0 = t9.d(t9Var);
        h1Var.f28686h0 = t9Var.F.get();
        t9Var.K.get();
    }
}
