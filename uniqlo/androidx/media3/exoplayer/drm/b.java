package androidx.media3.exoplayer.drm;

import android.os.Handler;
import androidx.media3.exoplayer.source.i;
import d2.y;
import h2.x0;
import i.q;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: DrmSessionEventListener.java */
/* loaded from: classes.dex */
public interface b {

    /* compiled from: DrmSessionEventListener.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f4653a;

        /* renamed from: b, reason: collision with root package name */
        public final i.b f4654b;

        /* renamed from: c, reason: collision with root package name */
        public final CopyOnWriteArrayList<C0044a> f4655c;

        /* compiled from: DrmSessionEventListener.java */
        /* renamed from: androidx.media3.exoplayer.drm.b$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0044a {

            /* renamed from: a, reason: collision with root package name */
            public final Handler f4656a;

            /* renamed from: b, reason: collision with root package name */
            public final b f4657b;

            public C0044a(Handler handler, b bVar) {
                this.f4656a = handler;
                this.f4657b = bVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        public final void a() {
            Iterator<C0044a> it = this.f4655c.iterator();
            while (it.hasNext()) {
                C0044a next = it.next();
                y.O(next.f4656a, new q(5, this, next.f4657b));
            }
        }

        public final void b() {
            Iterator<C0044a> it = this.f4655c.iterator();
            while (it.hasNext()) {
                C0044a next = it.next();
                y.O(next.f4656a, new l0.g(2, this, next.f4657b));
            }
        }

        public final void c() {
            Iterator<C0044a> it = this.f4655c.iterator();
            while (it.hasNext()) {
                C0044a next = it.next();
                y.O(next.f4656a, new m2.a(1, this, next.f4657b));
            }
        }

        public final void d(int i10) {
            Iterator<C0044a> it = this.f4655c.iterator();
            while (it.hasNext()) {
                C0044a next = it.next();
                y.O(next.f4656a, new x0(this, i10, 1, next.f4657b));
            }
        }

        public final void e(Exception exc) {
            Iterator<C0044a> it = this.f4655c.iterator();
            while (it.hasNext()) {
                C0044a next = it.next();
                y.O(next.f4656a, new m2.b(0, this, next.f4657b, exc));
            }
        }

        public final void f() {
            Iterator<C0044a> it = this.f4655c.iterator();
            while (it.hasNext()) {
                C0044a next = it.next();
                y.O(next.f4656a, new s1.a(5, this, next.f4657b));
            }
        }

        public a(CopyOnWriteArrayList<C0044a> copyOnWriteArrayList, int i10, i.b bVar) {
            this.f4655c = copyOnWriteArrayList;
            this.f4653a = i10;
            this.f4654b = bVar;
        }
    }

    default void G(int i10, i.b bVar) {
    }

    default void S(int i10, i.b bVar) {
    }

    default void h0(int i10, i.b bVar) {
    }

    default void n0(int i10, i.b bVar) {
    }

    default void j0(int i10, i.b bVar, int i11) {
    }

    default void o0(int i10, i.b bVar, Exception exc) {
    }
}
