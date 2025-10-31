package v3;

import ac.g;
import java.util.Collections;
import java.util.List;

/* compiled from: CeaSubtitle.java */
/* loaded from: classes.dex */
public final class d implements u3.d {

    /* renamed from: a, reason: collision with root package name */
    public final List<c2.a> f33042a;

    public d(List<c2.a> list) {
        this.f33042a = list;
    }

    @Override // u3.d
    public final int d(long j10) {
        if (j10 < 0) {
            return 0;
        }
        return -1;
    }

    @Override // u3.d
    public final long e(int i10) {
        boolean z10;
        if (i10 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        g.c(z10);
        return 0L;
    }

    @Override // u3.d
    public final List<c2.a> h(long j10) {
        if (j10 >= 0) {
            return this.f33042a;
        }
        return Collections.emptyList();
    }

    @Override // u3.d
    public final int i() {
        return 1;
    }
}
