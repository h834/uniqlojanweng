package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class wa0 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20080a;

    /* renamed from: b, reason: collision with root package name */
    public final qd0 f20081b;

    public wa0(t9 t9Var, qd0 qd0Var) {
        this.f20080a = t9Var;
        this.f20081b = qd0Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ho.c cVar = (ho.c) obj;
        t9 t9Var = this.f20080a;
        cVar.f16085v0 = t9.d(t9Var);
        cVar.f16086w0 = new an.r();
        cVar.f16087x0 = this.f20081b.a();
        cVar.f16088y0 = t9Var.J.get();
    }
}
