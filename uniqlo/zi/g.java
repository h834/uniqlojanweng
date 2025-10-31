package zi;

import zi.n;

/* compiled from: QueueITApiClient.java */
/* loaded from: classes2.dex */
public final class g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f38433a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f38434b;

    public g(h hVar, String str) {
        this.f38434b = hVar;
        this.f38433a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((n.a) this.f38434b.f38436b.f38443g).a(0, "Server did not return valid JSON: " + this.f38433a);
    }
}
