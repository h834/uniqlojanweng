package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class jo implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18880a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18881b;

    public jo(t9 t9Var, dv dvVar) {
        this.f18880a = t9Var;
        this.f18881b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        on.d dVar = (on.d) obj;
        dVar.f26721f0 = this.f18881b.a();
        t9 t9Var = this.f18880a;
        dVar.g0 = t9.d(t9Var);
        dVar.f26722h0 = t9Var.I.get();
        dVar.f26723i0 = t9Var.J.get();
        dVar.f26724j0 = t9Var.K.get();
        dVar.f26725k0 = new an.r();
    }
}
