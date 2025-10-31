package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.Surface;
import androidx.media3.exoplayer.mediacodec.c;
import d2.y;
import java.nio.ByteBuffer;
import mp.t;
import z2.b;

/* compiled from: SynchronousMediaCodecAdapter.java */
/* loaded from: classes.dex */
public final class f implements c {

    /* renamed from: a, reason: collision with root package name */
    public final MediaCodec f4870a;

    /* renamed from: b, reason: collision with root package name */
    public ByteBuffer[] f4871b;

    /* renamed from: c, reason: collision with root package name */
    public ByteBuffer[] f4872c;

    /* compiled from: SynchronousMediaCodecAdapter.java */
    /* loaded from: classes.dex */
    public static class a implements c.b {
        public static MediaCodec b(c.a aVar) {
            aVar.f4858a.getClass();
            String str = aVar.f4858a.f4863a;
            t.c("createCodec:" + str);
            MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
            t.o();
            return createByCodecName;
        }
    }

    public f(MediaCodec mediaCodec) {
        this.f4870a = mediaCodec;
        if (y.f11361a < 21) {
            this.f4871b = mediaCodec.getInputBuffers();
            this.f4872c = mediaCodec.getOutputBuffers();
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final void a() {
        this.f4871b = null;
        this.f4872c = null;
        this.f4870a.release();
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final void c(final c.InterfaceC0048c interfaceC0048c, Handler handler) {
        this.f4870a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: p2.k
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                androidx.media3.exoplayer.mediacodec.f.this.getClass();
                b.c cVar = (b.c) interfaceC0048c;
                cVar.getClass();
                if (y.f11361a < 30) {
                    Handler handler2 = cVar.f37892a;
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j10 >> 32), (int) j10));
                } else {
                    cVar.a(j10);
                }
            }
        }, handler);
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final MediaFormat d() {
        return this.f4870a.getOutputFormat();
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final void e(Bundle bundle) {
        this.f4870a.setParameters(bundle);
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final void f(int i10, long j10) {
        this.f4870a.releaseOutputBuffer(i10, j10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final void flush() {
        this.f4870a.flush();
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final int g() {
        return this.f4870a.dequeueInputBuffer(0L);
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final void h(int i10, g2.c cVar, long j10) {
        this.f4870a.queueSecureInputBuffer(i10, 0, cVar.f14554i, j10, 0);
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final int i(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            MediaCodec mediaCodec = this.f4870a;
            dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            if (dequeueOutputBuffer == -3 && y.f11361a < 21) {
                this.f4872c = mediaCodec.getOutputBuffers();
            }
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final void j(int i10, int i11, int i12, long j10) {
        this.f4870a.queueInputBuffer(i10, 0, i11, j10, i12);
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final void k(int i10, boolean z10) {
        this.f4870a.releaseOutputBuffer(i10, z10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final void l(int i10) {
        this.f4870a.setVideoScalingMode(i10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final ByteBuffer m(int i10) {
        if (y.f11361a >= 21) {
            return this.f4870a.getInputBuffer(i10);
        }
        return this.f4871b[i10];
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final void n(Surface surface) {
        this.f4870a.setOutputSurface(surface);
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final ByteBuffer o(int i10) {
        if (y.f11361a >= 21) {
            return this.f4870a.getOutputBuffer(i10);
        }
        return this.f4872c[i10];
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final void b() {
    }
}
