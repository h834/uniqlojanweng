package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class kb0 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18929a;

    /* renamed from: b, reason: collision with root package name */
    public final qd0 f18930b;

    public kb0(t9 t9Var, qd0 qd0Var) {
        this.f18929a = t9Var;
        this.f18930b = qd0Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ho.e eVar = (ho.e) obj;
        eVar.f16107v0 = this.f18930b.a();
        eVar.f16108w0 = t9.d(this.f18929a);
        eVar.f16109x0 = new an.r();
    }
}
