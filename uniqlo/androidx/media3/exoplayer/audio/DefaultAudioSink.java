package androidx.media3.exoplayer.audio;

import a2.n;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.o;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.a;
import androidx.media3.exoplayer.audio.b;
import androidx.media3.exoplayer.audio.c;
import androidx.media3.exoplayer.audio.d;
import b3.z;
import d2.x;
import d2.y;
import h2.e1;
import i.q;
import i2.i0;
import j2.g;
import j2.l;
import j2.m;
import j2.p;
import java.lang.reflect.Method;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class DefaultAudioSink implements AudioSink {

    /* renamed from: d0, reason: collision with root package name */
    public static final Object f4409d0 = new Object();
    public static ExecutorService e0;

    /* renamed from: f0, reason: collision with root package name */
    public static int f4410f0;
    public int A;
    public long B;
    public long C;
    public long D;
    public long E;
    public int F;
    public boolean G;
    public boolean H;
    public long I;
    public float J;
    public AudioProcessor[] K;
    public ByteBuffer[] L;
    public ByteBuffer M;
    public int N;
    public ByteBuffer O;
    public byte[] P;
    public int Q;
    public int R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public int W;
    public a2.f X;
    public c Y;
    public boolean Z;

    /* renamed from: a, reason: collision with root package name */
    public final j2.a f4411a;

    /* renamed from: a0, reason: collision with root package name */
    public long f4412a0;

    /* renamed from: b, reason: collision with root package name */
    public final b2.a f4413b;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f4414b0;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f4415c;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f4416c0;

    /* renamed from: d, reason: collision with root package name */
    public final j2.i f4417d;

    /* renamed from: e, reason: collision with root package name */
    public final p f4418e;

    /* renamed from: f, reason: collision with root package name */
    public final AudioProcessor[] f4419f;

    /* renamed from: g, reason: collision with root package name */
    public final AudioProcessor[] f4420g;
    public final d2.d h;

    /* renamed from: i, reason: collision with root package name */
    public final androidx.media3.exoplayer.audio.b f4421i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayDeque<h> f4422j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f4423k;

    /* renamed from: l, reason: collision with root package name */
    public final int f4424l;

    /* renamed from: m, reason: collision with root package name */
    public k f4425m;

    /* renamed from: n, reason: collision with root package name */
    public final i<AudioSink.InitializationException> f4426n;

    /* renamed from: o, reason: collision with root package name */
    public final i<AudioSink.WriteException> f4427o;

    /* renamed from: p, reason: collision with root package name */
    public final androidx.media3.exoplayer.audio.c f4428p;

    /* renamed from: q, reason: collision with root package name */
    public i0 f4429q;

    /* renamed from: r, reason: collision with root package name */
    public AudioSink.a f4430r;

    /* renamed from: s, reason: collision with root package name */
    public f f4431s;

    /* renamed from: t, reason: collision with root package name */
    public f f4432t;
    public AudioTrack u;

    /* renamed from: v, reason: collision with root package name */
    public androidx.media3.common.b f4433v;

    /* renamed from: w, reason: collision with root package name */
    public h f4434w;

    /* renamed from: x, reason: collision with root package name */
    public h f4435x;

    /* renamed from: y, reason: collision with root package name */
    public o f4436y;

    /* renamed from: z, reason: collision with root package name */
    public ByteBuffer f4437z;

    /* loaded from: classes.dex */
    public static final class InvalidAudioTrackTimestampException extends RuntimeException {
        public InvalidAudioTrackTimestampException() {
            throw null;
        }
    }

    /* loaded from: classes.dex */
    public static final class a {
        public static void a(AudioTrack audioTrack, c cVar) {
            AudioDeviceInfo audioDeviceInfo;
            if (cVar == null) {
                audioDeviceInfo = null;
            } else {
                audioDeviceInfo = cVar.f4438a;
            }
            audioTrack.setPreferredDevice(audioDeviceInfo);
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public static void a(AudioTrack audioTrack, i0 i0Var) {
            LogSessionId logSessionId;
            boolean equals;
            i0.a aVar = i0Var.f16847a;
            aVar.getClass();
            logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
            LogSessionId logSessionId2 = aVar.f16849a;
            equals = logSessionId2.equals(logSessionId);
            if (!equals) {
                audioTrack.setLogSessionId(logSessionId2);
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final AudioDeviceInfo f4438a;

        public c(AudioDeviceInfo audioDeviceInfo) {
            this.f4438a = audioDeviceInfo;
        }
    }

    /* loaded from: classes.dex */
    public interface d {

        /* renamed from: a, reason: collision with root package name */
        public static final androidx.media3.exoplayer.audio.c f4439a = new androidx.media3.exoplayer.audio.c(new c.a());
    }

    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: b, reason: collision with root package name */
        public g f4441b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f4442c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f4443d;

        /* renamed from: a, reason: collision with root package name */
        public j2.a f4440a = j2.a.f17673c;

        /* renamed from: e, reason: collision with root package name */
        public int f4444e = 0;

        /* renamed from: f, reason: collision with root package name */
        public final androidx.media3.exoplayer.audio.c f4445f = d.f4439a;
    }

    /* loaded from: classes.dex */
    public static final class f {

        /* renamed from: a, reason: collision with root package name */
        public final androidx.media3.common.i f4446a;

        /* renamed from: b, reason: collision with root package name */
        public final int f4447b;

        /* renamed from: c, reason: collision with root package name */
        public final int f4448c;

        /* renamed from: d, reason: collision with root package name */
        public final int f4449d;

        /* renamed from: e, reason: collision with root package name */
        public final int f4450e;

        /* renamed from: f, reason: collision with root package name */
        public final int f4451f;

        /* renamed from: g, reason: collision with root package name */
        public final int f4452g;
        public final int h;

        /* renamed from: i, reason: collision with root package name */
        public final AudioProcessor[] f4453i;

        public f(androidx.media3.common.i iVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, AudioProcessor[] audioProcessorArr) {
            this.f4446a = iVar;
            this.f4447b = i10;
            this.f4448c = i11;
            this.f4449d = i12;
            this.f4450e = i13;
            this.f4451f = i14;
            this.f4452g = i15;
            this.h = i16;
            this.f4453i = audioProcessorArr;
        }

        public static AudioAttributes c(androidx.media3.common.b bVar, boolean z10) {
            if (z10) {
                return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
            }
            return bVar.a().f3913a;
        }

        public final AudioTrack a(boolean z10, androidx.media3.common.b bVar, int i10) {
            boolean z11;
            boolean z12;
            int i11 = this.f4448c;
            try {
                AudioTrack b9 = b(z10, bVar, i10);
                int state = b9.getState();
                if (state == 1) {
                    return b9;
                }
                try {
                    b9.release();
                } catch (Exception unused) {
                }
                int i12 = this.f4450e;
                int i13 = this.f4451f;
                int i14 = this.h;
                androidx.media3.common.i iVar = this.f4446a;
                if (i11 == 1) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                throw new AudioSink.InitializationException(state, i12, i13, i14, iVar, z12, null);
            } catch (IllegalArgumentException | UnsupportedOperationException e10) {
                int i15 = this.f4450e;
                int i16 = this.f4451f;
                int i17 = this.h;
                androidx.media3.common.i iVar2 = this.f4446a;
                if (i11 == 1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                throw new AudioSink.InitializationException(0, i15, i16, i17, iVar2, z11, e10);
            }
        }

        public final AudioTrack b(boolean z10, androidx.media3.common.b bVar, int i10) {
            AudioTrack.Builder offloadedPlayback;
            int i11 = y.f11361a;
            int i12 = this.f4452g;
            int i13 = this.f4451f;
            int i14 = this.f4450e;
            if (i11 >= 29) {
                AudioTrack.Builder audioFormat = new AudioTrack.Builder().setAudioAttributes(c(bVar, z10)).setAudioFormat(DefaultAudioSink.x(i14, i13, i12));
                boolean z11 = true;
                AudioTrack.Builder sessionId = audioFormat.setTransferMode(1).setBufferSizeInBytes(this.h).setSessionId(i10);
                if (this.f4448c != 1) {
                    z11 = false;
                }
                offloadedPlayback = sessionId.setOffloadedPlayback(z11);
                return offloadedPlayback.build();
            }
            if (i11 >= 21) {
                return new AudioTrack(c(bVar, z10), DefaultAudioSink.x(i14, i13, i12), this.h, 1, i10);
            }
            int y10 = y.y(bVar.f3909c);
            if (i10 == 0) {
                return new AudioTrack(y10, this.f4450e, this.f4451f, this.f4452g, this.h, 1);
            }
            return new AudioTrack(y10, this.f4450e, this.f4451f, this.f4452g, this.h, 1, i10);
        }
    }

    /* loaded from: classes.dex */
    public static class g implements b2.a {

        /* renamed from: a, reason: collision with root package name */
        public final AudioProcessor[] f4454a;

        /* renamed from: b, reason: collision with root package name */
        public final m f4455b;

        /* renamed from: c, reason: collision with root package name */
        public final j2.o f4456c;

        public g(AudioProcessor... audioProcessorArr) {
            m mVar = new m();
            j2.o oVar = new j2.o();
            AudioProcessor[] audioProcessorArr2 = new AudioProcessor[audioProcessorArr.length + 2];
            this.f4454a = audioProcessorArr2;
            System.arraycopy(audioProcessorArr, 0, audioProcessorArr2, 0, audioProcessorArr.length);
            this.f4455b = mVar;
            this.f4456c = oVar;
            audioProcessorArr2[audioProcessorArr.length] = mVar;
            audioProcessorArr2[audioProcessorArr.length + 1] = oVar;
        }
    }

    /* loaded from: classes.dex */
    public static final class h {

        /* renamed from: a, reason: collision with root package name */
        public final o f4457a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f4458b;

        /* renamed from: c, reason: collision with root package name */
        public final long f4459c;

        /* renamed from: d, reason: collision with root package name */
        public final long f4460d;

        public h(o oVar, boolean z10, long j10, long j11) {
            this.f4457a = oVar;
            this.f4458b = z10;
            this.f4459c = j10;
            this.f4460d = j11;
        }
    }

    /* loaded from: classes.dex */
    public static final class i<T extends Exception> {

        /* renamed from: a, reason: collision with root package name */
        public T f4461a;

        /* renamed from: b, reason: collision with root package name */
        public long f4462b;

        public final void a(T t7) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f4461a == null) {
                this.f4461a = t7;
                this.f4462b = 100 + elapsedRealtime;
            }
            if (elapsedRealtime >= this.f4462b) {
                T t10 = this.f4461a;
                if (t10 != t7) {
                    t10.addSuppressed(t7);
                }
                T t11 = this.f4461a;
                this.f4461a = null;
                throw t11;
            }
        }
    }

    /* loaded from: classes.dex */
    public final class j implements b.a {
        public j() {
        }

        @Override // androidx.media3.exoplayer.audio.b.a
        public final void a(final long j10) {
            final a.C0041a c0041a;
            Handler handler;
            AudioSink.a aVar = DefaultAudioSink.this.f4430r;
            if (aVar != null && (handler = (c0041a = androidx.media3.exoplayer.audio.d.this.L0).f4468a) != null) {
                handler.post(new Runnable() { // from class: j2.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.C0041a c0041a2 = a.C0041a.this;
                        c0041a2.getClass();
                        int i10 = y.f11361a;
                        c0041a2.f4469b.o(j10);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.audio.b.a
        public final void b(final int i10, final long j10) {
            DefaultAudioSink defaultAudioSink = DefaultAudioSink.this;
            if (defaultAudioSink.f4430r != null) {
                final long elapsedRealtime = SystemClock.elapsedRealtime() - defaultAudioSink.f4412a0;
                final a.C0041a c0041a = androidx.media3.exoplayer.audio.d.this.L0;
                Handler handler = c0041a.f4468a;
                if (handler != null) {
                    handler.post(new Runnable() { // from class: j2.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i11 = i10;
                            long j11 = j10;
                            long j12 = elapsedRealtime;
                            androidx.media3.exoplayer.audio.a aVar = a.C0041a.this.f4469b;
                            int i12 = y.f11361a;
                            aVar.i(j11, i11, j12);
                        }
                    });
                }
            }
        }

        @Override // androidx.media3.exoplayer.audio.b.a
        public final void c(long j10) {
            d2.k.f("DefaultAudioSink", "Ignoring impossibly large audio latency: " + j10);
        }

        @Override // androidx.media3.exoplayer.audio.b.a
        public final void d(long j10, long j11, long j12, long j13) {
            StringBuilder sb2 = new StringBuilder("Spurious audio timestamp (frame position mismatch): ");
            sb2.append(j10);
            sb2.append(", ");
            sb2.append(j11);
            sb2.append(", ");
            sb2.append(j12);
            sb2.append(", ");
            sb2.append(j13);
            sb2.append(", ");
            DefaultAudioSink defaultAudioSink = DefaultAudioSink.this;
            sb2.append(defaultAudioSink.z());
            sb2.append(", ");
            sb2.append(defaultAudioSink.A());
            String sb3 = sb2.toString();
            Object obj = DefaultAudioSink.f4409d0;
            d2.k.f("DefaultAudioSink", sb3);
        }

        @Override // androidx.media3.exoplayer.audio.b.a
        public final void e(long j10, long j11, long j12, long j13) {
            StringBuilder sb2 = new StringBuilder("Spurious audio timestamp (system clock mismatch): ");
            sb2.append(j10);
            sb2.append(", ");
            sb2.append(j11);
            sb2.append(", ");
            sb2.append(j12);
            sb2.append(", ");
            sb2.append(j13);
            sb2.append(", ");
            DefaultAudioSink defaultAudioSink = DefaultAudioSink.this;
            sb2.append(defaultAudioSink.z());
            sb2.append(", ");
            sb2.append(defaultAudioSink.A());
            String sb3 = sb2.toString();
            Object obj = DefaultAudioSink.f4409d0;
            d2.k.f("DefaultAudioSink", sb3);
        }
    }

    /* loaded from: classes.dex */
    public final class k {

        /* renamed from: a, reason: collision with root package name */
        public final Handler f4464a = new Handler(Looper.myLooper());

        /* renamed from: b, reason: collision with root package name */
        public final a f4465b = new a();

        /* loaded from: classes.dex */
        public class a extends AudioTrack.StreamEventCallback {
            public a() {
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public final void onDataRequest(AudioTrack audioTrack, int i10) {
                DefaultAudioSink defaultAudioSink;
                AudioSink.a aVar;
                e1.a aVar2;
                if (audioTrack.equals(DefaultAudioSink.this.u) && (aVar = (defaultAudioSink = DefaultAudioSink.this).f4430r) != null && defaultAudioSink.U && (aVar2 = androidx.media3.exoplayer.audio.d.this.V0) != null) {
                    aVar2.b();
                }
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public final void onTearDown(AudioTrack audioTrack) {
                DefaultAudioSink defaultAudioSink;
                AudioSink.a aVar;
                e1.a aVar2;
                if (audioTrack.equals(DefaultAudioSink.this.u) && (aVar = (defaultAudioSink = DefaultAudioSink.this).f4430r) != null && defaultAudioSink.U && (aVar2 = androidx.media3.exoplayer.audio.d.this.V0) != null) {
                    aVar2.b();
                }
            }
        }

        public k() {
        }
    }

    public DefaultAudioSink(e eVar) {
        boolean z10;
        boolean z11;
        int i10;
        this.f4411a = eVar.f4440a;
        g gVar = eVar.f4441b;
        this.f4413b = gVar;
        int i11 = y.f11361a;
        if (i11 >= 21 && eVar.f4442c) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f4415c = z10;
        if (i11 >= 23 && eVar.f4443d) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f4423k = z11;
        if (i11 >= 29) {
            i10 = eVar.f4444e;
        } else {
            i10 = 0;
        }
        this.f4424l = i10;
        this.f4428p = eVar.f4445f;
        d2.d dVar = new d2.d(0);
        this.h = dVar;
        dVar.a();
        this.f4421i = new androidx.media3.exoplayer.audio.b(new j());
        j2.i iVar = new j2.i();
        this.f4417d = iVar;
        p pVar = new p();
        this.f4418e = pVar;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new l(), iVar, pVar);
        Collections.addAll(arrayList, gVar.f4454a);
        this.f4419f = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[0]);
        this.f4420g = new AudioProcessor[]{new j2.k()};
        this.J = 1.0f;
        this.f4433v = androidx.media3.common.b.f3906i;
        this.W = 0;
        this.X = new a2.f();
        o oVar = o.f4179d;
        this.f4435x = new h(oVar, false, 0L, 0L);
        this.f4436y = oVar;
        this.R = -1;
        this.K = new AudioProcessor[0];
        this.L = new ByteBuffer[0];
        this.f4422j = new ArrayDeque<>();
        this.f4426n = new i<>();
        this.f4427o = new i<>();
    }

    public static boolean D(AudioTrack audioTrack) {
        boolean isOffloadedPlayback;
        if (y.f11361a >= 29) {
            isOffloadedPlayback = audioTrack.isOffloadedPlayback();
            if (isOffloadedPlayback) {
                return true;
            }
        }
        return false;
    }

    public static AudioFormat x(int i10, int i11, int i12) {
        return new AudioFormat.Builder().setSampleRate(i10).setChannelMask(i11).setEncoding(i12).build();
    }

    public final long A() {
        if (this.f4432t.f4448c == 0) {
            return this.D / r0.f4449d;
        }
        return this.E;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean B() {
        boolean z10;
        AudioTrack a10;
        boolean z11;
        i0 i0Var;
        d2.d dVar = this.h;
        synchronized (dVar) {
            z10 = dVar.f11304a;
        }
        boolean z12 = false;
        if (!z10) {
            return false;
        }
        try {
            f fVar = this.f4432t;
            fVar.getClass();
            try {
                a10 = fVar.a(this.Z, this.f4433v, this.W);
            } catch (AudioSink.InitializationException e10) {
                AudioSink.a aVar = this.f4430r;
                if (aVar != null) {
                    ((d.b) aVar).a(e10);
                }
                throw e10;
            }
        } catch (AudioSink.InitializationException e11) {
            f fVar2 = this.f4432t;
            if (fVar2.h > 1000000) {
                f fVar3 = new f(fVar2.f4446a, fVar2.f4447b, fVar2.f4448c, fVar2.f4449d, fVar2.f4450e, fVar2.f4451f, fVar2.f4452g, 1000000, fVar2.f4453i);
                try {
                    try {
                        a10 = fVar3.a(this.Z, this.f4433v, this.W);
                        this.f4432t = fVar3;
                    } catch (AudioSink.InitializationException e12) {
                        AudioSink.a aVar2 = this.f4430r;
                        if (aVar2 != null) {
                            ((d.b) aVar2).a(e12);
                        }
                        throw e12;
                    }
                } catch (AudioSink.InitializationException e13) {
                    e11.addSuppressed(e13);
                    if (this.f4432t.f4448c == 1) {
                        z12 = true;
                    }
                    if (!z12) {
                        this.f4414b0 = true;
                        throw e11;
                    }
                    throw e11;
                }
            }
            if (this.f4432t.f4448c == 1) {
            }
            if (!z12) {
            }
        }
        this.u = a10;
        if (D(a10)) {
            AudioTrack audioTrack = this.u;
            if (this.f4425m == null) {
                this.f4425m = new k();
            }
            k kVar = this.f4425m;
            Handler handler = kVar.f4464a;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new j2.j(handler), kVar.f4465b);
            if (this.f4424l != 3) {
                AudioTrack audioTrack2 = this.u;
                androidx.media3.common.i iVar = this.f4432t.f4446a;
                audioTrack2.setOffloadDelayPadding(iVar.J, iVar.K);
            }
        }
        int i10 = y.f11361a;
        if (i10 >= 31 && (i0Var = this.f4429q) != null) {
            b.a(this.u, i0Var);
        }
        this.W = this.u.getAudioSessionId();
        androidx.media3.exoplayer.audio.b bVar = this.f4421i;
        AudioTrack audioTrack3 = this.u;
        f fVar4 = this.f4432t;
        if (fVar4.f4448c == 2) {
            z11 = true;
        } else {
            z11 = false;
        }
        bVar.d(audioTrack3, z11, fVar4.f4452g, fVar4.f4449d, fVar4.h);
        J();
        int i11 = this.X.f145a;
        if (i11 != 0) {
            this.u.attachAuxEffect(i11);
            this.u.setAuxEffectSendLevel(this.X.f146b);
        }
        c cVar = this.Y;
        if (cVar != null && i10 >= 23) {
            a.a(this.u, cVar);
        }
        this.H = true;
        return true;
    }

    public final boolean C() {
        if (this.u != null) {
            return true;
        }
        return false;
    }

    public final void E() {
        if (!this.T) {
            this.T = true;
            long A = A();
            androidx.media3.exoplayer.audio.b bVar = this.f4421i;
            bVar.A = bVar.a();
            bVar.f4492y = SystemClock.elapsedRealtime() * 1000;
            bVar.B = A;
            this.u.stop();
            this.A = 0;
        }
    }

    public final void F(long j10) {
        ByteBuffer byteBuffer;
        int length = this.K.length;
        int i10 = length;
        while (i10 >= 0) {
            if (i10 > 0) {
                byteBuffer = this.L[i10 - 1];
            } else {
                byteBuffer = this.M;
                if (byteBuffer == null) {
                    byteBuffer = AudioProcessor.f3900a;
                }
            }
            if (i10 == length) {
                M(byteBuffer, j10);
            } else {
                AudioProcessor audioProcessor = this.K[i10];
                if (i10 > this.R) {
                    audioProcessor.e(byteBuffer);
                }
                ByteBuffer d5 = audioProcessor.d();
                this.L[i10] = d5;
                if (d5.hasRemaining()) {
                    i10++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i10--;
            }
        }
    }

    public final void G() {
        this.B = 0L;
        this.C = 0L;
        this.D = 0L;
        this.E = 0L;
        int i10 = 0;
        this.f4416c0 = false;
        this.F = 0;
        this.f4435x = new h(y().f4457a, y().f4458b, 0L, 0L);
        this.I = 0L;
        this.f4434w = null;
        this.f4422j.clear();
        this.M = null;
        this.N = 0;
        this.O = null;
        this.T = false;
        this.S = false;
        this.R = -1;
        this.f4437z = null;
        this.A = 0;
        this.f4418e.f17768o = 0L;
        while (true) {
            AudioProcessor[] audioProcessorArr = this.K;
            if (i10 < audioProcessorArr.length) {
                AudioProcessor audioProcessor = audioProcessorArr[i10];
                audioProcessor.flush();
                this.L[i10] = audioProcessor.d();
                i10++;
            } else {
                return;
            }
        }
    }

    public final void H(o oVar, boolean z10) {
        h y10 = y();
        if (!oVar.equals(y10.f4457a) || z10 != y10.f4458b) {
            h hVar = new h(oVar, z10, -9223372036854775807L, -9223372036854775807L);
            if (C()) {
                this.f4434w = hVar;
            } else {
                this.f4435x = hVar;
            }
        }
    }

    public final void I(o oVar) {
        if (C()) {
            try {
                this.u.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(oVar.f4180a).setPitch(oVar.f4181b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e10) {
                d2.k.g("DefaultAudioSink", "Failed to set playback params", e10);
            }
            oVar = new o(this.u.getPlaybackParams().getSpeed(), this.u.getPlaybackParams().getPitch());
            androidx.media3.exoplayer.audio.b bVar = this.f4421i;
            bVar.f4478j = oVar.f4180a;
            j2.g gVar = bVar.f4475f;
            if (gVar != null) {
                gVar.a();
            }
            bVar.c();
        }
        this.f4436y = oVar;
    }

    public final void J() {
        if (C()) {
            if (y.f11361a >= 21) {
                this.u.setVolume(this.J);
                return;
            }
            AudioTrack audioTrack = this.u;
            float f10 = this.J;
            audioTrack.setStereoVolume(f10, f10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean K() {
        boolean z10;
        boolean z11;
        if (this.Z || !"audio/raw".equals(this.f4432t.f4446a.f3973t)) {
            return false;
        }
        int i10 = this.f4432t.f4446a.I;
        if (this.f4415c) {
            int i11 = y.f11361a;
            if (i10 != 536870912 && i10 != 805306368 && i10 != 4) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11) {
                z10 = true;
                if (!z10) {
                    return false;
                }
                return true;
            }
        }
        z10 = false;
        if (!z10) {
        }
    }

    public final boolean L(androidx.media3.common.b bVar, androidx.media3.common.i iVar) {
        int i10;
        int n10;
        boolean isOffloadedPlaybackSupported;
        int i11;
        boolean z10;
        boolean z11;
        int i12 = y.f11361a;
        if (i12 < 29 || (i10 = this.f4424l) == 0) {
            return false;
        }
        String str = iVar.f3973t;
        str.getClass();
        int d5 = n.d(str, iVar.f3970q);
        if (d5 == 0 || (n10 = y.n(iVar.G)) == 0) {
            return false;
        }
        AudioFormat x10 = x(iVar.H, n10, d5);
        AudioAttributes audioAttributes = bVar.a().f3913a;
        if (i12 >= 31) {
            i11 = AudioManager.getPlaybackOffloadSupport(x10, audioAttributes);
        } else {
            isOffloadedPlaybackSupported = AudioManager.isOffloadedPlaybackSupported(x10, audioAttributes);
            if (!isOffloadedPlaybackSupported) {
                i11 = 0;
            } else if (i12 == 30 && y.f11364d.startsWith("Pixel")) {
                i11 = 2;
            } else {
                i11 = 1;
            }
        }
        if (i11 == 0) {
            return false;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                return true;
            }
            throw new IllegalStateException();
        }
        if (iVar.J == 0 && iVar.K == 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (i10 == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z10 && z11) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x00e3, code lost:
    
        if (r15 < r14) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M(ByteBuffer byteBuffer, long j10) {
        int write;
        boolean z10;
        AudioSink.a aVar;
        e1.a aVar2;
        boolean z11;
        boolean z12;
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        ByteBuffer byteBuffer2 = this.O;
        boolean z13 = true;
        if (byteBuffer2 != null) {
            if (byteBuffer2 == byteBuffer) {
                z12 = true;
            } else {
                z12 = false;
            }
            ac.g.c(z12);
        } else {
            this.O = byteBuffer;
            if (y.f11361a < 21) {
                int remaining = byteBuffer.remaining();
                byte[] bArr = this.P;
                if (bArr == null || bArr.length < remaining) {
                    this.P = new byte[remaining];
                }
                int position = byteBuffer.position();
                byteBuffer.get(this.P, 0, remaining);
                byteBuffer.position(position);
                this.Q = 0;
            }
        }
        int remaining2 = byteBuffer.remaining();
        int i10 = y.f11361a;
        if (i10 < 21) {
            long j11 = this.D;
            androidx.media3.exoplayer.audio.b bVar = this.f4421i;
            int a10 = bVar.f4474e - ((int) (j11 - (bVar.a() * bVar.f4473d)));
            if (a10 > 0) {
                write = this.u.write(this.P, this.Q, Math.min(remaining2, a10));
                if (write > 0) {
                    this.Q += write;
                    byteBuffer.position(byteBuffer.position() + write);
                }
            }
            write = 0;
        } else if (this.Z) {
            if (j10 != -9223372036854775807L) {
                z10 = true;
            } else {
                z10 = false;
            }
            ac.g.i(z10);
            AudioTrack audioTrack = this.u;
            if (i10 >= 26) {
                write = audioTrack.write(byteBuffer, remaining2, 1, j10 * 1000);
            } else {
                if (this.f4437z == null) {
                    ByteBuffer allocate = ByteBuffer.allocate(16);
                    this.f4437z = allocate;
                    allocate.order(ByteOrder.BIG_ENDIAN);
                    this.f4437z.putInt(1431633921);
                }
                if (this.A == 0) {
                    this.f4437z.putInt(4, remaining2);
                    this.f4437z.putLong(8, j10 * 1000);
                    this.f4437z.position(0);
                    this.A = remaining2;
                }
                int remaining3 = this.f4437z.remaining();
                if (remaining3 > 0) {
                    int write2 = audioTrack.write(this.f4437z, remaining3, 1);
                    if (write2 < 0) {
                        this.A = 0;
                        write = write2;
                    }
                }
                write = audioTrack.write(byteBuffer, remaining2, 1);
                if (write < 0) {
                    this.A = 0;
                } else {
                    this.A -= write;
                }
            }
        } else {
            write = this.u.write(byteBuffer, remaining2, 1);
        }
        this.f4412a0 = SystemClock.elapsedRealtime();
        i<AudioSink.WriteException> iVar = this.f4427o;
        if (write < 0) {
            if ((i10 >= 24 && write == -6) || write == -32) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11 || this.E <= 0) {
                z13 = false;
            }
            AudioSink.WriteException writeException = new AudioSink.WriteException(write, this.f4432t.f4446a, z13);
            AudioSink.a aVar3 = this.f4430r;
            if (aVar3 != null) {
                ((d.b) aVar3).a(writeException);
            }
            if (!writeException.f4407b) {
                iVar.a(writeException);
                return;
            }
            throw writeException;
        }
        iVar.f4461a = null;
        if (D(this.u)) {
            if (this.E > 0) {
                this.f4416c0 = false;
            }
            if (this.U && (aVar = this.f4430r) != null && write < remaining2 && !this.f4416c0 && (aVar2 = androidx.media3.exoplayer.audio.d.this.V0) != null) {
                aVar2.a();
            }
        }
        int i11 = this.f4432t.f4448c;
        if (i11 == 0) {
            this.D += write;
        }
        if (write == remaining2) {
            if (i11 != 0) {
                if (byteBuffer != this.M) {
                    z13 = false;
                }
                ac.g.i(z13);
                this.E = (this.F * this.N) + this.E;
            }
            this.O = null;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void a(o oVar) {
        o oVar2 = new o(y.g(oVar.f4180a, 0.1f, 8.0f), y.g(oVar.f4181b, 0.1f, 8.0f));
        if (this.f4423k && y.f11361a >= 23) {
            I(oVar2);
        } else {
            H(oVar2, y().f4458b);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void b() {
        boolean z10 = false;
        this.U = false;
        if (C()) {
            androidx.media3.exoplayer.audio.b bVar = this.f4421i;
            bVar.c();
            if (bVar.f4492y == -9223372036854775807L) {
                j2.g gVar = bVar.f4475f;
                gVar.getClass();
                gVar.a();
                z10 = true;
            }
            if (z10) {
                this.u.pause();
            }
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final boolean c() {
        if (C() && (!this.S || i())) {
            return false;
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final o d() {
        if (this.f4423k) {
            return this.f4436y;
        }
        return y().f4457a;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final boolean e(androidx.media3.common.i iVar) {
        if (r(iVar) != 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void f() {
        this.U = true;
        if (C()) {
            j2.g gVar = this.f4421i.f4475f;
            gVar.getClass();
            gVar.a();
            this.u.play();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void flush() {
        boolean z10;
        if (C()) {
            G();
            AudioTrack audioTrack = this.f4421i.f4472c;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 3) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.u.pause();
            }
            if (D(this.u)) {
                k kVar = this.f4425m;
                kVar.getClass();
                this.u.unregisterStreamEventCallback(kVar.f4465b);
                kVar.f4464a.removeCallbacksAndMessages(null);
            }
            if (y.f11361a < 21 && !this.V) {
                this.W = 0;
            }
            f fVar = this.f4431s;
            if (fVar != null) {
                this.f4432t = fVar;
                this.f4431s = null;
            }
            androidx.media3.exoplayer.audio.b bVar = this.f4421i;
            bVar.c();
            bVar.f4472c = null;
            bVar.f4475f = null;
            AudioTrack audioTrack2 = this.u;
            d2.d dVar = this.h;
            synchronized (dVar) {
                dVar.f11304a = false;
            }
            synchronized (f4409d0) {
                try {
                    if (e0 == null) {
                        e0 = Executors.newSingleThreadExecutor(new x("ExoPlayer:AudioTrackReleaseThread"));
                    }
                    f4410f0++;
                    e0.execute(new q(4, audioTrack2, dVar));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.u = null;
        }
        this.f4427o.f4461a = null;
        this.f4426n.f4461a = null;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void g(androidx.media3.common.b bVar) {
        if (this.f4433v.equals(bVar)) {
            return;
        }
        this.f4433v = bVar;
        if (this.Z) {
            return;
        }
        flush();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void h() {
        if (!this.S && C() && w()) {
            E();
            this.S = true;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final boolean i() {
        if (C() && this.f4421i.b(A())) {
            return true;
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void j(int i10) {
        boolean z10;
        if (this.W != i10) {
            this.W = i10;
            if (i10 != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.V = z10;
            flush();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02b1 A[ADDED_TO_REGION, EDGE_INSN: B:121:0x02b1->B:105:0x02b1 BREAK  A[LOOP:1: B:99:0x0294->B:103:0x02a8], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x025f  */
    @Override // androidx.media3.exoplayer.audio.AudioSink
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long k(boolean z10) {
        b.a aVar;
        boolean z11;
        j2.g gVar;
        boolean z12;
        long t7;
        long j10;
        long j11;
        ArrayDeque<h> arrayDeque;
        boolean equals;
        long t10;
        long j12;
        long j13;
        long j14;
        b.a aVar2;
        boolean z13;
        Method method;
        long max;
        long j15;
        long j16;
        if (C() && !this.H) {
            androidx.media3.exoplayer.audio.b bVar = this.f4421i;
            AudioTrack audioTrack = bVar.f4472c;
            audioTrack.getClass();
            int playState = audioTrack.getPlayState();
            b.a aVar3 = bVar.f4470a;
            if (playState == 3) {
                long nanoTime = System.nanoTime() / 1000;
                if (nanoTime - bVar.f4481m >= 30000) {
                    aVar2 = aVar3;
                    long a10 = (bVar.a() * 1000000) / bVar.f4476g;
                    if (a10 != 0) {
                        int i10 = bVar.f4490w;
                        long x10 = y.x(a10, bVar.f4478j) - nanoTime;
                        long[] jArr = bVar.f4471b;
                        jArr[i10] = x10;
                        bVar.f4490w = (bVar.f4490w + 1) % 10;
                        int i11 = bVar.f4491x;
                        if (i11 < 10) {
                            bVar.f4491x = i11 + 1;
                        }
                        bVar.f4481m = nanoTime;
                        bVar.f4480l = 0L;
                        int i12 = 0;
                        while (true) {
                            int i13 = bVar.f4491x;
                            if (i12 >= i13) {
                                break;
                            }
                            bVar.f4480l = (jArr[i12] / i13) + bVar.f4480l;
                            i12++;
                        }
                    }
                    aVar = aVar2;
                } else {
                    aVar2 = aVar3;
                }
                if (!bVar.h) {
                    j2.g gVar2 = bVar.f4475f;
                    gVar2.getClass();
                    g.a aVar4 = gVar2.f17695a;
                    if (aVar4 != null && nanoTime - gVar2.f17699e >= gVar2.f17698d) {
                        gVar2.f17699e = nanoTime;
                        AudioTrack audioTrack2 = aVar4.f17701a;
                        AudioTimestamp audioTimestamp = aVar4.f17702b;
                        z13 = audioTrack2.getTimestamp(audioTimestamp);
                        if (z13) {
                            long j17 = audioTimestamp.framePosition;
                            if (aVar4.f17704d > j17) {
                                aVar4.f17703c++;
                            }
                            aVar4.f17704d = j17;
                            aVar4.f17705e = j17 + (aVar4.f17703c << 32);
                        }
                        int i14 = gVar2.f17696b;
                        if (i14 != 0) {
                            if (i14 != 1) {
                                if (i14 != 2) {
                                    if (i14 != 3) {
                                        if (i14 != 4) {
                                            throw new IllegalStateException();
                                        }
                                    } else if (z13) {
                                        gVar2.a();
                                    }
                                } else if (!z13) {
                                    gVar2.a();
                                }
                            } else if (z13) {
                                if (aVar4.f17705e > gVar2.f17700f) {
                                    gVar2.b(2);
                                }
                            } else {
                                gVar2.a();
                            }
                        } else if (z13) {
                            if (audioTimestamp.nanoTime / 1000 >= gVar2.f17697c) {
                                gVar2.f17700f = aVar4.f17705e;
                                gVar2.b(1);
                            }
                        } else if (nanoTime - gVar2.f17697c > 500000) {
                            gVar2.b(3);
                        }
                        if (z13) {
                            if (aVar4 != null) {
                                j15 = aVar4.f17702b.nanoTime / 1000;
                            } else {
                                j15 = -9223372036854775807L;
                            }
                            if (aVar4 != null) {
                                j16 = aVar4.f17705e;
                            } else {
                                j16 = -1;
                            }
                            long a11 = (bVar.a() * 1000000) / bVar.f4476g;
                            if (Math.abs(j15 - nanoTime) > 5000000) {
                                bVar.f4470a.e(j16, j15, nanoTime, a11);
                                gVar2.b(4);
                            } else if (Math.abs(((j16 * 1000000) / bVar.f4476g) - a11) > 5000000) {
                                bVar.f4470a.d(j16, j15, nanoTime, a11);
                                gVar2.b(4);
                            } else if (gVar2.f17696b == 4) {
                                gVar2.a();
                            }
                        }
                        if (bVar.f4485q && (method = bVar.f4482n) != null && nanoTime - bVar.f4486r >= 500000) {
                            try {
                                AudioTrack audioTrack3 = bVar.f4472c;
                                audioTrack3.getClass();
                                z11 = false;
                                try {
                                    Integer num = (Integer) method.invoke(audioTrack3, new Object[0]);
                                    int i15 = y.f11361a;
                                    long intValue = (num.intValue() * 1000) - bVar.f4477i;
                                    bVar.f4483o = intValue;
                                    max = Math.max(intValue, 0L);
                                    bVar.f4483o = max;
                                    if (max <= 5000000) {
                                        aVar = aVar2;
                                        try {
                                            aVar.c(max);
                                            bVar.f4483o = 0L;
                                        } catch (Exception unused) {
                                            bVar.f4482n = null;
                                            bVar.f4486r = nanoTime;
                                            long nanoTime2 = System.nanoTime() / 1000;
                                            gVar = bVar.f4475f;
                                            gVar.getClass();
                                            if (gVar.f17696b != 2) {
                                            }
                                            if (!z12) {
                                            }
                                            if (bVar.E != z12) {
                                            }
                                            j11 = nanoTime2 - bVar.G;
                                            if (j11 < 1000000) {
                                            }
                                            if (!bVar.f4479k) {
                                            }
                                            bVar.D = nanoTime2;
                                            bVar.C = j10;
                                            bVar.E = z12;
                                            long min = Math.min(j10, (A() * 1000000) / this.f4432t.f4450e);
                                            while (true) {
                                                arrayDeque = this.f4422j;
                                                if (!arrayDeque.isEmpty()) {
                                                }
                                                this.f4435x = arrayDeque.remove();
                                            }
                                            h hVar = this.f4435x;
                                            long j18 = min - hVar.f4460d;
                                            equals = hVar.f4457a.equals(o.f4179d);
                                            b2.a aVar5 = this.f4413b;
                                            if (!equals) {
                                            }
                                            return ((((g) aVar5).f4455b.f17727t * 1000000) / this.f4432t.f4450e) + t10;
                                        }
                                    } else {
                                        aVar = aVar2;
                                    }
                                } catch (Exception unused2) {
                                    aVar = aVar2;
                                }
                            } catch (Exception unused3) {
                                aVar = aVar2;
                                z11 = false;
                            }
                            bVar.f4486r = nanoTime;
                            long nanoTime22 = System.nanoTime() / 1000;
                            gVar = bVar.f4475f;
                            gVar.getClass();
                            if (gVar.f17696b != 2) {
                                z12 = true;
                            } else {
                                z12 = z11;
                            }
                            if (!z12) {
                                g.a aVar6 = gVar.f17695a;
                                if (aVar6 != null) {
                                    j13 = aVar6.f17705e;
                                } else {
                                    j13 = -1;
                                }
                                long j19 = (j13 * 1000000) / bVar.f4476g;
                                if (aVar6 != null) {
                                    j14 = aVar6.f17702b.nanoTime / 1000;
                                } else {
                                    j14 = -9223372036854775807L;
                                }
                                j10 = y.t(nanoTime22 - j14, bVar.f4478j) + j19;
                            } else {
                                if (bVar.f4491x == 0) {
                                    t7 = (bVar.a() * 1000000) / bVar.f4476g;
                                } else {
                                    t7 = y.t(bVar.f4480l + nanoTime22, bVar.f4478j);
                                }
                                j10 = t7;
                                if (!z10) {
                                    j10 = Math.max(0L, j10 - bVar.f4483o);
                                }
                            }
                            if (bVar.E != z12) {
                                bVar.G = bVar.D;
                                bVar.F = bVar.C;
                            }
                            j11 = nanoTime22 - bVar.G;
                            if (j11 < 1000000) {
                                long t11 = y.t(j11, bVar.f4478j) + bVar.F;
                                long j20 = (j11 * 1000) / 1000000;
                                j10 = (((1000 - j20) * t11) + (j10 * j20)) / 1000;
                            }
                            if (!bVar.f4479k) {
                                long j21 = bVar.C;
                                if (j10 > j21) {
                                    bVar.f4479k = true;
                                    aVar.a(System.currentTimeMillis() - y.U(y.x(y.U(j10 - j21), bVar.f4478j)));
                                }
                            }
                            bVar.D = nanoTime22;
                            bVar.C = j10;
                            bVar.E = z12;
                            long min2 = Math.min(j10, (A() * 1000000) / this.f4432t.f4450e);
                            while (true) {
                                arrayDeque = this.f4422j;
                                if (!!arrayDeque.isEmpty() || min2 < arrayDeque.getFirst().f4460d) {
                                    break;
                                }
                                this.f4435x = arrayDeque.remove();
                            }
                            h hVar2 = this.f4435x;
                            long j182 = min2 - hVar2.f4460d;
                            equals = hVar2.f4457a.equals(o.f4179d);
                            b2.a aVar52 = this.f4413b;
                            if (!equals) {
                                t10 = this.f4435x.f4459c + j182;
                            } else if (arrayDeque.isEmpty()) {
                                j2.o oVar = ((g) aVar52).f4456c;
                                if (oVar.f17760o >= 1024) {
                                    long j22 = oVar.f17759n;
                                    oVar.f17755j.getClass();
                                    long j23 = j22 - ((r4.f17737k * r4.f17729b) * 2);
                                    int i16 = oVar.h.f3902a;
                                    int i17 = oVar.f17753g.f3902a;
                                    if (i16 == i17) {
                                        j12 = y.Q(j182, j23, oVar.f17760o);
                                    } else {
                                        j12 = y.Q(j182, j23 * i16, oVar.f17760o * i17);
                                    }
                                } else {
                                    j12 = (long) (oVar.f17749c * j182);
                                }
                                t10 = j12 + this.f4435x.f4459c;
                            } else {
                                h first = arrayDeque.getFirst();
                                t10 = first.f4459c - y.t(first.f4460d - min2, this.f4435x.f4457a.f4180a);
                            }
                            return ((((g) aVar52).f4455b.f17727t * 1000000) / this.f4432t.f4450e) + t10;
                        }
                    }
                    z13 = false;
                    if (z13) {
                    }
                    if (bVar.f4485q) {
                        AudioTrack audioTrack32 = bVar.f4472c;
                        audioTrack32.getClass();
                        z11 = false;
                        Integer num2 = (Integer) method.invoke(audioTrack32, new Object[0]);
                        int i152 = y.f11361a;
                        long intValue2 = (num2.intValue() * 1000) - bVar.f4477i;
                        bVar.f4483o = intValue2;
                        max = Math.max(intValue2, 0L);
                        bVar.f4483o = max;
                        if (max <= 5000000) {
                        }
                        bVar.f4486r = nanoTime;
                        long nanoTime222 = System.nanoTime() / 1000;
                        gVar = bVar.f4475f;
                        gVar.getClass();
                        if (gVar.f17696b != 2) {
                        }
                        if (!z12) {
                        }
                        if (bVar.E != z12) {
                        }
                        j11 = nanoTime222 - bVar.G;
                        if (j11 < 1000000) {
                        }
                        if (!bVar.f4479k) {
                        }
                        bVar.D = nanoTime222;
                        bVar.C = j10;
                        bVar.E = z12;
                        long min22 = Math.min(j10, (A() * 1000000) / this.f4432t.f4450e);
                        while (true) {
                            arrayDeque = this.f4422j;
                            if (!arrayDeque.isEmpty()) {
                                break;
                            }
                            break;
                            this.f4435x = arrayDeque.remove();
                        }
                        h hVar22 = this.f4435x;
                        long j1822 = min22 - hVar22.f4460d;
                        equals = hVar22.f4457a.equals(o.f4179d);
                        b2.a aVar522 = this.f4413b;
                        if (!equals) {
                        }
                        return ((((g) aVar522).f4455b.f17727t * 1000000) / this.f4432t.f4450e) + t10;
                    }
                }
                aVar = aVar2;
            } else {
                aVar = aVar3;
            }
            z11 = false;
            long nanoTime2222 = System.nanoTime() / 1000;
            gVar = bVar.f4475f;
            gVar.getClass();
            if (gVar.f17696b != 2) {
            }
            if (!z12) {
            }
            if (bVar.E != z12) {
            }
            j11 = nanoTime2222 - bVar.G;
            if (j11 < 1000000) {
            }
            if (!bVar.f4479k) {
            }
            bVar.D = nanoTime2222;
            bVar.C = j10;
            bVar.E = z12;
            long min222 = Math.min(j10, (A() * 1000000) / this.f4432t.f4450e);
            while (true) {
                arrayDeque = this.f4422j;
                if (!arrayDeque.isEmpty()) {
                }
                this.f4435x = arrayDeque.remove();
            }
            h hVar222 = this.f4435x;
            long j18222 = min222 - hVar222.f4460d;
            equals = hVar222.f4457a.equals(o.f4179d);
            b2.a aVar5222 = this.f4413b;
            if (!equals) {
            }
            return ((((g) aVar5222).f4455b.f17727t * 1000000) / this.f4432t.f4450e) + t10;
        }
        return Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void l() {
        if (this.Z) {
            this.Z = false;
            flush();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0042  */
    @Override // androidx.media3.exoplayer.audio.AudioSink
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(androidx.media3.common.i iVar, int[] iArr) {
        int intValue;
        int intValue2;
        int i10;
        AudioProcessor[] audioProcessorArr;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z10;
        int i15;
        double d5;
        int i16;
        AudioProcessor[] audioProcessorArr2;
        int i17;
        int i18;
        int h10;
        int a10;
        boolean z11;
        AudioProcessor[] audioProcessorArr3;
        int[] iArr2;
        boolean z12;
        boolean equals = "audio/raw".equals(iVar.f3973t);
        int i19 = iVar.H;
        int i20 = iVar.G;
        if (equals) {
            int i21 = iVar.I;
            ac.g.c(y.H(i21));
            i14 = y.w(i21, i20);
            if (this.f4415c) {
                if (i21 != 536870912 && i21 != 805306368 && i21 != 4) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                if (z12) {
                    z11 = true;
                    if (!z11) {
                        audioProcessorArr3 = this.f4420g;
                    } else {
                        audioProcessorArr3 = this.f4419f;
                    }
                    int i22 = iVar.J;
                    p pVar = this.f4418e;
                    pVar.f17762i = i22;
                    pVar.f17763j = iVar.K;
                    if (y.f11361a >= 21 && i20 == 8 && iArr == null) {
                        iArr2 = new int[6];
                        for (int i23 = 0; i23 < 6; i23++) {
                            iArr2[i23] = i23;
                        }
                    } else {
                        iArr2 = iArr;
                    }
                    this.f4417d.f17712i = iArr2;
                    AudioProcessor.a aVar = new AudioProcessor.a(i19, i20, i21);
                    for (AudioProcessor audioProcessor : audioProcessorArr3) {
                        try {
                            AudioProcessor.a g4 = audioProcessor.g(aVar);
                            if (audioProcessor.isActive()) {
                                aVar = g4;
                            }
                        } catch (AudioProcessor.UnhandledAudioFormatException e10) {
                            throw new AudioSink.ConfigurationException(e10, iVar);
                        }
                    }
                    i12 = aVar.f3904c;
                    int i24 = aVar.f3903b;
                    intValue2 = y.n(i24);
                    i13 = y.w(i12, i24);
                    i11 = aVar.f3902a;
                    audioProcessorArr = audioProcessorArr3;
                    i10 = 0;
                }
            }
            z11 = false;
            if (!z11) {
            }
            int i222 = iVar.J;
            p pVar2 = this.f4418e;
            pVar2.f17762i = i222;
            pVar2.f17763j = iVar.K;
            if (y.f11361a >= 21) {
            }
            iArr2 = iArr;
            this.f4417d.f17712i = iArr2;
            AudioProcessor.a aVar2 = new AudioProcessor.a(i19, i20, i21);
            while (r8 < r0) {
            }
            i12 = aVar2.f3904c;
            int i242 = aVar2.f3903b;
            intValue2 = y.n(i242);
            i13 = y.w(i12, i242);
            i11 = aVar2.f3902a;
            audioProcessorArr = audioProcessorArr3;
            i10 = 0;
        } else {
            AudioProcessor[] audioProcessorArr4 = new AudioProcessor[0];
            if (L(this.f4433v, iVar)) {
                String str = iVar.f3973t;
                str.getClass();
                intValue = n.d(str, iVar.f3970q);
                intValue2 = y.n(i20);
                i10 = 1;
            } else {
                Pair<Integer, Integer> a11 = this.f4411a.a(iVar);
                if (a11 != null) {
                    intValue = ((Integer) a11.first).intValue();
                    intValue2 = ((Integer) a11.second).intValue();
                    i10 = 2;
                } else {
                    throw new AudioSink.ConfigurationException("Unable to configure passthrough for: " + iVar, iVar);
                }
            }
            audioProcessorArr = audioProcessorArr4;
            i11 = i19;
            i12 = intValue;
            i13 = -1;
            i14 = -1;
        }
        if (i12 != 0) {
            if (intValue2 != 0) {
                int minBufferSize = AudioTrack.getMinBufferSize(i11, intValue2, i12);
                if (minBufferSize != -2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                ac.g.i(z10);
                if (i13 != -1) {
                    i15 = i13;
                } else {
                    i15 = 1;
                }
                if (this.f4423k) {
                    d5 = 8.0d;
                } else {
                    d5 = 1.0d;
                }
                this.f4428p.getClass();
                int i25 = 250000;
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i10 == 2) {
                            if (i12 == 5) {
                                i25 = 500000;
                            }
                            int i26 = iVar.f3969p;
                            if (i26 != -1) {
                                a10 = zd.b.a(i26, 8, RoundingMode.CEILING);
                            } else {
                                a10 = androidx.media3.exoplayer.audio.c.a(i12);
                            }
                            h10 = ae.a.a((i25 * a10) / 1000000);
                        } else {
                            throw new IllegalArgumentException();
                        }
                    } else {
                        h10 = ae.a.a((50000000 * androidx.media3.exoplayer.audio.c.a(i12)) / 1000000);
                    }
                    i17 = i13;
                    i18 = intValue2;
                    i16 = i11;
                    audioProcessorArr2 = audioProcessorArr;
                } else {
                    long j10 = i11;
                    i16 = i11;
                    audioProcessorArr2 = audioProcessorArr;
                    long j11 = i15;
                    i17 = i13;
                    i18 = intValue2;
                    h10 = y.h(minBufferSize * 4, ae.a.a(((250000 * j10) * j11) / 1000000), ae.a.a(((750000 * j10) * j11) / 1000000));
                }
                int max = (((Math.max(minBufferSize, (int) (h10 * d5)) + i15) - 1) / i15) * i15;
                this.f4414b0 = false;
                f fVar = new f(iVar, i14, i10, i17, i16, i18, i12, max, audioProcessorArr2);
                if (C()) {
                    this.f4431s = fVar;
                    return;
                } else {
                    this.f4432t = fVar;
                    return;
                }
            }
            throw new AudioSink.ConfigurationException("Invalid output channel config (mode=" + i10 + ") for: " + iVar, iVar);
        }
        throw new AudioSink.ConfigurationException("Invalid output encoding (mode=" + i10 + ") for: " + iVar, iVar);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void n(a2.f fVar) {
        if (this.X.equals(fVar)) {
            return;
        }
        int i10 = fVar.f145a;
        AudioTrack audioTrack = this.u;
        if (audioTrack != null) {
            if (this.X.f145a != i10) {
                audioTrack.attachAuxEffect(i10);
            }
            if (i10 != 0) {
                this.u.setAuxEffectSendLevel(fVar.f146b);
            }
        }
        this.X = fVar;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void o() {
        this.G = true;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void p(float f10) {
        if (this.J != f10) {
            this.J = f10;
            J();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void q() {
        boolean z10;
        if (y.f11361a >= 21) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.i(z10);
        ac.g.i(this.V);
        if (!this.Z) {
            this.Z = true;
            flush();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final int r(androidx.media3.common.i iVar) {
        boolean z10 = true;
        if ("audio/raw".equals(iVar.f3973t)) {
            int i10 = iVar.I;
            if (!y.H(i10)) {
                d2.k.f("DefaultAudioSink", "Invalid PCM encoding: " + i10);
                return 0;
            }
            if (i10 != 2 && (!this.f4415c || i10 != 4)) {
                return 1;
            }
            return 2;
        }
        if (!this.f4414b0 && L(this.f4433v, iVar)) {
            return 2;
        }
        if (this.f4411a.a(iVar) == null) {
            z10 = false;
        }
        if (!z10) {
            return 0;
        }
        return 2;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void reset() {
        flush();
        for (AudioProcessor audioProcessor : this.f4419f) {
            audioProcessor.reset();
        }
        for (AudioProcessor audioProcessor2 : this.f4420g) {
            audioProcessor2.reset();
        }
        this.U = false;
        this.f4414b0 = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x00f3, code lost:
    
        if (r5.a() == 0) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0115 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0116  */
    @Override // androidx.media3.exoplayer.audio.AudioSink
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(ByteBuffer byteBuffer, long j10, int i10) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        int i11;
        int i12;
        byte b9;
        int i13;
        byte b10;
        int i14;
        boolean z15;
        int i15;
        boolean z16;
        ByteBuffer byteBuffer2 = this.M;
        byte b11 = 0;
        if (byteBuffer2 != null && byteBuffer != byteBuffer2) {
            z10 = false;
        } else {
            z10 = true;
        }
        ac.g.c(z10);
        int i16 = 3;
        if (this.f4431s != null) {
            if (!w()) {
                return false;
            }
            f fVar = this.f4431s;
            f fVar2 = this.f4432t;
            fVar.getClass();
            if (fVar2.f4448c == fVar.f4448c && fVar2.f4452g == fVar.f4452g && fVar2.f4450e == fVar.f4450e && fVar2.f4451f == fVar.f4451f && fVar2.f4449d == fVar.f4449d) {
                z16 = true;
            } else {
                z16 = false;
            }
            if (!z16) {
                E();
                if (i()) {
                    return false;
                }
                flush();
            } else {
                this.f4432t = this.f4431s;
                this.f4431s = null;
                if (D(this.u) && this.f4424l != 3) {
                    if (this.u.getPlayState() == 3) {
                        this.u.setOffloadEndOfStream();
                    }
                    AudioTrack audioTrack = this.u;
                    androidx.media3.common.i iVar = this.f4432t.f4446a;
                    audioTrack.setOffloadDelayPadding(iVar.J, iVar.K);
                    this.f4416c0 = true;
                }
            }
            v(j10);
        }
        boolean C = C();
        i<AudioSink.InitializationException> iVar2 = this.f4426n;
        if (!C) {
            try {
                if (!B()) {
                    return false;
                }
            } catch (AudioSink.InitializationException e10) {
                if (!e10.f4405b) {
                    iVar2.a(e10);
                    return false;
                }
                throw e10;
            }
        }
        iVar2.f4461a = null;
        if (this.H) {
            this.I = Math.max(0L, j10);
            this.G = false;
            this.H = false;
            if (this.f4423k && y.f11361a >= 23) {
                I(this.f4436y);
            }
            v(j10);
            if (this.U) {
                f();
            }
        }
        long A = A();
        androidx.media3.exoplayer.audio.b bVar = this.f4421i;
        AudioTrack audioTrack2 = bVar.f4472c;
        audioTrack2.getClass();
        int playState = audioTrack2.getPlayState();
        if (bVar.h) {
            if (playState == 2) {
                bVar.f4484p = false;
            } else if (playState == 1) {
            }
            z11 = false;
            if (z11) {
                return false;
            }
            if (this.M == null) {
                if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                ac.g.c(z13);
                if (!byteBuffer.hasRemaining()) {
                    return true;
                }
                f fVar3 = this.f4432t;
                if (fVar3.f4448c != 0 && this.F == 0) {
                    int i17 = fVar3.f4452g;
                    switch (i17) {
                        case 5:
                        case 6:
                        case 18:
                            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                if (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3) {
                                    i16 = (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4;
                                }
                                i11 = b3.b.f6419a[i16] * 256;
                                break;
                            } else {
                                i11 = 1536;
                                break;
                            }
                        case 7:
                        case 8:
                            int position = byteBuffer.position();
                            byte b12 = byteBuffer.get(position);
                            if (b12 != -2) {
                                if (b12 != -1) {
                                    if (b12 != 31) {
                                        i12 = (byteBuffer.get(position + 4) & 1) << 6;
                                        b9 = byteBuffer.get(position + 5);
                                    } else {
                                        i12 = (byteBuffer.get(position + 5) & 7) << 4;
                                        b10 = byteBuffer.get(position + 6);
                                    }
                                } else {
                                    i12 = (byteBuffer.get(position + 4) & 7) << 4;
                                    b10 = byteBuffer.get(position + 7);
                                }
                                i13 = b10 & 60;
                                i11 = (((i13 >> 2) | i12) + 1) * 32;
                                break;
                            } else {
                                i12 = (byteBuffer.get(position + 5) & 1) << 6;
                                b9 = byteBuffer.get(position + 4);
                            }
                            i13 = b9 & 252;
                            i11 = (((i13 >> 2) | i12) + 1) * 32;
                        case 9:
                            int position2 = byteBuffer.position();
                            int i18 = y.f11361a;
                            int i19 = byteBuffer.getInt(position2);
                            if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                i19 = Integer.reverseBytes(i19);
                            }
                            i11 = z.b(i19);
                            if (i11 == -1) {
                                throw new IllegalArgumentException();
                            }
                            break;
                        case 10:
                        case 16:
                            i11 = 1024;
                            break;
                        case 11:
                        case 12:
                            i11 = 2048;
                            break;
                        case 13:
                        case 19:
                        default:
                            throw new IllegalStateException(ag.x.f("Unexpected audio encoding: ", i17));
                        case 14:
                            int position3 = byteBuffer.position();
                            int limit = byteBuffer.limit() - 10;
                            int i20 = position3;
                            while (true) {
                                if (i20 <= limit) {
                                    int i21 = y.f11361a;
                                    int i22 = byteBuffer.getInt(i20 + 4);
                                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                        i22 = Integer.reverseBytes(i22);
                                    }
                                    if ((i22 & (-2)) == -126718022) {
                                        i14 = i20 - position3;
                                    } else {
                                        i20++;
                                    }
                                } else {
                                    i14 = -1;
                                }
                            }
                            if (i14 == -1) {
                                i11 = 0;
                                break;
                            } else {
                                if ((byteBuffer.get(byteBuffer.position() + i14 + 7) & 255) == 187) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                int position4 = byteBuffer.position() + i14;
                                if (z15) {
                                    i15 = 9;
                                } else {
                                    i15 = 8;
                                }
                                i11 = (40 << ((byteBuffer.get(position4 + i15) >> 4) & 7)) * 16;
                                break;
                            }
                        case 15:
                            i11 = 512;
                            break;
                        case 17:
                            byte[] bArr = new byte[16];
                            int position5 = byteBuffer.position();
                            byteBuffer.get(bArr);
                            byteBuffer.position(position5);
                            i11 = b3.c.b(new d2.p(bArr, 16)).f6432c;
                            break;
                        case 20:
                            byte b13 = byteBuffer.get(0);
                            if (byteBuffer.limit() > 1) {
                                b11 = byteBuffer.get(1);
                            }
                            i11 = (int) ((fe.b.l(b13, b11) * 48000) / 1000000);
                            break;
                    }
                    this.F = i11;
                    if (i11 == 0) {
                        return true;
                    }
                }
                if (this.f4434w != null) {
                    if (!w()) {
                        return false;
                    }
                    v(j10);
                    this.f4434w = null;
                }
                long z17 = (((z() - this.f4418e.f17768o) * 1000000) / this.f4432t.f4446a.H) + this.I;
                if (!this.G && Math.abs(z17 - j10) > 200000) {
                    AudioSink.a aVar = this.f4430r;
                    if (aVar != null) {
                        ((d.b) aVar).a(new AudioSink.UnexpectedDiscontinuityException(j10, z17));
                    }
                    this.G = true;
                }
                if (this.G) {
                    if (!w()) {
                        return false;
                    }
                    long j11 = j10 - z17;
                    this.I += j11;
                    this.G = false;
                    v(j10);
                    AudioSink.a aVar2 = this.f4430r;
                    if (aVar2 != null && j11 != 0) {
                        androidx.media3.exoplayer.audio.d.this.T0 = true;
                    }
                }
                if (this.f4432t.f4448c == 0) {
                    this.B += byteBuffer.remaining();
                } else {
                    this.C = (this.F * i10) + this.C;
                }
                this.M = byteBuffer;
                this.N = i10;
            }
            F(j10);
            if (!this.M.hasRemaining()) {
                this.M = null;
                this.N = 0;
                return true;
            }
            long A2 = A();
            if (bVar.f4493z != -9223372036854775807L && A2 > 0 && SystemClock.elapsedRealtime() - bVar.f4493z >= 200) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                d2.k.f("DefaultAudioSink", "Resetting stalled audio track");
                flush();
                return true;
            }
            return false;
        }
        boolean z18 = bVar.f4484p;
        boolean b14 = bVar.b(A);
        bVar.f4484p = b14;
        if (z18 && !b14 && playState != 1) {
            bVar.f4470a.b(bVar.f4474e, y.U(bVar.f4477i));
        }
        z11 = true;
        if (z11) {
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
        c cVar;
        if (audioDeviceInfo == null) {
            cVar = null;
        } else {
            cVar = new c(audioDeviceInfo);
        }
        this.Y = cVar;
        AudioTrack audioTrack = this.u;
        if (audioTrack != null) {
            a.a(audioTrack, cVar);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void t(boolean z10) {
        H(y().f4457a, z10);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void u(i0 i0Var) {
        this.f4429q = i0Var;
    }

    public final void v(long j10) {
        o oVar;
        boolean z10;
        a.C0041a c0041a;
        Handler handler;
        boolean K = K();
        b2.a aVar = this.f4413b;
        if (K) {
            oVar = y().f4457a;
            g gVar = (g) aVar;
            gVar.getClass();
            float f10 = oVar.f4180a;
            j2.o oVar2 = gVar.f4456c;
            if (oVar2.f17749c != f10) {
                oVar2.f17749c = f10;
                oVar2.f17754i = true;
            }
            float f11 = oVar2.f17750d;
            float f12 = oVar.f4181b;
            if (f11 != f12) {
                oVar2.f17750d = f12;
                oVar2.f17754i = true;
            }
        } else {
            oVar = o.f4179d;
        }
        o oVar3 = oVar;
        int i10 = 0;
        if (K()) {
            z10 = y().f4458b;
            ((g) aVar).f4455b.f17720m = z10;
        } else {
            z10 = false;
        }
        this.f4422j.add(new h(oVar3, z10, Math.max(0L, j10), (A() * 1000000) / this.f4432t.f4450e));
        AudioProcessor[] audioProcessorArr = this.f4432t.f4453i;
        ArrayList arrayList = new ArrayList();
        for (AudioProcessor audioProcessor : audioProcessorArr) {
            if (audioProcessor.isActive()) {
                arrayList.add(audioProcessor);
            } else {
                audioProcessor.flush();
            }
        }
        int size = arrayList.size();
        this.K = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[size]);
        this.L = new ByteBuffer[size];
        int i11 = 0;
        while (true) {
            AudioProcessor[] audioProcessorArr2 = this.K;
            if (i11 >= audioProcessorArr2.length) {
                break;
            }
            AudioProcessor audioProcessor2 = audioProcessorArr2[i11];
            audioProcessor2.flush();
            this.L[i11] = audioProcessor2.d();
            i11++;
        }
        AudioSink.a aVar2 = this.f4430r;
        if (aVar2 != null && (handler = (c0041a = androidx.media3.exoplayer.audio.d.this.L0).f4468a) != null) {
            handler.post(new j2.e(i10, c0041a, z10));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0029 -> B:4:0x0009). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean w() {
        boolean z10;
        int i10;
        AudioProcessor[] audioProcessorArr;
        if (this.R == -1) {
            this.R = 0;
            z10 = true;
            i10 = this.R;
            audioProcessorArr = this.K;
            if (i10 < audioProcessorArr.length) {
                AudioProcessor audioProcessor = audioProcessorArr[i10];
                if (z10) {
                    audioProcessor.f();
                }
                F(-9223372036854775807L);
                if (!audioProcessor.c()) {
                    return false;
                }
                this.R++;
                z10 = true;
                i10 = this.R;
                audioProcessorArr = this.K;
                if (i10 < audioProcessorArr.length) {
                    ByteBuffer byteBuffer = this.O;
                    if (byteBuffer != null) {
                        M(byteBuffer, -9223372036854775807L);
                        if (this.O != null) {
                            return false;
                        }
                    }
                    this.R = -1;
                    return true;
                }
            }
        } else {
            z10 = false;
            i10 = this.R;
            audioProcessorArr = this.K;
            if (i10 < audioProcessorArr.length) {
            }
        }
    }

    public final h y() {
        h hVar = this.f4434w;
        if (hVar == null) {
            ArrayDeque<h> arrayDeque = this.f4422j;
            if (!arrayDeque.isEmpty()) {
                return arrayDeque.getLast();
            }
            return this.f4435x;
        }
        return hVar;
    }

    public final long z() {
        if (this.f4432t.f4448c == 0) {
            return this.B / r0.f4447b;
        }
        return this.C;
    }
}
