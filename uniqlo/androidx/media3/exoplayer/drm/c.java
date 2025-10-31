package androidx.media3.exoplayer.drm;

import a2.j;
import android.os.Looper;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.b;
import i2.i0;

/* compiled from: DrmSessionManager.java */
/* loaded from: classes.dex */
public interface c {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4658a = new a();

    /* compiled from: DrmSessionManager.java */
    /* loaded from: classes.dex */
    public interface b {

        /* renamed from: g, reason: collision with root package name */
        public static final j f4659g = new j(7);

        void a();
    }

    void b(Looper looper, i0 i0Var);

    DrmSession c(b.a aVar, androidx.media3.common.i iVar);

    int d(androidx.media3.common.i iVar);

    default b f(b.a aVar, androidx.media3.common.i iVar) {
        return b.f4659g;
    }

    default void a() {
    }

    default void e() {
    }

    /* compiled from: DrmSessionManager.java */
    /* loaded from: classes.dex */
    public class a implements c {
        @Override // androidx.media3.exoplayer.drm.c
        public final DrmSession c(b.a aVar, androidx.media3.common.i iVar) {
            if (iVar.f3975w == null) {
                return null;
            }
            return new e(new DrmSession.DrmSessionException(6001, new UnsupportedDrmException()));
        }

        @Override // androidx.media3.exoplayer.drm.c
        public final int d(androidx.media3.common.i iVar) {
            if (iVar.f3975w != null) {
                return 1;
            }
            return 0;
        }

        @Override // androidx.media3.exoplayer.drm.c
        public final void b(Looper looper, i0 i0Var) {
        }
    }
}
