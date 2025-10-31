package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class nh implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19203a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19204b;

    public nh(t9 t9Var, mm mmVar) {
        this.f19203a = t9Var;
        this.f19204b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        qo.h1 h1Var = (qo.h1) obj;
        h1Var.f28685f0 = this.f19204b.a();
        t9 t9Var = this.f19203a;
        h1Var.g0 = t9.d(t9Var);
        h1Var.f28686h0 = t9Var.F.get();
        t9Var.K.get();
    }
}
