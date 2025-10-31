package y3;

import ac.g;
import d2.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import u3.d;

/* compiled from: SsaSubtitle.java */
/* loaded from: classes.dex */
public final class c implements d {

    /* renamed from: a, reason: collision with root package name */
    public final List<List<c2.a>> f36510a;

    /* renamed from: b, reason: collision with root package name */
    public final List<Long> f36511b;

    public c(ArrayList arrayList, ArrayList arrayList2) {
        this.f36510a = arrayList;
        this.f36511b = arrayList2;
    }

    @Override // u3.d
    public final int d(long j10) {
        int i10;
        Long valueOf = Long.valueOf(j10);
        int i11 = y.f11361a;
        List<Long> list = this.f36511b;
        int binarySearch = Collections.binarySearch(list, valueOf);
        if (binarySearch < 0) {
            i10 = ~binarySearch;
        } else {
            int size = list.size();
            do {
                binarySearch++;
                if (binarySearch >= size) {
                    break;
                }
            } while (list.get(binarySearch).compareTo(valueOf) == 0);
            i10 = binarySearch;
        }
        if (i10 >= list.size()) {
            return -1;
        }
        return i10;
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
        List<Long> list = this.f36511b;
        if (i10 >= list.size()) {
            z11 = false;
        }
        g.c(z11);
        return list.get(i10).longValue();
    }

    @Override // u3.d
    public final List<c2.a> h(long j10) {
        int d5 = y.d(this.f36511b, Long.valueOf(j10), false);
        if (d5 == -1) {
            return Collections.emptyList();
        }
        return this.f36510a.get(d5);
    }

    @Override // u3.d
    public final int i() {
        return this.f36511b.size();
    }
}
