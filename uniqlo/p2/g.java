package p2;

import androidx.media3.decoder.DecoderInputBuffer;
import java.nio.ByteBuffer;

/* compiled from: BatchBuffer.java */
/* loaded from: classes.dex */
public final class g extends DecoderInputBuffer {

    /* renamed from: q, reason: collision with root package name */
    public long f27006q;

    /* renamed from: r, reason: collision with root package name */
    public int f27007r;

    /* renamed from: s, reason: collision with root package name */
    public int f27008s;

    public g() {
        super(2);
        this.f27008s = 32;
    }

    @Override // androidx.media3.decoder.DecoderInputBuffer
    public final void n() {
        super.n();
        this.f27007r = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
    
        if ((r0.remaining() + r3.position()) > 3072000) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0054 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(DecoderInputBuffer decoderInputBuffer) {
        boolean z10;
        boolean z11;
        ac.g.c(!decoderInputBuffer.l(1073741824));
        ac.g.c(!decoderInputBuffer.l(268435456));
        ac.g.c(!decoderInputBuffer.l(4));
        int i10 = this.f27007r;
        if (i10 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (i10 < this.f27008s && decoderInputBuffer.m() == m()) {
                ByteBuffer byteBuffer = decoderInputBuffer.f4390c;
                if (byteBuffer != null && (r3 = this.f4390c) != null) {
                }
            }
            z11 = false;
            if (z11) {
                return false;
            }
            int i11 = this.f27007r;
            this.f27007r = i11 + 1;
            if (i11 == 0) {
                this.f4392e = decoderInputBuffer.f4392e;
                if (decoderInputBuffer.l(1)) {
                    this.f14546a = 1;
                }
            }
            if (decoderInputBuffer.m()) {
                this.f14546a = Integer.MIN_VALUE;
            }
            ByteBuffer byteBuffer2 = decoderInputBuffer.f4390c;
            if (byteBuffer2 != null) {
                p(byteBuffer2.remaining());
                this.f4390c.put(byteBuffer2);
            }
            this.f27006q = decoderInputBuffer.f4392e;
            return true;
        }
        z11 = true;
        if (z11) {
        }
    }
}
