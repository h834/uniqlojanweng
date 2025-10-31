package androidx.media3.common;

import android.net.Uri;
import java.util.Arrays;

/* compiled from: AdPlaybackState.java */
/* loaded from: classes.dex */
public final class a implements d {

    /* renamed from: i, reason: collision with root package name */
    public static final a f3872i = new a(null, new C0036a[0], 0, -9223372036854775807L, 0);

    /* renamed from: p, reason: collision with root package name */
    public static final C0036a f3873p;

    /* renamed from: q, reason: collision with root package name */
    public static final String f3874q;

    /* renamed from: r, reason: collision with root package name */
    public static final String f3875r;

    /* renamed from: s, reason: collision with root package name */
    public static final String f3876s;

    /* renamed from: t, reason: collision with root package name */
    public static final String f3877t;
    public static final a2.b u;

    /* renamed from: a, reason: collision with root package name */
    public final Object f3878a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3879b;

    /* renamed from: c, reason: collision with root package name */
    public final long f3880c;

    /* renamed from: d, reason: collision with root package name */
    public final long f3881d;

    /* renamed from: e, reason: collision with root package name */
    public final int f3882e;

    /* renamed from: f, reason: collision with root package name */
    public final C0036a[] f3883f;

    /* compiled from: AdPlaybackState.java */
    /* renamed from: androidx.media3.common.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0036a implements d {

        /* renamed from: q, reason: collision with root package name */
        public static final String f3884q = d2.y.G(0);

        /* renamed from: r, reason: collision with root package name */
        public static final String f3885r = d2.y.G(1);

        /* renamed from: s, reason: collision with root package name */
        public static final String f3886s = d2.y.G(2);

        /* renamed from: t, reason: collision with root package name */
        public static final String f3887t = d2.y.G(3);
        public static final String u = d2.y.G(4);

        /* renamed from: v, reason: collision with root package name */
        public static final String f3888v = d2.y.G(5);

        /* renamed from: w, reason: collision with root package name */
        public static final String f3889w = d2.y.G(6);

        /* renamed from: x, reason: collision with root package name */
        public static final String f3890x = d2.y.G(7);

        /* renamed from: y, reason: collision with root package name */
        public static final a2.c f3891y = new a2.c(0);

        /* renamed from: a, reason: collision with root package name */
        public final long f3892a;

        /* renamed from: b, reason: collision with root package name */
        public final int f3893b;

        /* renamed from: c, reason: collision with root package name */
        public final int f3894c;

        /* renamed from: d, reason: collision with root package name */
        public final Uri[] f3895d;

        /* renamed from: e, reason: collision with root package name */
        public final int[] f3896e;

        /* renamed from: f, reason: collision with root package name */
        public final long[] f3897f;

        /* renamed from: i, reason: collision with root package name */
        public final long f3898i;

        /* renamed from: p, reason: collision with root package name */
        public final boolean f3899p;

        public C0036a(long j10, int i10, int i11, int[] iArr, Uri[] uriArr, long[] jArr, long j11, boolean z10) {
            boolean z11;
            if (iArr.length == uriArr.length) {
                z11 = true;
            } else {
                z11 = false;
            }
            ac.g.c(z11);
            this.f3892a = j10;
            this.f3893b = i10;
            this.f3894c = i11;
            this.f3896e = iArr;
            this.f3895d = uriArr;
            this.f3897f = jArr;
            this.f3898i = j11;
            this.f3899p = z10;
        }

        public final int a(int i10) {
            int i11;
            int i12 = i10 + 1;
            while (true) {
                int[] iArr = this.f3896e;
                if (i12 >= iArr.length || this.f3899p || (i11 = iArr[i12]) == 0 || i11 == 1) {
                    break;
                }
                i12++;
            }
            return i12;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C0036a.class != obj.getClass()) {
                return false;
            }
            C0036a c0036a = (C0036a) obj;
            if (this.f3892a == c0036a.f3892a && this.f3893b == c0036a.f3893b && this.f3894c == c0036a.f3894c && Arrays.equals(this.f3895d, c0036a.f3895d) && Arrays.equals(this.f3896e, c0036a.f3896e) && Arrays.equals(this.f3897f, c0036a.f3897f) && this.f3898i == c0036a.f3898i && this.f3899p == c0036a.f3899p) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i10 = ((this.f3893b * 31) + this.f3894c) * 31;
            long j10 = this.f3892a;
            int hashCode = (Arrays.hashCode(this.f3897f) + ((Arrays.hashCode(this.f3896e) + ((((i10 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + Arrays.hashCode(this.f3895d)) * 31)) * 31)) * 31;
            long j11 = this.f3898i;
            return ((hashCode + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f3899p ? 1 : 0);
        }
    }

    static {
        C0036a c0036a = new C0036a(0L, -1, -1, new int[0], new Uri[0], new long[0], 0L, false);
        int[] iArr = c0036a.f3896e;
        int length = iArr.length;
        int max = Math.max(0, length);
        int[] copyOf = Arrays.copyOf(iArr, max);
        Arrays.fill(copyOf, length, max, 0);
        long[] jArr = c0036a.f3897f;
        int length2 = jArr.length;
        int max2 = Math.max(0, length2);
        long[] copyOf2 = Arrays.copyOf(jArr, max2);
        Arrays.fill(copyOf2, length2, max2, -9223372036854775807L);
        f3873p = new C0036a(c0036a.f3892a, 0, c0036a.f3894c, copyOf, (Uri[]) Arrays.copyOf(c0036a.f3895d, 0), copyOf2, c0036a.f3898i, c0036a.f3899p);
        f3874q = d2.y.G(1);
        f3875r = d2.y.G(2);
        f3876s = d2.y.G(3);
        f3877t = d2.y.G(4);
        u = new a2.b(0);
    }

    public a(Object obj, C0036a[] c0036aArr, long j10, long j11, int i10) {
        this.f3878a = obj;
        this.f3880c = j10;
        this.f3881d = j11;
        this.f3879b = c0036aArr.length + i10;
        this.f3883f = c0036aArr;
        this.f3882e = i10;
    }

    public final C0036a a(int i10) {
        int i11 = this.f3882e;
        if (i10 < i11) {
            return f3873p;
        }
        return this.f3883f[i10 - i11];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (d2.y.a(this.f3878a, aVar.f3878a) && this.f3879b == aVar.f3879b && this.f3880c == aVar.f3880c && this.f3881d == aVar.f3881d && this.f3882e == aVar.f3882e && Arrays.equals(this.f3883f, aVar.f3883f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10 = this.f3879b * 31;
        Object obj = this.f3878a;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return ((((((((i10 + hashCode) * 31) + ((int) this.f3880c)) * 31) + ((int) this.f3881d)) * 31) + this.f3882e) * 31) + Arrays.hashCode(this.f3883f);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AdPlaybackState(adsId=");
        sb2.append(this.f3878a);
        sb2.append(", adResumePositionUs=");
        sb2.append(this.f3880c);
        sb2.append(", adGroups=[");
        int i10 = 0;
        while (true) {
            C0036a[] c0036aArr = this.f3883f;
            if (i10 < c0036aArr.length) {
                sb2.append("adGroup(timeUs=");
                sb2.append(c0036aArr[i10].f3892a);
                sb2.append(", ads=[");
                for (int i11 = 0; i11 < c0036aArr[i10].f3896e.length; i11++) {
                    sb2.append("ad(state=");
                    int i12 = c0036aArr[i10].f3896e[i11];
                    if (i12 != 0) {
                        if (i12 != 1) {
                            if (i12 != 2) {
                                if (i12 != 3) {
                                    if (i12 != 4) {
                                        sb2.append('?');
                                    } else {
                                        sb2.append('!');
                                    }
                                } else {
                                    sb2.append('P');
                                }
                            } else {
                                sb2.append('S');
                            }
                        } else {
                            sb2.append('R');
                        }
                    } else {
                        sb2.append('_');
                    }
                    sb2.append(", durationUs=");
                    sb2.append(c0036aArr[i10].f3897f[i11]);
                    sb2.append(')');
                    if (i11 < c0036aArr[i10].f3896e.length - 1) {
                        sb2.append(", ");
                    }
                }
                sb2.append("])");
                if (i10 < c0036aArr.length - 1) {
                    sb2.append(", ");
                }
                i10++;
            } else {
                sb2.append("])");
                return sb2.toString();
            }
        }
    }
}
