package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class mp implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19141a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f19142b;

    public mp(t9 t9Var, dv dvVar) {
        this.f19141a = t9Var;
        this.f19142b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        bo.a aVar = (bo.a) obj;
        aVar.f6859v0 = this.f19142b.a();
        t9 t9Var = this.f19141a;
        aVar.f6860w0 = t9.d(t9Var);
        aVar.f6861x0 = new an.r();
        aVar.f6862y0 = t9Var.J.get();
    }
}
