package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class fq implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18580a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18581b;

    public fq(t9 t9Var, dv dvVar) {
        this.f18580a = t9Var;
        this.f18581b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        co.a aVar = (co.a) obj;
        aVar.f7570w0 = t9.d(this.f18580a);
        aVar.f7571x0 = this.f18581b.a();
    }
}
