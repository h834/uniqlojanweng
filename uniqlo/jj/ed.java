package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ed implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18482a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18483b;

    public ed(t9 t9Var, mm mmVar) {
        this.f18482a = t9Var;
        this.f18483b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ho.c cVar = (ho.c) obj;
        t9 t9Var = this.f18482a;
        cVar.f16085v0 = t9.d(t9Var);
        cVar.f16086w0 = new an.r();
        cVar.f16087x0 = this.f18483b.a();
        cVar.f16088y0 = t9Var.J.get();
    }
}
