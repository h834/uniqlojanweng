package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class hv implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18755a;

    /* renamed from: b, reason: collision with root package name */
    public final g20 f18756b;

    public hv(t9 t9Var, g20 g20Var) {
        this.f18755a = t9Var;
        this.f18756b = g20Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        yn.a aVar = (yn.a) obj;
        aVar.f37614w0 = this.f18756b.a();
        aVar.f37615x0 = t9.d(this.f18755a);
    }
}
