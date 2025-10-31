package z3;

import ac.g;
import d2.y;
import java.util.Collections;
import java.util.List;
import u3.d;

/* compiled from: SubripSubtitle.java */
/* loaded from: classes.dex */
public final class b implements d {

    /* renamed from: a, reason: collision with root package name */
    public final c2.a[] f37961a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f37962b;

    public b(c2.a[] aVarArr, long[] jArr) {
        this.f37961a = aVarArr;
        this.f37962b = jArr;
    }

    @Override // u3.d
    public final int d(long j10) {
        long[] jArr = this.f37962b;
        int b9 = y.b(jArr, j10, false);
        if (b9 >= jArr.length) {
            return -1;
        }
        return b9;
    }

    @Override // u3.d
    public final long e(int i10) {
        boolean z10;
        boolean z11 = true;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        g.c(z10);
        long[] jArr = this.f37962b;
        if (i10 >= jArr.length) {
            z11 = false;
        }
        g.c(z11);
        return jArr[i10];
    }

    @Override // u3.d
    public final List<c2.a> h(long j10) {
        c2.a aVar;
        int f10 = y.f(this.f37962b, j10, false);
        if (f10 != -1 && (aVar = this.f37961a[f10]) != c2.a.f7026z) {
            return Collections.singletonList(aVar);
        }
        return Collections.emptyList();
    }

    @Override // u3.d
    public final int i() {
        return this.f37962b.length;
    }
}
