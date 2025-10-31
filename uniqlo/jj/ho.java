package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ho implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18745a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18746b;

    public ho(t9 t9Var, dv dvVar) {
        this.f18745a = t9Var;
        this.f18746b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        on.a aVar = (on.a) obj;
        aVar.f34826f0 = this.f18746b.a();
        t9 t9Var = this.f18745a;
        aVar.g0 = t9Var.I.get();
        aVar.f34827h0 = t9Var.J.get();
        aVar.f34830k0 = t9.d(t9Var);
    }
}
