package p2;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;

/* compiled from: AsynchronousMediaCodecCallback.java */
/* loaded from: classes.dex */
public final class f extends MediaCodec.Callback {

    /* renamed from: b, reason: collision with root package name */
    public final HandlerThread f26995b;

    /* renamed from: c, reason: collision with root package name */
    public Handler f26996c;
    public MediaFormat h;

    /* renamed from: i, reason: collision with root package name */
    public MediaFormat f27001i;

    /* renamed from: j, reason: collision with root package name */
    public MediaCodec.CodecException f27002j;

    /* renamed from: k, reason: collision with root package name */
    public long f27003k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f27004l;

    /* renamed from: m, reason: collision with root package name */
    public IllegalStateException f27005m;

    /* renamed from: a, reason: collision with root package name */
    public final Object f26994a = new Object();

    /* renamed from: d, reason: collision with root package name */
    public final i f26997d = new i();

    /* renamed from: e, reason: collision with root package name */
    public final i f26998e = new i();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayDeque<MediaCodec.BufferInfo> f26999f = new ArrayDeque<>();

    /* renamed from: g, reason: collision with root package name */
    public final ArrayDeque<MediaFormat> f27000g = new ArrayDeque<>();

    public f(HandlerThread handlerThread) {
        this.f26995b = handlerThread;
    }

    public final void a() {
        ArrayDeque<MediaFormat> arrayDeque = this.f27000g;
        if (!arrayDeque.isEmpty()) {
            this.f27001i = arrayDeque.getLast();
        }
        i iVar = this.f26997d;
        iVar.f27012a = 0;
        iVar.f27013b = -1;
        iVar.f27014c = 0;
        i iVar2 = this.f26998e;
        iVar2.f27012a = 0;
        iVar2.f27013b = -1;
        iVar2.f27014c = 0;
        this.f26999f.clear();
        arrayDeque.clear();
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f26994a) {
            this.f27002j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i10) {
        synchronized (this.f26994a) {
            this.f26997d.a(i10);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f26994a) {
            MediaFormat mediaFormat = this.f27001i;
            if (mediaFormat != null) {
                this.f26998e.a(-2);
                this.f27000g.add(mediaFormat);
                this.f27001i = null;
            }
            this.f26998e.a(i10);
            this.f26999f.add(bufferInfo);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f26994a) {
            this.f26998e.a(-2);
            this.f27000g.add(mediaFormat);
            this.f27001i = null;
        }
    }
}
