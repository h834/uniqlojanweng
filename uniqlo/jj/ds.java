package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ds implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18396a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18397b;

    public ds(t9 t9Var, dv dvVar) {
        this.f18396a = t9Var;
        this.f18397b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        vo.b bVar = (vo.b) obj;
        this.f18397b.a();
        bVar.getClass();
        t9 t9Var = this.f18396a;
        bVar.f33617w0 = t9.d(t9Var);
        bVar.f33618x0 = t9Var.N0.get();
    }
}
