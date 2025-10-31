package androidx.media3.exoplayer.mediacodec;

import ac.g;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.media3.exoplayer.mediacodec.c;
import d2.y;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.NoSuchElementException;
import mp.t;
import p2.e;
import p2.i;
import wd.r;
import z2.b;

/* compiled from: AsynchronousMediaCodecAdapter.java */
/* loaded from: classes.dex */
public final class a implements c {

    /* renamed from: a, reason: collision with root package name */
    public final MediaCodec f4850a;

    /* renamed from: b, reason: collision with root package name */
    public final p2.f f4851b;

    /* renamed from: c, reason: collision with root package name */
    public final p2.e f4852c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f4853d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f4854e;

    /* renamed from: f, reason: collision with root package name */
    public int f4855f = 0;

    /* compiled from: AsynchronousMediaCodecAdapter.java */
    /* renamed from: androidx.media3.exoplayer.mediacodec.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0047a implements c.b {

        /* renamed from: a, reason: collision with root package name */
        public final r<HandlerThread> f4856a;

        /* renamed from: b, reason: collision with root package name */
        public final r<HandlerThread> f4857b;

        public C0047a(final int i10) {
            r<HandlerThread> rVar = new r() { // from class: p2.b
                @Override // wd.r
                public final Object get() {
                    return new HandlerThread(androidx.media3.exoplayer.mediacodec.a.q(i10, "ExoPlayer:MediaCodecAsyncAdapter:"));
                }
            };
            r<HandlerThread> rVar2 = new r() { // from class: p2.c
                @Override // wd.r
                public final Object get() {
                    return new HandlerThread(androidx.media3.exoplayer.mediacodec.a.q(i10, "ExoPlayer:MediaCodecQueueingThread:"));
                }
            };
            this.f4856a = rVar;
            this.f4857b = rVar2;
        }

        @Override // androidx.media3.exoplayer.mediacodec.c.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final a a(c.a aVar) {
            MediaCodec mediaCodec;
            a aVar2;
            String str = aVar.f4858a.f4863a;
            a aVar3 = null;
            try {
                t.c("createCodec:" + str);
                mediaCodec = MediaCodec.createByCodecName(str);
                try {
                    aVar2 = new a(mediaCodec, this.f4856a.get(), this.f4857b.get(), false);
                } catch (Exception e10) {
                    e = e10;
                }
                try {
                    t.o();
                    a.p(aVar2, aVar.f4859b, aVar.f4861d, aVar.f4862e);
                    return aVar2;
                } catch (Exception e11) {
                    e = e11;
                    aVar3 = aVar2;
                    if (aVar3 == null) {
                        if (mediaCodec != null) {
                            mediaCodec.release();
                        }
                    } else {
                        aVar3.a();
                    }
                    throw e;
                }
            } catch (Exception e12) {
                e = e12;
                mediaCodec = null;
            }
        }
    }

    public a(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2, boolean z10) {
        this.f4850a = mediaCodec;
        this.f4851b = new p2.f(handlerThread);
        this.f4852c = new p2.e(mediaCodec, handlerThread2);
        this.f4853d = z10;
    }

    public static void p(a aVar, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto) {
        boolean z10;
        p2.f fVar = aVar.f4851b;
        if (fVar.f26996c == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        g.i(z10);
        HandlerThread handlerThread = fVar.f26995b;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = aVar.f4850a;
        mediaCodec.setCallback(fVar, handler);
        fVar.f26996c = handler;
        t.c("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, 0);
        t.o();
        p2.e eVar = aVar.f4852c;
        if (!eVar.f26987f) {
            HandlerThread handlerThread2 = eVar.f26983b;
            handlerThread2.start();
            eVar.f26984c = new p2.d(eVar, handlerThread2.getLooper());
            eVar.f26987f = true;
        }
        t.c("startCodec");
        mediaCodec.start();
        t.o();
        aVar.f4855f = 1;
    }

    public static String q(int i10, String str) {
        StringBuilder sb2 = new StringBuilder(str);
        if (i10 == 1) {
            sb2.append("Audio");
        } else if (i10 == 2) {
            sb2.append("Video");
        } else {
            sb2.append("Unknown(");
            sb2.append(i10);
            sb2.append(")");
        }
        return sb2.toString();
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final void a() {
        try {
            if (this.f4855f == 1) {
                p2.e eVar = this.f4852c;
                if (eVar.f26987f) {
                    eVar.a();
                    eVar.f26983b.quit();
                }
                eVar.f26987f = false;
                p2.f fVar = this.f4851b;
                synchronized (fVar.f26994a) {
                    fVar.f27004l = true;
                    fVar.f26995b.quit();
                    fVar.a();
                }
            }
            this.f4855f = 2;
        } finally {
            if (!this.f4854e) {
                this.f4850a.release();
                this.f4854e = true;
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final void c(final c.InterfaceC0048c interfaceC0048c, Handler handler) {
        r();
        this.f4850a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: p2.a
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                androidx.media3.exoplayer.mediacodec.a.this.getClass();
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
        MediaFormat mediaFormat;
        p2.f fVar = this.f4851b;
        synchronized (fVar.f26994a) {
            mediaFormat = fVar.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final void e(Bundle bundle) {
        r();
        this.f4850a.setParameters(bundle);
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final void f(int i10, long j10) {
        this.f4850a.releaseOutputBuffer(i10, j10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final void flush() {
        this.f4852c.a();
        this.f4850a.flush();
        p2.f fVar = this.f4851b;
        synchronized (fVar.f26994a) {
            fVar.f27003k++;
            Handler handler = fVar.f26996c;
            int i10 = y.f11361a;
            handler.post(new androidx.activity.e(fVar, 6));
        }
        this.f4850a.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f A[Catch: all -> 0x0056, DONT_GENERATE, TryCatch #0 {, blocks: (B:4:0x000a, B:6:0x0014, B:12:0x001f, B:16:0x0021, B:18:0x0026, B:20:0x002a, B:25:0x0046, B:27:0x0036, B:28:0x0048, B:29:0x004d, B:30:0x004e, B:31:0x0050, B:32:0x0051, B:33:0x0053), top: B:3:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0021 A[Catch: all -> 0x0056, TryCatch #0 {, blocks: (B:4:0x000a, B:6:0x0014, B:12:0x001f, B:16:0x0021, B:18:0x0026, B:20:0x002a, B:25:0x0046, B:27:0x0036, B:28:0x0048, B:29:0x004d, B:30:0x004e, B:31:0x0050, B:32:0x0051, B:33:0x0053), top: B:3:0x000a }] */
    @Override // androidx.media3.exoplayer.mediacodec.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int g() {
        boolean z10;
        int i10;
        this.f4852c.b();
        p2.f fVar = this.f4851b;
        synchronized (fVar.f26994a) {
            boolean z11 = false;
            if (fVar.f27003k <= 0 && !fVar.f27004l) {
                z10 = false;
                i10 = -1;
                if (z10) {
                    IllegalStateException illegalStateException = fVar.f27005m;
                    if (illegalStateException == null) {
                        MediaCodec.CodecException codecException = fVar.f27002j;
                        if (codecException == null) {
                            i iVar = fVar.f26997d;
                            int i11 = iVar.f27014c;
                            if (i11 == 0) {
                                z11 = true;
                            }
                            if (!z11) {
                                if (i11 != 0) {
                                    int[] iArr = iVar.f27015d;
                                    int i12 = iVar.f27012a;
                                    int i13 = iArr[i12];
                                    iVar.f27012a = iVar.f27016e & (i12 + 1);
                                    iVar.f27014c = i11 - 1;
                                    i10 = i13;
                                } else {
                                    throw new NoSuchElementException();
                                }
                            }
                        } else {
                            fVar.f27002j = null;
                            throw codecException;
                        }
                    } else {
                        fVar.f27005m = null;
                        throw illegalStateException;
                    }
                }
            }
            z10 = true;
            i10 = -1;
            if (z10) {
            }
        }
        return i10;
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final void h(int i10, g2.c cVar, long j10) {
        e.a removeFirst;
        p2.e eVar = this.f4852c;
        eVar.b();
        ArrayDeque<e.a> arrayDeque = p2.e.f26981g;
        synchronized (arrayDeque) {
            if (arrayDeque.isEmpty()) {
                removeFirst = new e.a();
            } else {
                removeFirst = arrayDeque.removeFirst();
            }
        }
        removeFirst.f26988a = i10;
        removeFirst.f26989b = 0;
        removeFirst.f26990c = 0;
        removeFirst.f26992e = j10;
        removeFirst.f26993f = 0;
        int i11 = cVar.f14552f;
        MediaCodec.CryptoInfo cryptoInfo = removeFirst.f26991d;
        cryptoInfo.numSubSamples = i11;
        int[] iArr = cVar.f14550d;
        int[] iArr2 = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArr2 != null && iArr2.length >= iArr.length) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            } else {
                iArr2 = Arrays.copyOf(iArr, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArr2;
        int[] iArr3 = cVar.f14551e;
        int[] iArr4 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr3 != null) {
            if (iArr4 != null && iArr4.length >= iArr3.length) {
                System.arraycopy(iArr3, 0, iArr4, 0, iArr3.length);
            } else {
                iArr4 = Arrays.copyOf(iArr3, iArr3.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArr4;
        byte[] bArr = cVar.f14548b;
        byte[] bArr2 = cryptoInfo.key;
        if (bArr != null) {
            if (bArr2 != null && bArr2.length >= bArr.length) {
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            } else {
                bArr2 = Arrays.copyOf(bArr, bArr.length);
            }
        }
        bArr2.getClass();
        cryptoInfo.key = bArr2;
        byte[] bArr3 = cVar.f14547a;
        byte[] bArr4 = cryptoInfo.iv;
        if (bArr3 != null) {
            if (bArr4 != null && bArr4.length >= bArr3.length) {
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
            } else {
                bArr4 = Arrays.copyOf(bArr3, bArr3.length);
            }
        }
        bArr4.getClass();
        cryptoInfo.iv = bArr4;
        cryptoInfo.mode = cVar.f14549c;
        if (y.f11361a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(cVar.f14553g, cVar.h));
        }
        eVar.f26984c.obtainMessage(1, removeFirst).sendToTarget();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f A[Catch: all -> 0x0080, DONT_GENERATE, TryCatch #0 {, blocks: (B:4:0x000a, B:6:0x0014, B:12:0x001f, B:16:0x0021, B:18:0x0026, B:20:0x002a, B:24:0x0033, B:28:0x0037, B:30:0x0048, B:31:0x006f, B:36:0x0065, B:37:0x0072, B:38:0x0077, B:39:0x0078, B:40:0x007a, B:41:0x007b, B:42:0x007d), top: B:3:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0021 A[Catch: all -> 0x0080, TryCatch #0 {, blocks: (B:4:0x000a, B:6:0x0014, B:12:0x001f, B:16:0x0021, B:18:0x0026, B:20:0x002a, B:24:0x0033, B:28:0x0037, B:30:0x0048, B:31:0x006f, B:36:0x0065, B:37:0x0072, B:38:0x0077, B:39:0x0078, B:40:0x007a, B:41:0x007b, B:42:0x007d), top: B:3:0x000a }] */
    @Override // androidx.media3.exoplayer.mediacodec.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i(MediaCodec.BufferInfo bufferInfo) {
        boolean z10;
        this.f4852c.b();
        p2.f fVar = this.f4851b;
        synchronized (fVar.f26994a) {
            boolean z11 = false;
            if (fVar.f27003k <= 0 && !fVar.f27004l) {
                z10 = false;
                if (!z10) {
                    return -1;
                }
                IllegalStateException illegalStateException = fVar.f27005m;
                if (illegalStateException == null) {
                    MediaCodec.CodecException codecException = fVar.f27002j;
                    if (codecException == null) {
                        i iVar = fVar.f26998e;
                        int i10 = iVar.f27014c;
                        if (i10 == 0) {
                            z11 = true;
                        }
                        if (z11) {
                            return -1;
                        }
                        if (i10 != 0) {
                            int[] iArr = iVar.f27015d;
                            int i11 = iVar.f27012a;
                            int i12 = iArr[i11];
                            iVar.f27012a = iVar.f27016e & (i11 + 1);
                            iVar.f27014c = i10 - 1;
                            if (i12 >= 0) {
                                g.j(fVar.h);
                                MediaCodec.BufferInfo remove = fVar.f26999f.remove();
                                bufferInfo.set(remove.offset, remove.size, remove.presentationTimeUs, remove.flags);
                            } else if (i12 == -2) {
                                fVar.h = fVar.f27000g.remove();
                            }
                            return i12;
                        }
                        throw new NoSuchElementException();
                    }
                    fVar.f27002j = null;
                    throw codecException;
                }
                fVar.f27005m = null;
                throw illegalStateException;
            }
            z10 = true;
            if (!z10) {
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final void j(int i10, int i11, int i12, long j10) {
        e.a removeFirst;
        p2.e eVar = this.f4852c;
        eVar.b();
        ArrayDeque<e.a> arrayDeque = p2.e.f26981g;
        synchronized (arrayDeque) {
            if (arrayDeque.isEmpty()) {
                removeFirst = new e.a();
            } else {
                removeFirst = arrayDeque.removeFirst();
            }
        }
        removeFirst.f26988a = i10;
        removeFirst.f26989b = 0;
        removeFirst.f26990c = i11;
        removeFirst.f26992e = j10;
        removeFirst.f26993f = i12;
        p2.d dVar = eVar.f26984c;
        int i13 = y.f11361a;
        dVar.obtainMessage(0, removeFirst).sendToTarget();
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final void k(int i10, boolean z10) {
        this.f4850a.releaseOutputBuffer(i10, z10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final void l(int i10) {
        r();
        this.f4850a.setVideoScalingMode(i10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final ByteBuffer m(int i10) {
        return this.f4850a.getInputBuffer(i10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final void n(Surface surface) {
        r();
        this.f4850a.setOutputSurface(surface);
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final ByteBuffer o(int i10) {
        return this.f4850a.getOutputBuffer(i10);
    }

    public final void r() {
        if (this.f4853d) {
            try {
                p2.e eVar = this.f4852c;
                d2.d dVar = eVar.f26986e;
                synchronized (dVar) {
                    dVar.f11304a = false;
                }
                p2.d dVar2 = eVar.f26984c;
                dVar2.getClass();
                dVar2.obtainMessage(2).sendToTarget();
                synchronized (dVar) {
                    while (!dVar.f11304a) {
                        dVar.wait();
                    }
                }
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e10);
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.c
    public final void b() {
    }
}
