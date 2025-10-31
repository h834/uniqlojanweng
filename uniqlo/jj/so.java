package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class so implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19642a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f19643b;

    public so(t9 t9Var, dv dvVar) {
        this.f19642a = t9Var;
        this.f19643b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        fo.p pVar = (fo.p) obj;
        this.f19643b.a();
        pVar.getClass();
        pVar.f14197v0 = t9.d(this.f19642a);
    }
}
