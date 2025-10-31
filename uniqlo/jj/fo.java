package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class fo implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18576a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18577b;

    public fo(t9 t9Var, dv dvVar) {
        this.f18576a = t9Var;
        this.f18577b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        nn.f fVar = (nn.f) obj;
        t9 t9Var = this.f18576a;
        fVar.f24551f0 = t9Var.K.get();
        fVar.g0 = new an.r();
        fVar.f24552h0 = t9.d(t9Var);
        fVar.f24553i0 = this.f18577b.a();
    }
}
