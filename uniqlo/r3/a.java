package r3;

import b3.h;
import b3.z;

/* compiled from: ConstantBitrateSeeker.java */
/* loaded from: classes.dex */
public final class a extends h implements e {
    public a(long j10, long j11, z.a aVar, boolean z10) {
        super(j10, aVar.f6568f, aVar.f6565c, j11, z10);
    }

    @Override // r3.e
    public final long b(long j10) {
        return ((Math.max(0L, j10 - this.f6487b) * 8) * 1000000) / this.f6490e;
    }

    @Override // r3.e
    public final long d() {
        return -1L;
    }
}
