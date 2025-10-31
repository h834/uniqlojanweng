package t2;

import androidx.media3.common.u;
import d2.y;
import xd.n0;
import xd.t;

/* compiled from: TrackGroupArray.java */
/* loaded from: classes.dex */
public final class s implements androidx.media3.common.d {

    /* renamed from: d, reason: collision with root package name */
    public static final s f31462d = new s(new u[0]);

    /* renamed from: e, reason: collision with root package name */
    public static final String f31463e = y.G(0);

    /* renamed from: f, reason: collision with root package name */
    public static final a2.k f31464f = new a2.k(6);

    /* renamed from: a, reason: collision with root package name */
    public final int f31465a;

    /* renamed from: b, reason: collision with root package name */
    public final n0 f31466b;

    /* renamed from: c, reason: collision with root package name */
    public int f31467c;

    public s(u... uVarArr) {
        this.f31466b = t.r(uVarArr);
        this.f31465a = uVarArr.length;
        int i10 = 0;
        while (true) {
            n0 n0Var = this.f31466b;
            if (i10 < n0Var.f35470d) {
                int i11 = i10 + 1;
                for (int i12 = i11; i12 < n0Var.f35470d; i12++) {
                    if (((u) n0Var.get(i10)).equals(n0Var.get(i12))) {
                        d2.k.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                    }
                }
                i10 = i11;
            } else {
                return;
            }
        }
    }

    public final u a(int i10) {
        return (u) this.f31466b.get(i10);
    }

    public final int b(u uVar) {
        int indexOf = this.f31466b.indexOf(uVar);
        if (indexOf < 0) {
            return -1;
        }
        return indexOf;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s.class != obj.getClass()) {
            return false;
        }
        s sVar = (s) obj;
        if (this.f31465a == sVar.f31465a && this.f31466b.equals(sVar.f31466b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (this.f31467c == 0) {
            this.f31467c = this.f31466b.hashCode();
        }
        return this.f31467c;
    }
}
