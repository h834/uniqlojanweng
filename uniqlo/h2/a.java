package h2;

import android.util.Pair;
import androidx.media3.common.t;

/* compiled from: AbstractConcatenatedTimeline.java */
/* loaded from: classes.dex */
public abstract class a extends androidx.media3.common.t {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f15108e = 0;

    /* renamed from: b, reason: collision with root package name */
    public final int f15109b;

    /* renamed from: c, reason: collision with root package name */
    public final t2.p f15110c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f15111d = false;

    public a(t2.p pVar) {
        this.f15110c = pVar;
        this.f15109b = pVar.getLength();
    }

    @Override // androidx.media3.common.t
    public final int a(boolean z10) {
        if (this.f15109b == 0) {
            return -1;
        }
        int i10 = 0;
        if (this.f15111d) {
            z10 = false;
        }
        if (z10) {
            i10 = this.f15110c.a();
        }
        do {
            d1 d1Var = (d1) this;
            androidx.media3.common.t[] tVarArr = d1Var.f15227r;
            if (tVarArr[i10].p()) {
                i10 = q(i10, z10);
            } else {
                return tVarArr[i10].a(z10) + d1Var.f15226q[i10];
            }
        } while (i10 != -1);
        return -1;
    }

    @Override // androidx.media3.common.t
    public final int b(Object obj) {
        int intValue;
        int b9;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        d1 d1Var = (d1) this;
        Integer num = d1Var.f15229t.get(obj2);
        if (num == null) {
            intValue = -1;
        } else {
            intValue = num.intValue();
        }
        if (intValue == -1 || (b9 = d1Var.f15227r[intValue].b(obj3)) == -1) {
            return -1;
        }
        return d1Var.f15225p[intValue] + b9;
    }

    @Override // androidx.media3.common.t
    public final int c(boolean z10) {
        int i10;
        int i11 = this.f15109b;
        if (i11 == 0) {
            return -1;
        }
        if (this.f15111d) {
            z10 = false;
        }
        t2.p pVar = this.f15110c;
        if (z10) {
            i10 = pVar.f();
        } else {
            i10 = i11 - 1;
        }
        do {
            d1 d1Var = (d1) this;
            androidx.media3.common.t[] tVarArr = d1Var.f15227r;
            if (tVarArr[i10].p()) {
                if (z10) {
                    i10 = pVar.c(i10);
                } else if (i10 > 0) {
                    i10--;
                } else {
                    i10 = -1;
                }
            } else {
                return tVarArr[i10].c(z10) + d1Var.f15226q[i10];
            }
        } while (i10 != -1);
        return -1;
    }

    @Override // androidx.media3.common.t
    public final int e(int i10, int i11, boolean z10) {
        int i12 = 0;
        if (this.f15111d) {
            if (i11 == 1) {
                i11 = 2;
            }
            z10 = false;
        }
        d1 d1Var = (d1) this;
        int[] iArr = d1Var.f15226q;
        int e10 = d2.y.e(iArr, i10 + 1, false, false);
        int i13 = iArr[e10];
        androidx.media3.common.t[] tVarArr = d1Var.f15227r;
        androidx.media3.common.t tVar = tVarArr[e10];
        int i14 = i10 - i13;
        if (i11 != 2) {
            i12 = i11;
        }
        int e11 = tVar.e(i14, i12, z10);
        if (e11 != -1) {
            return i13 + e11;
        }
        int q10 = q(e10, z10);
        while (q10 != -1 && tVarArr[q10].p()) {
            q10 = q(q10, z10);
        }
        if (q10 != -1) {
            return tVarArr[q10].a(z10) + iArr[q10];
        }
        if (i11 != 2) {
            return -1;
        }
        return a(z10);
    }

    @Override // androidx.media3.common.t
    public final t.b f(int i10, t.b bVar, boolean z10) {
        d1 d1Var = (d1) this;
        int[] iArr = d1Var.f15225p;
        int e10 = d2.y.e(iArr, i10 + 1, false, false);
        int i11 = d1Var.f15226q[e10];
        d1Var.f15227r[e10].f(i10 - iArr[e10], bVar, z10);
        bVar.f4215c += i11;
        if (z10) {
            Object obj = d1Var.f15228s[e10];
            Object obj2 = bVar.f4214b;
            obj2.getClass();
            bVar.f4214b = Pair.create(obj, obj2);
        }
        return bVar;
    }

    @Override // androidx.media3.common.t
    public final t.b g(Object obj, t.b bVar) {
        int intValue;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        d1 d1Var = (d1) this;
        Integer num = d1Var.f15229t.get(obj2);
        if (num == null) {
            intValue = -1;
        } else {
            intValue = num.intValue();
        }
        int i10 = d1Var.f15226q[intValue];
        d1Var.f15227r[intValue].g(obj3, bVar);
        bVar.f4215c += i10;
        bVar.f4214b = obj;
        return bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0038, code lost:
    
        r3 = -1;
     */
    @Override // androidx.media3.common.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int k(int i10, int i11, boolean z10) {
        int i12;
        int i13 = 0;
        if (this.f15111d) {
            if (i11 == 1) {
                i11 = 2;
            }
            z10 = false;
        }
        d1 d1Var = (d1) this;
        int[] iArr = d1Var.f15226q;
        int e10 = d2.y.e(iArr, i10 + 1, false, false);
        int i14 = iArr[e10];
        androidx.media3.common.t[] tVarArr = d1Var.f15227r;
        androidx.media3.common.t tVar = tVarArr[e10];
        int i15 = i10 - i14;
        if (i11 != 2) {
            i13 = i11;
        }
        int k10 = tVar.k(i15, i13, z10);
        if (k10 != -1) {
            return i14 + k10;
        }
        t2.p pVar = this.f15110c;
        if (z10) {
            i12 = pVar.c(e10);
        } else {
            if (e10 > 0) {
                i12 = e10 - 1;
            }
            i12 = -1;
        }
        while (i12 != -1 && tVarArr[i12].p()) {
            if (z10) {
                i12 = pVar.c(i12);
            } else if (i12 <= 0) {
                i12 = -1;
            } else {
                i12--;
            }
        }
        if (i12 != -1) {
            return tVarArr[i12].c(z10) + iArr[i12];
        }
        if (i11 != 2) {
            return -1;
        }
        return c(z10);
    }

    @Override // androidx.media3.common.t
    public final Object l(int i10) {
        d1 d1Var = (d1) this;
        int[] iArr = d1Var.f15225p;
        int e10 = d2.y.e(iArr, i10 + 1, false, false);
        return Pair.create(d1Var.f15228s[e10], d1Var.f15227r[e10].l(i10 - iArr[e10]));
    }

    @Override // androidx.media3.common.t
    public final t.c n(int i10, t.c cVar, long j10) {
        d1 d1Var = (d1) this;
        int[] iArr = d1Var.f15226q;
        int e10 = d2.y.e(iArr, i10 + 1, false, false);
        int i11 = iArr[e10];
        int i12 = d1Var.f15225p[e10];
        d1Var.f15227r[e10].n(i10 - i11, cVar, j10);
        Object obj = d1Var.f15228s[e10];
        if (!t.c.f4220z.equals(cVar.f4221a)) {
            obj = Pair.create(obj, cVar.f4221a);
        }
        cVar.f4221a = obj;
        cVar.f4234w += i12;
        cVar.f4235x += i12;
        return cVar;
    }

    public final int q(int i10, boolean z10) {
        if (z10) {
            return this.f15110c.d(i10);
        }
        if (i10 < this.f15109b - 1) {
            return i10 + 1;
        }
        return -1;
    }
}
