package androidx.media3.exoplayer.source;

import androidx.media3.common.k;
import androidx.media3.exoplayer.source.i;
import androidx.media3.exoplayer.source.k;
import d2.y;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import xd.c0;
import xd.i0;
import xd.j0;

/* loaded from: classes.dex */
public final class MergingMediaSource extends c<Integer> {

    /* renamed from: z, reason: collision with root package name */
    public static final androidx.media3.common.k f4987z;

    /* renamed from: s, reason: collision with root package name */
    public final i[] f4988s;

    /* renamed from: t, reason: collision with root package name */
    public final androidx.media3.common.t[] f4989t;
    public final ArrayList<i> u;

    /* renamed from: v, reason: collision with root package name */
    public final rg.b f4990v;

    /* renamed from: w, reason: collision with root package name */
    public int f4991w;

    /* renamed from: x, reason: collision with root package name */
    public long[][] f4992x;

    /* renamed from: y, reason: collision with root package name */
    public IllegalMergeException f4993y;

    /* loaded from: classes.dex */
    public static final class IllegalMergeException extends IOException {
    }

    static {
        k.a aVar = new k.a();
        aVar.f4020a = "MergingMediaSource";
        f4987z = aVar.a();
    }

    public MergingMediaSource(i... iVarArr) {
        rg.b bVar = new rg.b();
        this.f4988s = iVarArr;
        this.f4990v = bVar;
        this.u = new ArrayList<>(Arrays.asList(iVarArr));
        this.f4991w = -1;
        this.f4989t = new androidx.media3.common.t[iVarArr.length];
        this.f4992x = new long[0];
        new HashMap();
        c0.b(8, "expectedKeys");
        c0.b(2, "expectedValuesPerKey");
        new j0(new xd.l(8), new i0(2));
    }

    @Override // androidx.media3.exoplayer.source.c
    public final void A(Integer num, i iVar, androidx.media3.common.t tVar) {
        Integer num2 = num;
        if (this.f4993y == null) {
            if (this.f4991w == -1) {
                this.f4991w = tVar.h();
            } else if (tVar.h() != this.f4991w) {
                this.f4993y = new IllegalMergeException();
                return;
            }
            int length = this.f4992x.length;
            androidx.media3.common.t[] tVarArr = this.f4989t;
            if (length == 0) {
                this.f4992x = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f4991w, tVarArr.length);
            }
            ArrayList<i> arrayList = this.u;
            arrayList.remove(iVar);
            tVarArr[num2.intValue()] = tVar;
            if (arrayList.isEmpty()) {
                u(tVarArr[0]);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.i
    public final h c(i.b bVar, x2.b bVar2, long j10) {
        i[] iVarArr = this.f4988s;
        int length = iVarArr.length;
        h[] hVarArr = new h[length];
        androidx.media3.common.t[] tVarArr = this.f4989t;
        int b9 = tVarArr[0].b(bVar.f156a);
        for (int i10 = 0; i10 < length; i10++) {
            hVarArr[i10] = iVarArr[i10].c(bVar.b(tVarArr[i10].l(b9)), bVar2, j10 - this.f4992x[b9][i10]);
        }
        return new k(this.f4990v, this.f4992x[b9], hVarArr);
    }

    @Override // androidx.media3.exoplayer.source.i
    public final androidx.media3.common.k g() {
        i[] iVarArr = this.f4988s;
        if (iVarArr.length > 0) {
            return iVarArr[0].g();
        }
        return f4987z;
    }

    @Override // androidx.media3.exoplayer.source.c, androidx.media3.exoplayer.source.i
    public final void h() {
        IllegalMergeException illegalMergeException = this.f4993y;
        if (illegalMergeException == null) {
            super.h();
            return;
        }
        throw illegalMergeException;
    }

    @Override // androidx.media3.exoplayer.source.i
    public final void n(h hVar) {
        k kVar = (k) hVar;
        int i10 = 0;
        while (true) {
            i[] iVarArr = this.f4988s;
            if (i10 < iVarArr.length) {
                i iVar = iVarArr[i10];
                h hVar2 = kVar.f5064a[i10];
                if (hVar2 instanceof k.b) {
                    hVar2 = ((k.b) hVar2).f5075a;
                }
                iVar.n(hVar2);
                i10++;
            } else {
                return;
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.a
    public final void t(e2.i iVar) {
        this.f5014r = iVar;
        this.f5013q = y.k(null);
        int i10 = 0;
        while (true) {
            i[] iVarArr = this.f4988s;
            if (i10 < iVarArr.length) {
                B(Integer.valueOf(i10), iVarArr[i10]);
                i10++;
            } else {
                return;
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.c, androidx.media3.exoplayer.source.a
    public final void w() {
        super.w();
        Arrays.fill(this.f4989t, (Object) null);
        this.f4991w = -1;
        this.f4993y = null;
        ArrayList<i> arrayList = this.u;
        arrayList.clear();
        Collections.addAll(arrayList, this.f4988s);
    }

    @Override // androidx.media3.exoplayer.source.c
    public final i.b x(Integer num, i.b bVar) {
        if (num.intValue() != 0) {
            return null;
        }
        return bVar;
    }
}
