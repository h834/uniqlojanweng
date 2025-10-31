package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class xg implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20160a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f20161b;

    public xg(t9 t9Var, mm mmVar) {
        this.f20160a = t9Var;
        this.f20161b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        so.b bVar = (so.b) obj;
        t9 t9Var = this.f20160a;
        bVar.f31303f0 = t9.d(t9Var);
        this.f20161b.a();
        bVar.g0 = t9.a(t9Var);
    }
}
