package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class oc implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19269a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19270b;

    public oc(t9 t9Var, mm mmVar) {
        this.f19269a = t9Var;
        this.f19270b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        in.a aVar = (in.a) obj;
        t9 t9Var = this.f19269a;
        aVar.f17097f0 = t9Var.H.get();
        t9Var.N.get();
        aVar.g0 = t9.d(t9Var);
        aVar.f17098h0 = this.f19270b.a();
    }
}
