package zi;

import zi.n;

/* compiled from: QueueITApiClient.java */
/* loaded from: classes2.dex */
public final class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f38426a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f38427b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f38428c;

    public e(h hVar, String str, int i10) {
        this.f38428c = hVar;
        this.f38426a = str;
        this.f38427b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((n.a) this.f38428c.f38436b.f38443g).a(this.f38427b, this.f38426a);
    }
}
