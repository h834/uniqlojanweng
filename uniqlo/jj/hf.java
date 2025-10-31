package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class hf implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18732a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18733b;

    public hf(t9 t9Var, mm mmVar) {
        this.f18732a = t9Var;
        this.f18733b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        bo.a aVar = (bo.a) obj;
        aVar.f6859v0 = this.f18733b.a();
        t9 t9Var = this.f18732a;
        aVar.f6860w0 = t9.d(t9Var);
        aVar.f6861x0 = new an.r();
        aVar.f6862y0 = t9Var.J.get();
    }
}
