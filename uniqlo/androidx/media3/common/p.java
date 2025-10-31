package androidx.media3.common;

import android.os.Looper;
import android.util.SparseBooleanArray;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.common.h;
import androidx.media3.exoplayer.ExoPlaybackException;
import java.util.Arrays;
import java.util.List;

/* compiled from: Player.java */
/* loaded from: classes.dex */
public interface p {

    /* compiled from: Player.java */
    /* loaded from: classes.dex */
    public static final class a implements androidx.media3.common.d {

        /* renamed from: a, reason: collision with root package name */
        public final h f4183a;

        /* compiled from: Player.java */
        /* renamed from: androidx.media3.common.p$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0038a {

            /* renamed from: a, reason: collision with root package name */
            public final h.a f4184a = new h.a();

            public final void a(int i10, boolean z10) {
                h.a aVar = this.f4184a;
                if (z10) {
                    aVar.a(i10);
                } else {
                    aVar.getClass();
                }
            }
        }

        static {
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            ac.g.i(!false);
            new h(sparseBooleanArray);
            d2.y.G(0);
        }

        public a(h hVar) {
            this.f4183a = hVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            return this.f4183a.equals(((a) obj).f4183a);
        }

        public final int hashCode() {
            return this.f4183a.hashCode();
        }
    }

    /* compiled from: Player.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final h f4185a;

        public b(h hVar) {
            this.f4185a = hVar;
        }

        public final boolean a(int... iArr) {
            h hVar = this.f4185a;
            hVar.getClass();
            for (int i10 : iArr) {
                if (hVar.f3937a.get(i10)) {
                    return true;
                }
            }
            return false;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            return this.f4185a.equals(((b) obj).f4185a);
        }

        public final int hashCode() {
            return this.f4185a.hashCode();
        }
    }

    /* compiled from: Player.java */
    /* loaded from: classes.dex */
    public static final class d implements androidx.media3.common.d {

        /* renamed from: a, reason: collision with root package name */
        public final Object f4186a;

        /* renamed from: b, reason: collision with root package name */
        public final int f4187b;

        /* renamed from: c, reason: collision with root package name */
        public final k f4188c;

        /* renamed from: d, reason: collision with root package name */
        public final Object f4189d;

        /* renamed from: e, reason: collision with root package name */
        public final int f4190e;

        /* renamed from: f, reason: collision with root package name */
        public final long f4191f;

        /* renamed from: i, reason: collision with root package name */
        public final long f4192i;

        /* renamed from: p, reason: collision with root package name */
        public final int f4193p;

        /* renamed from: q, reason: collision with root package name */
        public final int f4194q;

        static {
            d2.y.G(0);
            d2.y.G(1);
            d2.y.G(2);
            d2.y.G(3);
            d2.y.G(4);
            d2.y.G(5);
            d2.y.G(6);
        }

        public d(Object obj, int i10, k kVar, Object obj2, int i11, long j10, long j11, int i12, int i13) {
            this.f4186a = obj;
            this.f4187b = i10;
            this.f4188c = kVar;
            this.f4189d = obj2;
            this.f4190e = i11;
            this.f4191f = j10;
            this.f4192i = j11;
            this.f4193p = i12;
            this.f4194q = i13;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f4187b == dVar.f4187b && this.f4190e == dVar.f4190e && this.f4191f == dVar.f4191f && this.f4192i == dVar.f4192i && this.f4193p == dVar.f4193p && this.f4194q == dVar.f4194q && a7.g.I(this.f4186a, dVar.f4186a) && a7.g.I(this.f4189d, dVar.f4189d) && a7.g.I(this.f4188c, dVar.f4188c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.f4186a, Integer.valueOf(this.f4187b), this.f4188c, this.f4189d, Integer.valueOf(this.f4190e), Long.valueOf(this.f4191f), Long.valueOf(this.f4192i), Integer.valueOf(this.f4193p), Integer.valueOf(this.f4194q)});
        }
    }

    x A();

    boolean B();

    boolean C();

    c2.b D();

    void E(c cVar);

    int F();

    int G();

    boolean H(int i10);

    void I(int i10);

    void J(w wVar);

    void K(SurfaceView surfaceView);

    boolean L();

    void M(c cVar);

    int N();

    int O();

    t P();

    Looper Q();

    boolean R();

    w S();

    long T();

    void U();

    void V();

    void W(TextureView textureView);

    void X();

    l Y();

    long Z();

    void a(o oVar);

    long a0();

    void b();

    boolean b0();

    o d();

    void e();

    void f();

    boolean g();

    long h();

    void i(int i10, long j10);

    boolean j();

    void k(boolean z10);

    long l();

    int m();

    void n(TextureView textureView);

    y o();

    void p();

    boolean q();

    int r();

    void s(SurfaceView surfaceView);

    void t(long j10);

    void u();

    ExoPlaybackException v();

    long w();

    long x();

    boolean y();

    int z();

    /* compiled from: Player.java */
    /* loaded from: classes.dex */
    public interface c {
        @Deprecated
        default void B() {
        }

        @Deprecated
        default void R() {
        }

        default void W() {
        }

        @Deprecated
        default void d0() {
        }

        default void A(boolean z10) {
        }

        default void C(ExoPlaybackException exoPlaybackException) {
        }

        default void E(float f10) {
        }

        default void F(int i10) {
        }

        default void I(boolean z10) {
        }

        default void J(o oVar) {
        }

        default void L(ExoPlaybackException exoPlaybackException) {
        }

        default void O(int i10) {
        }

        default void P(l lVar) {
        }

        default void T(w wVar) {
        }

        default void U(int i10) {
        }

        default void Y(x xVar) {
        }

        @Deprecated
        default void Z(List<c2.a> list) {
        }

        default void a0(f fVar) {
        }

        default void b(y yVar) {
        }

        default void k(m mVar) {
        }

        default void l(boolean z10) {
        }

        default void l0(a aVar) {
        }

        default void p0(boolean z10) {
        }

        default void u(c2.b bVar) {
        }

        default void x(int i10) {
        }

        default void z(b bVar) {
        }

        default void D(int i10, boolean z10) {
        }

        default void M(int i10, boolean z10) {
        }

        default void b0(k kVar, int i10) {
        }

        @Deprecated
        default void c0(int i10, boolean z10) {
        }

        default void k0(int i10, int i11) {
        }

        default void y(int i10, d dVar, d dVar2) {
        }
    }
}
