package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class gc implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18647a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18648b;

    public gc(t9 t9Var, mm mmVar) {
        this.f18647a = t9Var;
        this.f18648b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        qo.a aVar = (qo.a) obj;
        aVar.f28622v0 = this.f18648b.a();
        t9 t9Var = this.f18647a;
        aVar.f28623w0 = t9.d(t9Var);
        aVar.f28624x0 = t9Var.F.get();
        aVar.f28625y0 = t9Var.K.get();
        aVar.f28626z0 = t9Var.J.get();
        aVar.A0 = t9Var.H.get();
    }
}
