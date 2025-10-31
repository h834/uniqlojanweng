package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class i20 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18772a;

    /* renamed from: b, reason: collision with root package name */
    public final g20 f18773b;

    public i20(t9 t9Var, g20 g20Var) {
        this.f18772a = t9Var;
        this.f18773b = g20Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        com.uniqlo.ja.catalogue.view.mobile.nativelogin.a aVar = (com.uniqlo.ja.catalogue.view.mobile.nativelogin.a) obj;
        aVar.g0 = this.f18773b.a();
        aVar.f10979h0 = t9.d(this.f18772a);
    }
}
