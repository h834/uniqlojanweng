package a3;

import androidx.media3.decoder.DecoderInputBuffer;
import d2.q;
import d2.y;
import h2.f1;
import h2.j0;
import java.nio.ByteBuffer;

/* compiled from: CameraMotionRenderer.java */
/* loaded from: classes.dex */
public final class b extends h2.e {
    public final DecoderInputBuffer u;

    /* renamed from: v, reason: collision with root package name */
    public final q f168v;

    /* renamed from: w, reason: collision with root package name */
    public long f169w;

    /* renamed from: x, reason: collision with root package name */
    public a f170x;

    /* renamed from: y, reason: collision with root package name */
    public long f171y;

    public b() {
        super(6);
        this.u = new DecoderInputBuffer(1);
        this.f168v = new q();
    }

    @Override // h2.e
    public final void B() {
        a aVar = this.f170x;
        if (aVar != null) {
            aVar.d();
        }
    }

    @Override // h2.e
    public final void D(long j10, boolean z10) {
        this.f171y = Long.MIN_VALUE;
        a aVar = this.f170x;
        if (aVar != null) {
            aVar.d();
        }
    }

    @Override // h2.e
    public final void H(androidx.media3.common.i[] iVarArr, long j10, long j11) {
        this.f169w = j11;
    }

    @Override // h2.e1
    public final boolean b() {
        return true;
    }

    @Override // h2.e1
    public final boolean c() {
        return h();
    }

    @Override // h2.f1
    public final int e(androidx.media3.common.i iVar) {
        if ("application/x-camera-motion".equals(iVar.f3973t)) {
            return f1.k(4, 0, 0);
        }
        return f1.k(0, 0, 0);
    }

    @Override // h2.e1, h2.f1
    public final String getName() {
        return "CameraMotionRenderer";
    }

    @Override // h2.e1
    public final void q(long j10, long j11) {
        float[] fArr;
        while (!h() && this.f171y < 100000 + j10) {
            DecoderInputBuffer decoderInputBuffer = this.u;
            decoderInputBuffer.n();
            j0 j0Var = this.f15231b;
            j0Var.a();
            if (I(j0Var, decoderInputBuffer, 0) == -4 && !decoderInputBuffer.l(4)) {
                this.f171y = decoderInputBuffer.f4392e;
                if (this.f170x != null && !decoderInputBuffer.m()) {
                    decoderInputBuffer.q();
                    ByteBuffer byteBuffer = decoderInputBuffer.f4390c;
                    int i10 = y.f11361a;
                    if (byteBuffer.remaining() != 16) {
                        fArr = null;
                    } else {
                        byte[] array = byteBuffer.array();
                        int limit = byteBuffer.limit();
                        q qVar = this.f168v;
                        qVar.E(array, limit);
                        qVar.G(byteBuffer.arrayOffset() + 4);
                        float[] fArr2 = new float[3];
                        for (int i11 = 0; i11 < 3; i11++) {
                            fArr2[i11] = Float.intBitsToFloat(qVar.i());
                        }
                        fArr = fArr2;
                    }
                    if (fArr != null) {
                        this.f170x.a(this.f171y - this.f169w, fArr);
                    }
                }
            } else {
                return;
            }
        }
    }

    @Override // h2.e, h2.c1.b
    public final void r(int i10, Object obj) {
        if (i10 == 8) {
            this.f170x = (a) obj;
        }
    }
}
