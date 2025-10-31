package androidx.media3.common;

import java.util.Arrays;
import xd.n0;
import xd.t;

/* compiled from: Tracks.java */
/* loaded from: classes.dex */
public final class x implements d {

    /* renamed from: b, reason: collision with root package name */
    public static final x f4310b;

    /* renamed from: a, reason: collision with root package name */
    public final xd.t<a> f4311a;

    /* compiled from: Tracks.java */
    /* loaded from: classes.dex */
    public static final class a implements d {

        /* renamed from: f, reason: collision with root package name */
        public static final String f4312f = d2.y.G(0);

        /* renamed from: i, reason: collision with root package name */
        public static final String f4313i = d2.y.G(1);

        /* renamed from: p, reason: collision with root package name */
        public static final String f4314p = d2.y.G(3);

        /* renamed from: q, reason: collision with root package name */
        public static final String f4315q = d2.y.G(4);

        /* renamed from: a, reason: collision with root package name */
        public final int f4316a;

        /* renamed from: b, reason: collision with root package name */
        public final u f4317b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f4318c;

        /* renamed from: d, reason: collision with root package name */
        public final int[] f4319d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean[] f4320e;

        static {
            new a2.b(6);
        }

        public a(u uVar, boolean z10, int[] iArr, boolean[] zArr) {
            boolean z11;
            int i10 = uVar.f4240a;
            this.f4316a = i10;
            boolean z12 = false;
            if (i10 == iArr.length && i10 == zArr.length) {
                z11 = true;
            } else {
                z11 = false;
            }
            ac.g.c(z11);
            this.f4317b = uVar;
            if (z10 && i10 > 1) {
                z12 = true;
            }
            this.f4318c = z12;
            this.f4319d = (int[]) iArr.clone();
            this.f4320e = (boolean[]) zArr.clone();
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f4318c == aVar.f4318c && this.f4317b.equals(aVar.f4317b) && Arrays.equals(this.f4319d, aVar.f4319d) && Arrays.equals(this.f4320e, aVar.f4320e)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(this.f4320e) + ((Arrays.hashCode(this.f4319d) + (((this.f4317b.hashCode() * 31) + (this.f4318c ? 1 : 0)) * 31)) * 31);
        }
    }

    static {
        t.b bVar = xd.t.f35504b;
        f4310b = new x(n0.f35468e);
        d2.y.G(0);
    }

    public x(xd.t tVar) {
        this.f4311a = xd.t.q(tVar);
    }

    public final boolean a(int i10) {
        boolean z10;
        int i11 = 0;
        while (true) {
            xd.t<a> tVar = this.f4311a;
            if (i11 >= tVar.size()) {
                return false;
            }
            a aVar = tVar.get(i11);
            boolean[] zArr = aVar.f4320e;
            int length = zArr.length;
            int i12 = 0;
            while (true) {
                if (i12 < length) {
                    if (zArr[i12]) {
                        z10 = true;
                        break;
                    }
                    i12++;
                } else {
                    z10 = false;
                    break;
                }
            }
            if (z10 && aVar.f4317b.f4242c == i10) {
                return true;
            }
            i11++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && x.class == obj.getClass()) {
            return this.f4311a.equals(((x) obj).f4311a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4311a.hashCode();
    }
}
