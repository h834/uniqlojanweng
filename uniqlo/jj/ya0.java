package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ya0 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20214a;

    /* renamed from: b, reason: collision with root package name */
    public final qd0 f20215b;

    public ya0(t9 t9Var, qd0 qd0Var) {
        this.f20214a = t9Var;
        this.f20215b = qd0Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ho.d dVar = (ho.d) obj;
        dVar.f16100v0 = this.f20215b.a();
        dVar.f16101w0 = t9.d(this.f20214a);
        dVar.f16102x0 = new an.r();
    }
}
