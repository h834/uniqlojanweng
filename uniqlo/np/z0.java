package np;

import np.u;

/* compiled from: Http2Ping.java */
/* loaded from: classes2.dex */
public final class z0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u.a f25401a;

    public z0(u.a aVar, long j10) {
        this.f25401a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f25401a.onSuccess();
    }
}
