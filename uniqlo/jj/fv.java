package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class fv implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18586a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18587b;

    public fv(t9 t9Var, dv dvVar) {
        this.f18586a = t9Var;
        this.f18587b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        in.f fVar = (in.f) obj;
        this.f18587b.a();
        fVar.getClass();
        t9 t9Var = this.f18586a;
        fVar.f17113f0 = t9.d(t9Var);
        t9Var.N.get();
        fVar.g0 = t9Var.O0.get();
    }
}
