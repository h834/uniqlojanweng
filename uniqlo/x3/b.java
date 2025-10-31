package x3;

import ac.g;
import java.util.Collections;
import java.util.List;
import u3.d;

/* compiled from: PgsSubtitle.java */
/* loaded from: classes.dex */
public final class b implements d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35129a;

    /* renamed from: b, reason: collision with root package name */
    public final List f35130b;

    public b(int i10, List list) {
        this.f35129a = i10;
        if (i10 != 1) {
            this.f35130b = list;
        } else {
            this.f35130b = Collections.unmodifiableList(list);
        }
    }

    @Override // u3.d
    public final int d(long j10) {
        switch (this.f35129a) {
            case 0:
                return -1;
            default:
                if (j10 >= 0) {
                    return -1;
                }
                return 0;
        }
    }

    @Override // u3.d
    public final long e(int i10) {
        boolean z10;
        switch (this.f35129a) {
            case 0:
                return 0L;
            default:
                if (i10 == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                g.c(z10);
                return 0L;
        }
    }

    @Override // u3.d
    public final List h(long j10) {
        int i10 = this.f35129a;
        List list = this.f35130b;
        switch (i10) {
            case 0:
                return list;
            default:
                if (j10 < 0) {
                    return Collections.emptyList();
                }
                return list;
        }
    }

    @Override // u3.d
    public final int i() {
        return 1;
    }
}
