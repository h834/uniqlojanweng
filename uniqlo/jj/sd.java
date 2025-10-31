package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class sd implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19623a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19624b;

    public sd(t9 t9Var, mm mmVar) {
        this.f19623a = t9Var;
        this.f19624b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ln.a aVar = (ln.a) obj;
        aVar.f34826f0 = this.f19624b.a();
        t9 t9Var = this.f19623a;
        aVar.g0 = t9Var.I.get();
        aVar.f34827h0 = t9Var.J.get();
        aVar.f34830k0 = t9.d(t9Var);
        t9Var.K.get();
    }
}
