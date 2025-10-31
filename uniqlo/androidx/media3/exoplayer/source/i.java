package androidx.media3.exoplayer.source;

import android.os.Handler;
import i2.i0;

/* compiled from: MediaSource.java */
/* loaded from: classes.dex */
public interface i {

    /* compiled from: MediaSource.java */
    /* loaded from: classes.dex */
    public interface a {
        i a(androidx.media3.common.k kVar);

        a b(m2.c cVar);

        a c(androidx.media3.exoplayer.upstream.b bVar);
    }

    /* compiled from: MediaSource.java */
    /* loaded from: classes.dex */
    public static final class b extends a2.m {
        public b(Object obj) {
            super(-1L, obj);
        }

        public final b b(Object obj) {
            a2.m mVar;
            if (this.f156a.equals(obj)) {
                mVar = this;
            } else {
                mVar = new a2.m(obj, this.f157b, this.f158c, this.f159d, this.f160e);
            }
            return new b(mVar);
        }

        public b(Object obj, int i10, long j10) {
            super(obj, -1, -1, j10, i10);
        }

        public b(Object obj, int i10, int i11, long j10) {
            super(obj, i10, i11, j10, -1);
        }

        public b(long j10, Object obj) {
            super(j10, obj);
        }

        public b(a2.m mVar) {
            super(mVar);
        }
    }

    /* compiled from: MediaSource.java */
    /* loaded from: classes.dex */
    public interface c {
        void a(i iVar, androidx.media3.common.t tVar);
    }

    void a(Handler handler, j jVar);

    void b(c cVar);

    h c(b bVar, x2.b bVar2, long j10);

    void d(j jVar);

    void e(c cVar);

    void f(c cVar);

    androidx.media3.common.k g();

    void h();

    default boolean i() {
        return true;
    }

    default androidx.media3.common.t j() {
        return null;
    }

    void l(Handler handler, androidx.media3.exoplayer.drm.b bVar);

    void m(androidx.media3.exoplayer.drm.b bVar);

    void n(h hVar);

    void o(c cVar, e2.i iVar, i0 i0Var);
}
