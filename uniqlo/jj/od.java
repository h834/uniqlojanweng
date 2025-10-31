package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class od implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19272a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19273b;

    public od(t9 t9Var, mm mmVar) {
        this.f19272a = t9Var;
        this.f19273b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ln.c cVar = (ln.c) obj;
        t9 t9Var = this.f19272a;
        cVar.f22595f0 = t9.d(t9Var);
        cVar.g0 = this.f19273b.a();
        cVar.f22596h0 = t9Var.K.get();
        cVar.f22597i0 = t9Var.I.get();
        cVar.f22598j0 = t9Var.S.get();
        cVar.f22599k0 = t9Var.H.get();
    }
}
