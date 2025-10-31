package np;

/* compiled from: DelayedClientCall.java */
/* loaded from: classes2.dex */
public final class c0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StringBuilder f24675a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d0 f24676b;

    public c0(d0 d0Var, StringBuilder sb2) {
        this.f24676b = d0Var;
        this.f24675a = sb2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f24676b.g(mp.l0.h.h(this.f24675a.toString()), true);
    }
}
