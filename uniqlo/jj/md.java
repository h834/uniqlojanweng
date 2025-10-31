package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class md implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19085a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19086b;

    public md(t9 t9Var, mm mmVar) {
        this.f19085a = t9Var;
        this.f19086b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ln.b bVar = (ln.b) obj;
        t9 t9Var = this.f19085a;
        bVar.f22583f0 = t9Var.K.get();
        this.f19086b.a();
        bVar.g0 = t9Var.f19823u5.get();
        bVar.f22584h0 = t9.d(t9Var);
    }
}
