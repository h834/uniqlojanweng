package b4;

import ac.g;
import java.util.Collections;
import java.util.List;
import u3.d;

/* compiled from: Tx3gSubtitle.java */
/* loaded from: classes.dex */
public final class b implements d {

    /* renamed from: b, reason: collision with root package name */
    public static final b f6577b = new b();

    /* renamed from: a, reason: collision with root package name */
    public final List<c2.a> f6578a;

    public b(c2.a aVar) {
        this.f6578a = Collections.singletonList(aVar);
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
            return this.f6578a;
        }
        return Collections.emptyList();
    }

    @Override // u3.d
    public final int i() {
        return 1;
    }

    public b() {
        this.f6578a = Collections.emptyList();
    }
}
