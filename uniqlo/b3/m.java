package b3;

import b3.f0;
import java.io.EOFException;

/* compiled from: DummyTrackOutput.java */
/* loaded from: classes.dex */
public final class m implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f6523a = new byte[4096];

    @Override // b3.f0
    public final void d(int i10, d2.q qVar) {
        qVar.H(i10);
    }

    @Override // b3.f0
    public final int f(a2.h hVar, int i10, boolean z10) {
        byte[] bArr = this.f6523a;
        int read = hVar.read(bArr, 0, Math.min(bArr.length, i10));
        if (read == -1) {
            if (z10) {
                return -1;
            }
            throw new EOFException();
        }
        return read;
    }

    @Override // b3.f0
    public final void c(androidx.media3.common.i iVar) {
    }

    @Override // b3.f0
    public final void b(long j10, int i10, int i11, int i12, f0.a aVar) {
    }
}
