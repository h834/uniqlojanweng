package r;

/* compiled from: BiometricFragment.java */
/* loaded from: classes.dex */
public final class l implements androidx.lifecycle.y<Boolean> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f28914a;

    public l(e eVar) {
        this.f28914a = eVar;
    }

    @Override // androidx.lifecycle.y
    public final void b(Boolean bool) {
        if (bool.booleanValue()) {
            e eVar = this.f28914a;
            eVar.s0(1);
            eVar.t0();
            w wVar = eVar.g0;
            if (wVar.F == null) {
                wVar.F = new androidx.lifecycle.x<>();
            }
            w.y(wVar.F, Boolean.FALSE);
        }
    }
}
