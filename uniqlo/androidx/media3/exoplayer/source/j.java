package androidx.media3.exoplayer.source;

import android.os.Handler;
import androidx.media3.exoplayer.source.i;
import androidx.media3.exoplayer.source.j;
import d2.y;
import h2.t0;
import h2.w0;
import h2.y0;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: MediaSourceEventListener.java */
/* loaded from: classes.dex */
public interface j {

    /* compiled from: MediaSourceEventListener.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f5058a;

        /* renamed from: b, reason: collision with root package name */
        public final i.b f5059b;

        /* renamed from: c, reason: collision with root package name */
        public final CopyOnWriteArrayList<C0051a> f5060c;

        /* renamed from: d, reason: collision with root package name */
        public final long f5061d;

        /* compiled from: MediaSourceEventListener.java */
        /* renamed from: androidx.media3.exoplayer.source.j$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0051a {

            /* renamed from: a, reason: collision with root package name */
            public final Handler f5062a;

            /* renamed from: b, reason: collision with root package name */
            public final j f5063b;

            public C0051a(Handler handler, j jVar) {
                this.f5062a = handler;
                this.f5063b = jVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        public final long a(long j10) {
            long U = y.U(j10);
            if (U == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.f5061d + U;
        }

        public final void b(int i10, androidx.media3.common.i iVar, int i11, Object obj, long j10) {
            c(new t2.k(1, i10, iVar, i11, obj, a(j10), -9223372036854775807L));
        }

        public final void c(t2.k kVar) {
            Iterator<C0051a> it = this.f5060c.iterator();
            while (it.hasNext()) {
                C0051a next = it.next();
                y.O(next.f5062a, new t0(1, this, next.f5063b, kVar));
            }
        }

        public final void d(t2.j jVar, int i10) {
            e(jVar, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public final void e(t2.j jVar, int i10, int i11, androidx.media3.common.i iVar, int i12, Object obj, long j10, long j11) {
            f(jVar, new t2.k(i10, i11, iVar, i12, obj, a(j10), a(j11)));
        }

        public final void f(t2.j jVar, t2.k kVar) {
            Iterator<C0051a> it = this.f5060c.iterator();
            while (it.hasNext()) {
                C0051a next = it.next();
                y.O(next.f5062a, new y0(this, next.f5063b, jVar, kVar, 1));
            }
        }

        public final void g(t2.j jVar, int i10) {
            h(jVar, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public final void h(t2.j jVar, int i10, int i11, androidx.media3.common.i iVar, int i12, Object obj, long j10, long j11) {
            i(jVar, new t2.k(i10, i11, iVar, i12, obj, a(j10), a(j11)));
        }

        public final void i(final t2.j jVar, final t2.k kVar) {
            Iterator<C0051a> it = this.f5060c.iterator();
            while (it.hasNext()) {
                C0051a next = it.next();
                final j jVar2 = next.f5063b;
                y.O(next.f5062a, new Runnable() { // from class: t2.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        j.a aVar = j.a.this;
                        jVar2.m0(aVar.f5058a, aVar.f5059b, jVar, kVar);
                    }
                });
            }
        }

        public final void j(t2.j jVar, int i10, int i11, androidx.media3.common.i iVar, int i12, Object obj, long j10, long j11, IOException iOException, boolean z10) {
            l(jVar, new t2.k(i10, i11, iVar, i12, obj, a(j10), a(j11)), iOException, z10);
        }

        public final void k(t2.j jVar, int i10, IOException iOException, boolean z10) {
            j(jVar, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z10);
        }

        public final void l(final t2.j jVar, final t2.k kVar, final IOException iOException, final boolean z10) {
            Iterator<C0051a> it = this.f5060c.iterator();
            while (it.hasNext()) {
                C0051a next = it.next();
                final j jVar2 = next.f5063b;
                y.O(next.f5062a, new Runnable() { // from class: t2.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.media3.exoplayer.source.j jVar3 = jVar2;
                        j jVar4 = jVar;
                        k kVar2 = kVar;
                        IOException iOException2 = iOException;
                        boolean z11 = z10;
                        j.a aVar = j.a.this;
                        jVar3.X(aVar.f5058a, aVar.f5059b, jVar4, kVar2, iOException2, z11);
                    }
                });
            }
        }

        public final void m(t2.j jVar, int i10) {
            n(jVar, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public final void n(t2.j jVar, int i10, int i11, androidx.media3.common.i iVar, int i12, Object obj, long j10, long j11) {
            o(jVar, new t2.k(i10, i11, iVar, i12, obj, a(j10), a(j11)));
        }

        public final void o(t2.j jVar, t2.k kVar) {
            Iterator<C0051a> it = this.f5060c.iterator();
            while (it.hasNext()) {
                C0051a next = it.next();
                y.O(next.f5062a, new t2.m(this, next.f5063b, jVar, kVar, 0));
            }
        }

        public final void p(t2.k kVar) {
            i.b bVar = this.f5059b;
            bVar.getClass();
            Iterator<C0051a> it = this.f5060c.iterator();
            while (it.hasNext()) {
                C0051a next = it.next();
                y.O(next.f5062a, new w0(this, next.f5063b, bVar, kVar, 1));
            }
        }

        public a(CopyOnWriteArrayList<C0051a> copyOnWriteArrayList, int i10, i.b bVar, long j10) {
            this.f5060c = copyOnWriteArrayList;
            this.f5058a = i10;
            this.f5059b = bVar;
            this.f5061d = j10;
        }
    }

    default void Q(int i10, i.b bVar, t2.k kVar) {
    }

    default void V(int i10, i.b bVar, t2.k kVar) {
    }

    default void N(int i10, i.b bVar, t2.j jVar, t2.k kVar) {
    }

    default void f0(int i10, i.b bVar, t2.j jVar, t2.k kVar) {
    }

    default void m0(int i10, i.b bVar, t2.j jVar, t2.k kVar) {
    }

    default void X(int i10, i.b bVar, t2.j jVar, t2.k kVar, IOException iOException, boolean z10) {
    }
}
