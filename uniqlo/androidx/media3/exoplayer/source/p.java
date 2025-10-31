package androidx.media3.exoplayer.source;

import android.util.SparseArray;
import androidx.media3.common.i;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.b;
import androidx.media3.exoplayer.drm.c;
import androidx.media3.exoplayer.source.o;
import b3.f0;
import com.facebook.stetho.websocket.CloseCodes;
import d2.y;
import h2.j0;
import java.io.EOFException;

/* compiled from: SampleQueue.java */
/* loaded from: classes.dex */
public class p implements f0 {
    public androidx.media3.common.i A;
    public androidx.media3.common.i B;
    public int C;
    public boolean D;
    public boolean E;
    public long F;
    public boolean G;

    /* renamed from: a, reason: collision with root package name */
    public final o f5144a;

    /* renamed from: d, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.c f5147d;

    /* renamed from: e, reason: collision with root package name */
    public final b.a f5148e;

    /* renamed from: f, reason: collision with root package name */
    public c f5149f;

    /* renamed from: g, reason: collision with root package name */
    public androidx.media3.common.i f5150g;
    public DrmSession h;

    /* renamed from: p, reason: collision with root package name */
    public int f5158p;

    /* renamed from: q, reason: collision with root package name */
    public int f5159q;

    /* renamed from: r, reason: collision with root package name */
    public int f5160r;

    /* renamed from: s, reason: collision with root package name */
    public int f5161s;

    /* renamed from: w, reason: collision with root package name */
    public boolean f5164w;

    /* renamed from: z, reason: collision with root package name */
    public boolean f5167z;

    /* renamed from: b, reason: collision with root package name */
    public final a f5145b = new a();

    /* renamed from: i, reason: collision with root package name */
    public int f5151i = CloseCodes.NORMAL_CLOSURE;

    /* renamed from: j, reason: collision with root package name */
    public int[] f5152j = new int[CloseCodes.NORMAL_CLOSURE];

    /* renamed from: k, reason: collision with root package name */
    public long[] f5153k = new long[CloseCodes.NORMAL_CLOSURE];

    /* renamed from: n, reason: collision with root package name */
    public long[] f5156n = new long[CloseCodes.NORMAL_CLOSURE];

    /* renamed from: m, reason: collision with root package name */
    public int[] f5155m = new int[CloseCodes.NORMAL_CLOSURE];

    /* renamed from: l, reason: collision with root package name */
    public int[] f5154l = new int[CloseCodes.NORMAL_CLOSURE];

    /* renamed from: o, reason: collision with root package name */
    public f0.a[] f5157o = new f0.a[CloseCodes.NORMAL_CLOSURE];

    /* renamed from: c, reason: collision with root package name */
    public final t2.r<b> f5146c = new t2.r<>(new a2.j(8));

    /* renamed from: t, reason: collision with root package name */
    public long f5162t = Long.MIN_VALUE;
    public long u = Long.MIN_VALUE;

    /* renamed from: v, reason: collision with root package name */
    public long f5163v = Long.MIN_VALUE;

    /* renamed from: y, reason: collision with root package name */
    public boolean f5166y = true;

    /* renamed from: x, reason: collision with root package name */
    public boolean f5165x = true;

    /* compiled from: SampleQueue.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public int f5168a;

        /* renamed from: b, reason: collision with root package name */
        public long f5169b;

        /* renamed from: c, reason: collision with root package name */
        public f0.a f5170c;
    }

    /* compiled from: SampleQueue.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final androidx.media3.common.i f5171a;

        /* renamed from: b, reason: collision with root package name */
        public final c.b f5172b;

        public b(androidx.media3.common.i iVar, c.b bVar) {
            this.f5171a = iVar;
            this.f5172b = bVar;
        }
    }

    /* compiled from: SampleQueue.java */
    /* loaded from: classes.dex */
    public interface c {
        void b();
    }

    public p(x2.b bVar, androidx.media3.exoplayer.drm.c cVar, b.a aVar) {
        this.f5147d = cVar;
        this.f5148e = aVar;
        this.f5144a = new o(bVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x0132, code lost:
    
        if (r16.f5146c.f31460b.valueAt(r0.size() - 1).f5171a.equals(r16.B) == false) goto L86;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // b3.f0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(long j10, int i10, int i11, int i12, f0.a aVar) {
        boolean z10;
        int i13;
        boolean z11;
        boolean z12;
        c.b bVar;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        if (this.f5167z) {
            androidx.media3.common.i iVar = this.A;
            ac.g.j(iVar);
            c(iVar);
        }
        int i14 = i10 & 1;
        if (i14 != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f5165x) {
            if (!z10) {
                return;
            } else {
                this.f5165x = false;
            }
        }
        long j11 = j10 + this.F;
        if (this.D) {
            if (j11 < this.f5162t) {
                return;
            }
            if (i14 == 0) {
                if (!this.E) {
                    d2.k.f("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.B);
                    this.E = true;
                }
                i13 = i10 | 1;
                if (this.G) {
                    if (z10) {
                        synchronized (this) {
                            if (this.f5158p == 0) {
                                if (j11 > this.u) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                            } else {
                                synchronized (this) {
                                    long max = Math.max(this.u, n(this.f5161s));
                                    if (max >= j11) {
                                        z16 = false;
                                    } else {
                                        int i15 = this.f5158p;
                                        int o10 = o(i15 - 1);
                                        while (i15 > this.f5161s && this.f5156n[o10] >= j11) {
                                            i15--;
                                            o10--;
                                            if (o10 == -1) {
                                                o10 = this.f5151i - 1;
                                            }
                                        }
                                        j(this.f5159q + i15);
                                        z16 = true;
                                    }
                                }
                            }
                        }
                        if (z16) {
                            this.G = false;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                long j12 = (this.f5144a.f5139g - i11) - i12;
                synchronized (this) {
                    int i16 = this.f5158p;
                    if (i16 > 0) {
                        if (this.f5153k[o(i16 - 1)] + this.f5154l[r5] <= j12) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        ac.g.c(z15);
                    }
                    if ((536870912 & i13) != 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    this.f5164w = z11;
                    this.f5163v = Math.max(this.f5163v, j11);
                    int o11 = o(this.f5158p);
                    this.f5156n[o11] = j11;
                    this.f5153k[o11] = j12;
                    this.f5154l[o11] = i11;
                    this.f5155m[o11] = i13;
                    this.f5157o[o11] = aVar;
                    this.f5152j[o11] = this.C;
                    if (this.f5146c.f31460b.size() == 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (!z12) {
                    }
                    androidx.media3.exoplayer.drm.c cVar = this.f5147d;
                    if (cVar != null) {
                        bVar = cVar.f(this.f5148e, this.B);
                    } else {
                        bVar = c.b.f4659g;
                    }
                    t2.r<b> rVar = this.f5146c;
                    int i17 = this.f5159q + this.f5158p;
                    androidx.media3.common.i iVar2 = this.B;
                    iVar2.getClass();
                    b bVar2 = new b(iVar2, bVar);
                    int i18 = rVar.f31459a;
                    SparseArray<b> sparseArray = rVar.f31460b;
                    if (i18 == -1) {
                        if (sparseArray.size() == 0) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        ac.g.i(z14);
                        rVar.f31459a = 0;
                    }
                    if (sparseArray.size() > 0) {
                        int keyAt = sparseArray.keyAt(sparseArray.size() - 1);
                        if (i17 >= keyAt) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        ac.g.c(z13);
                        if (keyAt == i17) {
                            rVar.f31461c.accept(sparseArray.valueAt(sparseArray.size() - 1));
                        }
                    }
                    sparseArray.append(i17, bVar2);
                    int i19 = this.f5158p + 1;
                    this.f5158p = i19;
                    int i20 = this.f5151i;
                    if (i19 == i20) {
                        int i21 = i20 + CloseCodes.NORMAL_CLOSURE;
                        int[] iArr = new int[i21];
                        long[] jArr = new long[i21];
                        long[] jArr2 = new long[i21];
                        int[] iArr2 = new int[i21];
                        int[] iArr3 = new int[i21];
                        f0.a[] aVarArr = new f0.a[i21];
                        int i22 = this.f5160r;
                        int i23 = i20 - i22;
                        System.arraycopy(this.f5153k, i22, jArr, 0, i23);
                        System.arraycopy(this.f5156n, this.f5160r, jArr2, 0, i23);
                        System.arraycopy(this.f5155m, this.f5160r, iArr2, 0, i23);
                        System.arraycopy(this.f5154l, this.f5160r, iArr3, 0, i23);
                        System.arraycopy(this.f5157o, this.f5160r, aVarArr, 0, i23);
                        System.arraycopy(this.f5152j, this.f5160r, iArr, 0, i23);
                        int i24 = this.f5160r;
                        System.arraycopy(this.f5153k, 0, jArr, i23, i24);
                        System.arraycopy(this.f5156n, 0, jArr2, i23, i24);
                        System.arraycopy(this.f5155m, 0, iArr2, i23, i24);
                        System.arraycopy(this.f5154l, 0, iArr3, i23, i24);
                        System.arraycopy(this.f5157o, 0, aVarArr, i23, i24);
                        System.arraycopy(this.f5152j, 0, iArr, i23, i24);
                        this.f5153k = jArr;
                        this.f5156n = jArr2;
                        this.f5155m = iArr2;
                        this.f5154l = iArr3;
                        this.f5157o = aVarArr;
                        this.f5152j = iArr;
                        this.f5160r = 0;
                        this.f5151i = i21;
                    }
                }
                return;
            }
        }
        i13 = i10;
        if (this.G) {
        }
        long j122 = (this.f5144a.f5139g - i11) - i12;
        synchronized (this) {
        }
    }

    @Override // b3.f0
    public final void c(androidx.media3.common.i iVar) {
        boolean z10;
        androidx.media3.common.i m4 = m(iVar);
        boolean z11 = false;
        this.f5167z = false;
        this.A = iVar;
        synchronized (this) {
            this.f5166y = false;
            if (!y.a(m4, this.B)) {
                if (this.f5146c.f31460b.size() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    if (this.f5146c.f31460b.valueAt(r5.size() - 1).f5171a.equals(m4)) {
                        this.B = this.f5146c.f31460b.valueAt(r5.size() - 1).f5171a;
                        androidx.media3.common.i iVar2 = this.B;
                        this.D = a2.n.a(iVar2.f3973t, iVar2.f3970q);
                        this.E = false;
                        z11 = true;
                    }
                }
                this.B = m4;
                androidx.media3.common.i iVar22 = this.B;
                this.D = a2.n.a(iVar22.f3973t, iVar22.f3970q);
                this.E = false;
                z11 = true;
            }
        }
        c cVar = this.f5149f;
        if (cVar != null && z11) {
            cVar.b();
        }
    }

    @Override // b3.f0
    public final void d(int i10, d2.q qVar) {
        while (true) {
            o oVar = this.f5144a;
            if (i10 > 0) {
                int c10 = oVar.c(i10);
                o.a aVar = oVar.f5138f;
                x2.a aVar2 = aVar.f5142c;
                qVar.d(aVar2.f35065a, ((int) (oVar.f5139g - aVar.f5140a)) + aVar2.f35066b, c10);
                i10 -= c10;
                long j10 = oVar.f5139g + c10;
                oVar.f5139g = j10;
                o.a aVar3 = oVar.f5138f;
                if (j10 == aVar3.f5141b) {
                    oVar.f5138f = aVar3.f5143d;
                }
            } else {
                oVar.getClass();
                return;
            }
        }
    }

    @Override // b3.f0
    public final int f(a2.h hVar, int i10, boolean z10) {
        o oVar = this.f5144a;
        int c10 = oVar.c(i10);
        o.a aVar = oVar.f5138f;
        x2.a aVar2 = aVar.f5142c;
        int read = hVar.read(aVar2.f35065a, ((int) (oVar.f5139g - aVar.f5140a)) + aVar2.f35066b, c10);
        if (read == -1) {
            if (z10) {
                return -1;
            }
            throw new EOFException();
        }
        long j10 = oVar.f5139g + read;
        oVar.f5139g = j10;
        o.a aVar3 = oVar.f5138f;
        if (j10 == aVar3.f5141b) {
            oVar.f5138f = aVar3.f5143d;
            return read;
        }
        return read;
    }

    public final long g(int i10) {
        this.u = Math.max(this.u, n(i10));
        this.f5158p -= i10;
        int i11 = this.f5159q + i10;
        this.f5159q = i11;
        int i12 = this.f5160r + i10;
        this.f5160r = i12;
        int i13 = this.f5151i;
        if (i12 >= i13) {
            this.f5160r = i12 - i13;
        }
        int i14 = this.f5161s - i10;
        this.f5161s = i14;
        int i15 = 0;
        if (i14 < 0) {
            this.f5161s = 0;
        }
        while (true) {
            t2.r<b> rVar = this.f5146c;
            SparseArray<b> sparseArray = rVar.f31460b;
            if (i15 >= sparseArray.size() - 1) {
                break;
            }
            int i16 = i15 + 1;
            if (i11 < sparseArray.keyAt(i16)) {
                break;
            }
            rVar.f31461c.accept(sparseArray.valueAt(i15));
            sparseArray.removeAt(i15);
            int i17 = rVar.f31459a;
            if (i17 > 0) {
                rVar.f31459a = i17 - 1;
            }
            i15 = i16;
        }
        if (this.f5158p == 0) {
            int i18 = this.f5160r;
            if (i18 == 0) {
                i18 = this.f5151i;
            }
            return this.f5153k[i18 - 1] + this.f5154l[r7];
        }
        return this.f5153k[this.f5160r];
    }

    public final void h(long j10, boolean z10, boolean z11) {
        long j11;
        int i10;
        o oVar = this.f5144a;
        synchronized (this) {
            int i11 = this.f5158p;
            if (i11 != 0) {
                long[] jArr = this.f5156n;
                int i12 = this.f5160r;
                if (j10 >= jArr[i12]) {
                    if (z11 && (i10 = this.f5161s) != i11) {
                        i11 = i10 + 1;
                    }
                    int l10 = l(i12, i11, j10, z10);
                    if (l10 != -1) {
                        j11 = g(l10);
                    } else {
                        j11 = -1;
                    }
                }
            }
            j11 = -1;
        }
        oVar.b(j11);
    }

    public final void i() {
        long g4;
        o oVar = this.f5144a;
        synchronized (this) {
            int i10 = this.f5158p;
            if (i10 == 0) {
                g4 = -1;
            } else {
                g4 = g(i10);
            }
        }
        oVar.b(g4);
    }

    public final long j(int i10) {
        boolean z10;
        int i11 = this.f5159q;
        int i12 = this.f5158p;
        int i13 = (i11 + i12) - i10;
        boolean z11 = false;
        if (i13 >= 0 && i13 <= i12 - this.f5161s) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.c(z10);
        int i14 = this.f5158p - i13;
        this.f5158p = i14;
        this.f5163v = Math.max(this.u, n(i14));
        if (i13 == 0 && this.f5164w) {
            z11 = true;
        }
        this.f5164w = z11;
        t2.r<b> rVar = this.f5146c;
        SparseArray<b> sparseArray = rVar.f31460b;
        int i15 = -1;
        for (int size = sparseArray.size() - 1; size >= 0 && i10 < sparseArray.keyAt(size); size--) {
            rVar.f31461c.accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        if (sparseArray.size() > 0) {
            i15 = Math.min(rVar.f31459a, sparseArray.size() - 1);
        }
        rVar.f31459a = i15;
        int i16 = this.f5158p;
        if (i16 != 0) {
            return this.f5153k[o(i16 - 1)] + this.f5154l[r9];
        }
        return 0L;
    }

    public final void k(int i10) {
        boolean z10;
        long j10 = j(i10);
        o oVar = this.f5144a;
        if (j10 <= oVar.f5139g) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.c(z10);
        oVar.f5139g = j10;
        int i11 = oVar.f5134b;
        if (j10 != 0) {
            o.a aVar = oVar.f5136d;
            if (j10 != aVar.f5140a) {
                while (oVar.f5139g > aVar.f5141b) {
                    aVar = aVar.f5143d;
                }
                o.a aVar2 = aVar.f5143d;
                aVar2.getClass();
                oVar.a(aVar2);
                o.a aVar3 = new o.a(i11, aVar.f5141b);
                aVar.f5143d = aVar3;
                if (oVar.f5139g == aVar.f5141b) {
                    aVar = aVar3;
                }
                oVar.f5138f = aVar;
                if (oVar.f5137e == aVar2) {
                    oVar.f5137e = aVar3;
                    return;
                }
                return;
            }
        }
        oVar.a(oVar.f5136d);
        o.a aVar4 = new o.a(i11, oVar.f5139g);
        oVar.f5136d = aVar4;
        oVar.f5137e = aVar4;
        oVar.f5138f = aVar4;
    }

    public final int l(int i10, int i11, long j10, boolean z10) {
        int i12 = -1;
        for (int i13 = 0; i13 < i11; i13++) {
            long j11 = this.f5156n[i10];
            if (j11 <= j10) {
                if (!z10 || (this.f5155m[i10] & 1) != 0) {
                    if (j11 == j10) {
                        return i13;
                    }
                    i12 = i13;
                }
                i10++;
                if (i10 == this.f5151i) {
                    i10 = 0;
                }
            } else {
                return i12;
            }
        }
        return i12;
    }

    public androidx.media3.common.i m(androidx.media3.common.i iVar) {
        if (this.F != 0 && iVar.f3976x != Long.MAX_VALUE) {
            i.a a10 = iVar.a();
            a10.f3992o = iVar.f3976x + this.F;
            return a10.a();
        }
        return iVar;
    }

    public final long n(int i10) {
        long j10 = Long.MIN_VALUE;
        if (i10 == 0) {
            return Long.MIN_VALUE;
        }
        int o10 = o(i10 - 1);
        for (int i11 = 0; i11 < i10; i11++) {
            j10 = Math.max(j10, this.f5156n[o10]);
            if ((this.f5155m[o10] & 1) != 0) {
                break;
            }
            o10--;
            if (o10 == -1) {
                o10 = this.f5151i - 1;
            }
        }
        return j10;
    }

    public final int o(int i10) {
        int i11 = this.f5160r + i10;
        int i12 = this.f5151i;
        if (i11 >= i12) {
            return i11 - i12;
        }
        return i11;
    }

    public final synchronized int p(long j10, boolean z10) {
        boolean z11;
        int o10 = o(this.f5161s);
        int i10 = this.f5161s;
        int i11 = this.f5158p;
        if (i10 != i11) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 && j10 >= this.f5156n[o10]) {
            if (j10 > this.f5163v && z10) {
                return i11 - i10;
            }
            int l10 = l(o10, i11 - i10, j10, true);
            if (l10 == -1) {
                return 0;
            }
            return l10;
        }
        return 0;
    }

    public final synchronized androidx.media3.common.i q() {
        androidx.media3.common.i iVar;
        if (this.f5166y) {
            iVar = null;
        } else {
            iVar = this.B;
        }
        return iVar;
    }

    public final synchronized boolean r(boolean z10) {
        boolean z11;
        androidx.media3.common.i iVar;
        int i10 = this.f5161s;
        boolean z12 = true;
        if (i10 != this.f5158p) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            if (!z10 && !this.f5164w && ((iVar = this.B) == null || iVar == this.f5150g)) {
                z12 = false;
            }
            return z12;
        }
        if (this.f5146c.a(this.f5159q + i10).f5171a != this.f5150g) {
            return true;
        }
        return s(o(this.f5161s));
    }

    public final boolean s(int i10) {
        DrmSession drmSession = this.h;
        if (drmSession != null && drmSession.getState() != 4 && ((this.f5155m[i10] & 1073741824) != 0 || !this.h.c())) {
            return false;
        }
        return true;
    }

    public final void t() {
        DrmSession drmSession = this.h;
        if (drmSession != null && drmSession.getState() == 1) {
            DrmSession.DrmSessionException g4 = this.h.g();
            g4.getClass();
            throw g4;
        }
    }

    public final void u(androidx.media3.common.i iVar, j0 j0Var) {
        boolean z10;
        androidx.media3.common.g gVar;
        androidx.media3.common.i iVar2;
        androidx.media3.common.i iVar3 = this.f5150g;
        if (iVar3 == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            gVar = null;
        } else {
            gVar = iVar3.f3975w;
        }
        this.f5150g = iVar;
        androidx.media3.common.g gVar2 = iVar.f3975w;
        androidx.media3.exoplayer.drm.c cVar = this.f5147d;
        if (cVar != null) {
            iVar2 = iVar.b(cVar.d(iVar));
        } else {
            iVar2 = iVar;
        }
        j0Var.f15337c = iVar2;
        j0Var.f15336b = this.h;
        if (cVar == null) {
            return;
        }
        if (!z10 && y.a(gVar, gVar2)) {
            return;
        }
        DrmSession drmSession = this.h;
        b.a aVar = this.f5148e;
        DrmSession c10 = cVar.c(aVar, iVar);
        this.h = c10;
        j0Var.f15336b = c10;
        if (drmSession != null) {
            drmSession.d(aVar);
        }
    }

    public final int v(j0 j0Var, DecoderInputBuffer decoderInputBuffer, int i10, boolean z10) {
        boolean z11;
        boolean z12;
        int i11;
        boolean z13 = false;
        if ((i10 & 2) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        a aVar = this.f5145b;
        synchronized (this) {
            decoderInputBuffer.f4391d = false;
            int i12 = this.f5161s;
            if (i12 != this.f5158p) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (!z12) {
                if (!z10 && !this.f5164w) {
                    androidx.media3.common.i iVar = this.B;
                    if (iVar != null && (z11 || iVar != this.f5150g)) {
                        u(iVar, j0Var);
                        i11 = -5;
                    } else {
                        i11 = -3;
                    }
                }
                decoderInputBuffer.f14546a = 4;
                i11 = -4;
            } else {
                androidx.media3.common.i iVar2 = this.f5146c.a(this.f5159q + i12).f5171a;
                if (!z11 && iVar2 == this.f5150g) {
                    int o10 = o(this.f5161s);
                    if (!s(o10)) {
                        decoderInputBuffer.f4391d = true;
                        i11 = -3;
                    } else {
                        decoderInputBuffer.f14546a = this.f5155m[o10];
                        if (this.f5161s == this.f5158p - 1 && (z10 || this.f5164w)) {
                            decoderInputBuffer.j(536870912);
                        }
                        long j10 = this.f5156n[o10];
                        decoderInputBuffer.f4392e = j10;
                        if (j10 < this.f5162t) {
                            decoderInputBuffer.j(Integer.MIN_VALUE);
                        }
                        aVar.f5168a = this.f5154l[o10];
                        aVar.f5169b = this.f5153k[o10];
                        aVar.f5170c = this.f5157o[o10];
                        i11 = -4;
                    }
                }
                u(iVar2, j0Var);
                i11 = -5;
            }
        }
        if (i11 == -4 && !decoderInputBuffer.l(4)) {
            if ((i10 & 1) != 0) {
                z13 = true;
            }
            if ((i10 & 4) == 0) {
                if (z13) {
                    o oVar = this.f5144a;
                    o.f(oVar.f5137e, decoderInputBuffer, this.f5145b, oVar.f5135c);
                } else {
                    o oVar2 = this.f5144a;
                    oVar2.f5137e = o.f(oVar2.f5137e, decoderInputBuffer, this.f5145b, oVar2.f5135c);
                }
            }
            if (!z13) {
                this.f5161s++;
            }
        }
        return i11;
    }

    public final void w(boolean z10) {
        boolean z11;
        t2.r<b> rVar;
        SparseArray<b> sparseArray;
        o oVar = this.f5144a;
        oVar.a(oVar.f5136d);
        o.a aVar = oVar.f5136d;
        int i10 = 0;
        if (aVar.f5142c == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        ac.g.i(z11);
        aVar.f5140a = 0L;
        aVar.f5141b = oVar.f5134b + 0;
        o.a aVar2 = oVar.f5136d;
        oVar.f5137e = aVar2;
        oVar.f5138f = aVar2;
        oVar.f5139g = 0L;
        ((x2.e) oVar.f5133a).a();
        this.f5158p = 0;
        this.f5159q = 0;
        this.f5160r = 0;
        this.f5161s = 0;
        this.f5165x = true;
        this.f5162t = Long.MIN_VALUE;
        this.u = Long.MIN_VALUE;
        this.f5163v = Long.MIN_VALUE;
        this.f5164w = false;
        while (true) {
            rVar = this.f5146c;
            sparseArray = rVar.f31460b;
            if (i10 >= sparseArray.size()) {
                break;
            }
            rVar.f31461c.accept(sparseArray.valueAt(i10));
            i10++;
        }
        rVar.f31459a = -1;
        sparseArray.clear();
        if (z10) {
            this.A = null;
            this.B = null;
            this.f5166y = true;
        }
    }

    public final synchronized boolean x(long j10, boolean z10) {
        boolean z11;
        synchronized (this) {
            this.f5161s = 0;
            o oVar = this.f5144a;
            oVar.f5137e = oVar.f5136d;
        }
        int o10 = o(0);
        int i10 = this.f5161s;
        int i11 = this.f5158p;
        if (i10 != i11) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 && j10 >= this.f5156n[o10] && (j10 <= this.f5163v || z10)) {
            int l10 = l(o10, i11 - i10, j10, true);
            if (l10 == -1) {
                return false;
            }
            this.f5162t = j10;
            this.f5161s += l10;
            return true;
        }
        return false;
    }

    public final synchronized void y(int i10) {
        boolean z10;
        if (i10 >= 0) {
            try {
                if (this.f5161s + i10 <= this.f5158p) {
                    z10 = true;
                    ac.g.c(z10);
                    this.f5161s += i10;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        z10 = false;
        ac.g.c(z10);
        this.f5161s += i10;
    }
}
