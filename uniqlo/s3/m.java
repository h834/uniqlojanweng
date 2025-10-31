package s3;

import d2.y;

/* compiled from: TrackSampleTable.java */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final j f30427a;

    /* renamed from: b, reason: collision with root package name */
    public final int f30428b;

    /* renamed from: c, reason: collision with root package name */
    public final long[] f30429c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f30430d;

    /* renamed from: e, reason: collision with root package name */
    public final int f30431e;

    /* renamed from: f, reason: collision with root package name */
    public final long[] f30432f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f30433g;
    public final long h;

    public m(j jVar, long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2, long j10) {
        boolean z10;
        boolean z11;
        if (iArr.length == jArr2.length) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.c(z10);
        if (jArr.length == jArr2.length) {
            z11 = true;
        } else {
            z11 = false;
        }
        ac.g.c(z11);
        ac.g.c(iArr2.length == jArr2.length);
        this.f30427a = jVar;
        this.f30429c = jArr;
        this.f30430d = iArr;
        this.f30431e = i10;
        this.f30432f = jArr2;
        this.f30433g = iArr2;
        this.h = j10;
        this.f30428b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public final int a(long j10) {
        long[] jArr = this.f30432f;
        for (int b9 = y.b(jArr, j10, true); b9 < jArr.length; b9++) {
            if ((this.f30433g[b9] & 1) != 0) {
                return b9;
            }
        }
        return -1;
    }
}
