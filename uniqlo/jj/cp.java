package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class cp implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18271a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18272b;

    public cp(t9 t9Var, dv dvVar) {
        this.f18271a = t9Var;
        this.f18272b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        in.l lVar = (in.l) obj;
        this.f18272b.a();
        lVar.getClass();
        t9 t9Var = this.f18271a;
        lVar.f17129f0 = t9.d(t9Var);
        t9Var.N.get();
        t9Var.K.get();
    }
}
