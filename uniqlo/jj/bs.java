package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class bs implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18208a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18209b;

    public bs(t9 t9Var, dv dvVar) {
        this.f18208a = t9Var;
        this.f18209b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        qj.a aVar = (qj.a) obj;
        aVar.f28495f0 = this.f18209b.a();
        t9 t9Var = this.f18208a;
        aVar.g0 = t9.d(t9Var);
        aVar.f28496h0 = t9Var.I.get();
        aVar.f28497i0 = t9Var.K.get();
    }
}
