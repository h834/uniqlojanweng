package p2;

import android.media.MediaCodec;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: AsynchronousMediaCodecBufferEnqueuer.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: g, reason: collision with root package name */
    public static final ArrayDeque<a> f26981g = new ArrayDeque<>();
    public static final Object h = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final MediaCodec f26982a;

    /* renamed from: b, reason: collision with root package name */
    public final HandlerThread f26983b;

    /* renamed from: c, reason: collision with root package name */
    public d f26984c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicReference<RuntimeException> f26985d;

    /* renamed from: e, reason: collision with root package name */
    public final d2.d f26986e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f26987f;

    /* compiled from: AsynchronousMediaCodecBufferEnqueuer.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public int f26988a;

        /* renamed from: b, reason: collision with root package name */
        public int f26989b;

        /* renamed from: c, reason: collision with root package name */
        public int f26990c;

        /* renamed from: d, reason: collision with root package name */
        public final MediaCodec.CryptoInfo f26991d = new MediaCodec.CryptoInfo();

        /* renamed from: e, reason: collision with root package name */
        public long f26992e;

        /* renamed from: f, reason: collision with root package name */
        public int f26993f;
    }

    public e(MediaCodec mediaCodec, HandlerThread handlerThread) {
        d2.d dVar = new d2.d();
        this.f26982a = mediaCodec;
        this.f26983b = handlerThread;
        this.f26986e = dVar;
        this.f26985d = new AtomicReference<>();
    }

    public final void a() {
        if (this.f26987f) {
            try {
                d dVar = this.f26984c;
                dVar.getClass();
                dVar.removeCallbacksAndMessages(null);
                d2.d dVar2 = this.f26986e;
                synchronized (dVar2) {
                    dVar2.f11304a = false;
                }
                d dVar3 = this.f26984c;
                dVar3.getClass();
                dVar3.obtainMessage(2).sendToTarget();
                synchronized (dVar2) {
                    while (!dVar2.f11304a) {
                        dVar2.wait();
                    }
                }
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e10);
            }
        }
    }

    public final void b() {
        RuntimeException andSet = this.f26985d.getAndSet(null);
        if (andSet == null) {
        } else {
            throw andSet;
        }
    }
}
