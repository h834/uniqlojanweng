package c4;

import d2.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: WebvttSubtitle.java */
/* loaded from: classes.dex */
public final class h implements u3.d {

    /* renamed from: a, reason: collision with root package name */
    public final List<d> f7137a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f7138b;

    /* renamed from: c, reason: collision with root package name */
    public final long[] f7139c;

    public h(ArrayList arrayList) {
        this.f7137a = Collections.unmodifiableList(new ArrayList(arrayList));
        this.f7138b = new long[arrayList.size() * 2];
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            d dVar = (d) arrayList.get(i10);
            int i11 = i10 * 2;
            long[] jArr = this.f7138b;
            jArr[i11] = dVar.f7109b;
            jArr[i11 + 1] = dVar.f7110c;
        }
        long[] jArr2 = this.f7138b;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f7139c = copyOf;
        Arrays.sort(copyOf);
    }

    @Override // u3.d
    public final int d(long j10) {
        long[] jArr = this.f7139c;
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
        ac.g.c(z10);
        long[] jArr = this.f7139c;
        if (i10 >= jArr.length) {
            z11 = false;
        }
        ac.g.c(z11);
        return jArr[i10];
    }

    @Override // u3.d
    public final List<c2.a> h(long j10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i10 = 0;
        while (true) {
            List<d> list = this.f7137a;
            if (i10 >= list.size()) {
                break;
            }
            int i11 = i10 * 2;
            long[] jArr = this.f7138b;
            if (jArr[i11] <= j10 && j10 < jArr[i11 + 1]) {
                d dVar = list.get(i10);
                c2.a aVar = dVar.f7108a;
                if (aVar.f7031e == -3.4028235E38f) {
                    arrayList2.add(dVar);
                } else {
                    arrayList.add(aVar);
                }
            }
            i10++;
        }
        Collections.sort(arrayList2, new w2.b(2));
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            c2.a aVar2 = ((d) arrayList2.get(i12)).f7108a;
            aVar2.getClass();
            arrayList.add(new c2.a(aVar2.f7027a, aVar2.f7028b, aVar2.f7029c, aVar2.f7030d, (-1) - i12, 1, aVar2.f7033i, aVar2.f7034p, aVar2.f7035q, aVar2.f7039v, aVar2.f7040w, aVar2.f7036r, aVar2.f7037s, aVar2.f7038t, aVar2.u, aVar2.f7041x, aVar2.f7042y));
        }
        return arrayList;
    }

    @Override // u3.d
    public final int i() {
        return this.f7139c.length;
    }
}
