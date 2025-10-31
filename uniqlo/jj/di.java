package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class di implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18382a;

    public di(t9 t9Var) {
        this.f18382a = t9Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ho.g gVar = (ho.g) obj;
        t9 t9Var = this.f18382a;
        gVar.f16122v0 = t9.d(t9Var);
        gVar.f16123w0 = t9Var.I.get();
        gVar.f16124x0 = t9Var.J.get();
    }
}
