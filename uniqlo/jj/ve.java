package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ve implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20017a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f20018b;

    public ve(t9 t9Var, mm mmVar) {
        this.f20017a = t9Var;
        this.f20018b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        in.l lVar = (in.l) obj;
        this.f20018b.a();
        lVar.getClass();
        t9 t9Var = this.f20017a;
        lVar.f17129f0 = t9.d(t9Var);
        t9Var.N.get();
        t9Var.K.get();
    }
}
