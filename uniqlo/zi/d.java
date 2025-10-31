package zi;

import zi.n;

/* compiled from: QueueITApiClient.java */
/* loaded from: classes2.dex */
public final class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f38424a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f38425b;

    public d(h hVar, String str) {
        this.f38425b = hVar;
        this.f38424a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((n.a) this.f38425b.f38436b.f38443g).a(0, this.f38424a);
    }
}
