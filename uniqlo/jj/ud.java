package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ud implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19937a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19938b;

    public ud(t9 t9Var, mm mmVar) {
        this.f19937a = t9Var;
        this.f19938b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        nn.f fVar = (nn.f) obj;
        t9 t9Var = this.f19937a;
        fVar.f24551f0 = t9Var.K.get();
        fVar.g0 = new an.r();
        fVar.f24552h0 = t9.d(t9Var);
        fVar.f24553i0 = this.f19938b.a();
    }
}
