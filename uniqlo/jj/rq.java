package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class rq implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19534a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f19535b;

    public rq(t9 t9Var, dv dvVar) {
        this.f19534a = t9Var;
        this.f19535b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        so.b bVar = (so.b) obj;
        t9 t9Var = this.f19534a;
        bVar.f31303f0 = t9.d(t9Var);
        this.f19535b.a();
        bVar.g0 = t9.a(t9Var);
    }
}
