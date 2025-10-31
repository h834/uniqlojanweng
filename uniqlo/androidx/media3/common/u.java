package androidx.media3.common;

import java.util.Arrays;

/* compiled from: TrackGroup.java */
/* loaded from: classes.dex */
public final class u implements d {

    /* renamed from: f, reason: collision with root package name */
    public static final String f4237f = d2.y.G(0);

    /* renamed from: i, reason: collision with root package name */
    public static final String f4238i = d2.y.G(1);

    /* renamed from: p, reason: collision with root package name */
    public static final a2.c f4239p = new a2.c(5);

    /* renamed from: a, reason: collision with root package name */
    public final int f4240a;

    /* renamed from: b, reason: collision with root package name */
    public final String f4241b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4242c;

    /* renamed from: d, reason: collision with root package name */
    public final i[] f4243d;

    /* renamed from: e, reason: collision with root package name */
    public int f4244e;

    public u() {
        throw null;
    }

    public u(String str, i... iVarArr) {
        ac.g.c(iVarArr.length > 0);
        this.f4241b = str;
        this.f4243d = iVarArr;
        this.f4240a = iVarArr.length;
        int i10 = a2.n.i(iVarArr[0].f3973t);
        this.f4242c = i10 == -1 ? a2.n.i(iVarArr[0].f3972s) : i10;
        String str2 = iVarArr[0].f3964c;
        str2 = (str2 == null || str2.equals("und")) ? "" : str2;
        int i11 = iVarArr[0].f3966e | 16384;
        for (int i12 = 1; i12 < iVarArr.length; i12++) {
            String str3 = iVarArr[i12].f3964c;
            if (!str2.equals((str3 == null || str3.equals("und")) ? "" : str3)) {
                b("languages", i12, iVarArr[0].f3964c, iVarArr[i12].f3964c);
                return;
            } else {
                if (i11 != (iVarArr[i12].f3966e | 16384)) {
                    b("role flags", i12, Integer.toBinaryString(iVarArr[0].f3966e), Integer.toBinaryString(iVarArr[i12].f3966e));
                    return;
                }
            }
        }
    }

    public static void b(String str, int i10, String str2, String str3) {
        StringBuilder n10 = a2.p.n("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        n10.append(str3);
        n10.append("' (track ");
        n10.append(i10);
        n10.append(")");
        d2.k.d("TrackGroup", "", new IllegalStateException(n10.toString()));
    }

    public final int a(i iVar) {
        int i10 = 0;
        while (true) {
            i[] iVarArr = this.f4243d;
            if (i10 < iVarArr.length) {
                if (iVar == iVarArr[i10]) {
                    return i10;
                }
                i10++;
            } else {
                return -1;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u.class != obj.getClass()) {
            return false;
        }
        u uVar = (u) obj;
        if (this.f4241b.equals(uVar.f4241b) && Arrays.equals(this.f4243d, uVar.f4243d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (this.f4244e == 0) {
            this.f4244e = a0.a.d(this.f4241b, 527, 31) + Arrays.hashCode(this.f4243d);
        }
        return this.f4244e;
    }
}
