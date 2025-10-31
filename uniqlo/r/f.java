package r;

/* compiled from: BiometricFragment.java */
/* loaded from: classes.dex */
public final class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f28908a;

    public f(e eVar) {
        this.f28908a = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w wVar = this.f28908a.g0;
        if (wVar.f28937e == null) {
            wVar.f28937e = new v();
        }
        wVar.f28937e.b();
    }
}
