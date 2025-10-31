package np;

import np.d0;

/* compiled from: DelayedClientCall.java */
/* loaded from: classes2.dex */
public final class e0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ mp.l0 f24759a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ mp.f0 f24760b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0.i f24761c;

    public e0(d0.i iVar, mp.l0 l0Var, mp.f0 f0Var) {
        this.f24761c = iVar;
        this.f24759a = l0Var;
        this.f24760b = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f24761c.f24747a.a(this.f24760b, this.f24759a);
    }
}
