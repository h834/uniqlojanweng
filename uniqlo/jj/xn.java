package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class xn implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20168a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f20169b;

    public xn(t9 t9Var, dv dvVar) {
        this.f20168a = t9Var;
        this.f20169b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ln.b bVar = (ln.b) obj;
        t9 t9Var = this.f20168a;
        bVar.f22583f0 = t9Var.K.get();
        this.f20169b.a();
        bVar.g0 = t9Var.f19823u5.get();
        bVar.f22584h0 = t9.d(t9Var);
    }
}
