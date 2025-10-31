package androidx.media3.exoplayer.drm;

import androidx.media3.exoplayer.drm.b;
import java.io.IOException;
import java.util.UUID;

/* loaded from: classes.dex */
public interface DrmSession {

    /* loaded from: classes.dex */
    public static class DrmSessionException extends IOException {

        /* renamed from: a, reason: collision with root package name */
        public final int f4648a;

        public DrmSessionException(int i10, Throwable th2) {
            super(th2);
            this.f4648a = i10;
        }
    }

    static void e(DrmSession drmSession, DrmSession drmSession2) {
        if (drmSession == drmSession2) {
            return;
        }
        if (drmSession2 != null) {
            drmSession2.a(null);
        }
        if (drmSession != null) {
            drmSession.d(null);
        }
    }

    void a(b.a aVar);

    UUID b();

    default boolean c() {
        return false;
    }

    void d(b.a aVar);

    boolean f(String str);

    DrmSessionException g();

    int getState();

    g2.b h();
}
