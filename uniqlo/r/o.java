package r;

/* compiled from: BiometricFragment.java */
/* loaded from: classes.dex */
public final class o implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f28919a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f28920b;

    public o(e eVar, r rVar) {
        this.f28920b = eVar;
        this.f28919a = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w wVar = this.f28920b.g0;
        if (wVar.f28937e == null) {
            wVar.f28937e = new v();
        }
        wVar.f28937e.c(this.f28919a);
    }
}
