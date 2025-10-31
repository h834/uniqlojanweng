package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class vq implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20035a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f20036b;

    public vq(t9 t9Var, dv dvVar) {
        this.f20035a = t9Var;
        this.f20036b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        lo.b bVar = (lo.b) obj;
        t9 t9Var = this.f20035a;
        bVar.f22703v0 = t9Var.f19823u5.get();
        bVar.f22704w0 = t9.d(t9Var);
        bVar.f22705x0 = t9Var.H.get();
        bVar.f22706y0 = t9.b(t9Var);
        bVar.f22707z0 = this.f20036b.a();
        new an.r();
        bVar.A0 = t9Var.S.get();
    }
}
