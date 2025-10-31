package op;

import java.util.logging.Level;
import np.h;

/* compiled from: OkHttpChannelBuilder.java */
/* loaded from: classes2.dex */
public final class g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h.a f26812a;

    public g(h.a aVar) {
        this.f26812a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.a aVar = this.f26812a;
        long j10 = aVar.f24901a;
        long max = Math.max(2 * j10, j10);
        np.h hVar = np.h.this;
        if (hVar.f24900b.compareAndSet(j10, max)) {
            np.h.f24898c.log(Level.WARNING, "Increased {0} to {1}", new Object[]{hVar.f24899a, Long.valueOf(max)});
        }
    }
}
