package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class b70 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18170a;

    /* renamed from: b, reason: collision with root package name */
    public final da0 f18171b;

    public b70(t9 t9Var, da0 da0Var) {
        this.f18170a = t9Var;
        this.f18171b = da0Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ln.b bVar = (ln.b) obj;
        t9 t9Var = this.f18170a;
        bVar.f22583f0 = t9Var.K.get();
        this.f18171b.a();
        bVar.g0 = t9Var.f19823u5.get();
        bVar.f22584h0 = t9.d(t9Var);
    }
}
