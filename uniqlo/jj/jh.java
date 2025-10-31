package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class jh implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18872a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18873b;

    public jh(t9 t9Var, mm mmVar) {
        this.f18872a = t9Var;
        this.f18873b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        xo.c cVar = (xo.c) obj;
        cVar.g0 = this.f18873b.a();
        t9 t9Var = this.f18872a;
        cVar.f36326h0 = t9.d(t9Var);
        cVar.f36327i0 = t9Var.H.get();
        cVar.f36328j0 = t9Var.K.get();
        cVar.f36329k0 = new an.r();
    }
}
