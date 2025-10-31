package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class gd implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18650a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18651b;

    public gd(t9 t9Var, mm mmVar) {
        this.f18650a = t9Var;
        this.f18651b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ho.d dVar = (ho.d) obj;
        dVar.f16100v0 = this.f18651b.a();
        dVar.f16101w0 = t9.d(this.f18650a);
        dVar.f16102x0 = new an.r();
    }
}
