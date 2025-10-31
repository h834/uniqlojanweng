package i2;

import android.util.SparseArray;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.source.i;
import java.util.Arrays;

/* compiled from: AnalyticsListener.java */
/* loaded from: classes.dex */
public interface b {

    /* compiled from: AnalyticsListener.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final long f16760a;

        /* renamed from: b, reason: collision with root package name */
        public final androidx.media3.common.t f16761b;

        /* renamed from: c, reason: collision with root package name */
        public final int f16762c;

        /* renamed from: d, reason: collision with root package name */
        public final i.b f16763d;

        /* renamed from: e, reason: collision with root package name */
        public final long f16764e;

        /* renamed from: f, reason: collision with root package name */
        public final androidx.media3.common.t f16765f;

        /* renamed from: g, reason: collision with root package name */
        public final int f16766g;
        public final i.b h;

        /* renamed from: i, reason: collision with root package name */
        public final long f16767i;

        /* renamed from: j, reason: collision with root package name */
        public final long f16768j;

        public a(long j10, androidx.media3.common.t tVar, int i10, i.b bVar, long j11, androidx.media3.common.t tVar2, int i11, i.b bVar2, long j12, long j13) {
            this.f16760a = j10;
            this.f16761b = tVar;
            this.f16762c = i10;
            this.f16763d = bVar;
            this.f16764e = j11;
            this.f16765f = tVar2;
            this.f16766g = i11;
            this.h = bVar2;
            this.f16767i = j12;
            this.f16768j = j13;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f16760a == aVar.f16760a && this.f16762c == aVar.f16762c && this.f16764e == aVar.f16764e && this.f16766g == aVar.f16766g && this.f16767i == aVar.f16767i && this.f16768j == aVar.f16768j && a7.g.I(this.f16761b, aVar.f16761b) && a7.g.I(this.f16763d, aVar.f16763d) && a7.g.I(this.f16765f, aVar.f16765f) && a7.g.I(this.h, aVar.h)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{Long.valueOf(this.f16760a), this.f16761b, Integer.valueOf(this.f16762c), this.f16763d, Long.valueOf(this.f16764e), this.f16765f, Integer.valueOf(this.f16766g), this.h, Long.valueOf(this.f16767i), Long.valueOf(this.f16768j)});
        }
    }

    /* compiled from: AnalyticsListener.java */
    /* renamed from: i2.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0231b {

        /* renamed from: a, reason: collision with root package name */
        public final androidx.media3.common.h f16769a;

        /* renamed from: b, reason: collision with root package name */
        public final SparseArray<a> f16770b;

        public C0231b(androidx.media3.common.h hVar, SparseArray<a> sparseArray) {
            this.f16769a = hVar;
            SparseArray<a> sparseArray2 = new SparseArray<>(hVar.b());
            for (int i10 = 0; i10 < hVar.b(); i10++) {
                int a10 = hVar.a(i10);
                a aVar = sparseArray.get(a10);
                aVar.getClass();
                sparseArray2.append(a10, aVar);
            }
            this.f16770b = sparseArray2;
        }

        public final boolean a(int i10) {
            return this.f16769a.f3937a.get(i10);
        }
    }

    default void a(int i10) {
    }

    default void b(androidx.media3.common.y yVar) {
    }

    default void c(h2.f fVar) {
    }

    default void g(t2.k kVar) {
    }

    default void h(PlaybackException playbackException) {
    }

    default void d(a aVar, t2.k kVar) {
    }

    default void f(androidx.media3.common.p pVar, C0231b c0231b) {
    }

    default void e(a aVar, int i10, long j10) {
    }
}
