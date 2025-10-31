package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ni implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19205a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19206b;

    public ni(t9 t9Var, mm mmVar) {
        this.f19205a = t9Var;
        this.f19206b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        in.v vVar = (in.v) obj;
        this.f19206b.a();
        vVar.getClass();
        t9 t9Var = this.f19205a;
        vVar.f17147f0 = t9.d(t9Var);
        t9Var.N.get();
        vVar.g0 = t9Var.O0.get();
    }
}
