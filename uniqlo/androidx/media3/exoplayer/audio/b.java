package androidx.media3.exoplayer.audio;

import android.media.AudioTrack;
import android.os.SystemClock;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import d2.y;
import j2.g;
import java.lang.reflect.Method;

/* compiled from: AudioTrackPositionTracker.java */
/* loaded from: classes.dex */
public final class b {
    public long A;
    public long B;
    public long C;
    public long D;
    public boolean E;
    public long F;
    public long G;

    /* renamed from: a, reason: collision with root package name */
    public final a f4470a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f4471b;

    /* renamed from: c, reason: collision with root package name */
    public AudioTrack f4472c;

    /* renamed from: d, reason: collision with root package name */
    public int f4473d;

    /* renamed from: e, reason: collision with root package name */
    public int f4474e;

    /* renamed from: f, reason: collision with root package name */
    public g f4475f;

    /* renamed from: g, reason: collision with root package name */
    public int f4476g;
    public boolean h;

    /* renamed from: i, reason: collision with root package name */
    public long f4477i;

    /* renamed from: j, reason: collision with root package name */
    public float f4478j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f4479k;

    /* renamed from: l, reason: collision with root package name */
    public long f4480l;

    /* renamed from: m, reason: collision with root package name */
    public long f4481m;

    /* renamed from: n, reason: collision with root package name */
    public Method f4482n;

    /* renamed from: o, reason: collision with root package name */
    public long f4483o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f4484p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f4485q;

    /* renamed from: r, reason: collision with root package name */
    public long f4486r;

    /* renamed from: s, reason: collision with root package name */
    public long f4487s;

    /* renamed from: t, reason: collision with root package name */
    public long f4488t;
    public long u;

    /* renamed from: v, reason: collision with root package name */
    public long f4489v;

    /* renamed from: w, reason: collision with root package name */
    public int f4490w;

    /* renamed from: x, reason: collision with root package name */
    public int f4491x;

    /* renamed from: y, reason: collision with root package name */
    public long f4492y;

    /* renamed from: z, reason: collision with root package name */
    public long f4493z;

    /* compiled from: AudioTrackPositionTracker.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(long j10);

        void b(int i10, long j10);

        void c(long j10);

        void d(long j10, long j11, long j12, long j13);

        void e(long j10, long j11, long j12, long j13);
    }

    public b(DefaultAudioSink.j jVar) {
        this.f4470a = jVar;
        if (y.f11361a >= 18) {
            try {
                this.f4482n = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f4471b = new long[10];
    }

    public final long a() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j10 = this.f4492y;
        if (j10 != -9223372036854775807L) {
            return Math.min(this.B, this.A + ((y.t((elapsedRealtime * 1000) - j10, this.f4478j) * this.f4476g) / 1000000));
        }
        if (elapsedRealtime - this.f4487s >= 5) {
            AudioTrack audioTrack = this.f4472c;
            audioTrack.getClass();
            int playState = audioTrack.getPlayState();
            if (playState != 1) {
                long playbackHeadPosition = audioTrack.getPlaybackHeadPosition() & 4294967295L;
                if (this.h) {
                    if (playState == 2 && playbackHeadPosition == 0) {
                        this.f4489v = this.f4488t;
                    }
                    playbackHeadPosition += this.f4489v;
                }
                if (y.f11361a <= 29) {
                    if (playbackHeadPosition == 0 && this.f4488t > 0 && playState == 3) {
                        if (this.f4493z == -9223372036854775807L) {
                            this.f4493z = elapsedRealtime;
                        }
                    } else {
                        this.f4493z = -9223372036854775807L;
                    }
                }
                if (this.f4488t > playbackHeadPosition) {
                    this.u++;
                }
                this.f4488t = playbackHeadPosition;
            }
            this.f4487s = elapsedRealtime;
        }
        return this.f4488t + (this.u << 32);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(long j10) {
        boolean z10;
        if (j10 > a()) {
            return true;
        }
        if (this.h) {
            AudioTrack audioTrack = this.f4472c;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 2 && a() == 0) {
                z10 = true;
                if (!z10) {
                    return true;
                }
                return false;
            }
        }
        z10 = false;
        if (!z10) {
        }
    }

    public final void c() {
        this.f4480l = 0L;
        this.f4491x = 0;
        this.f4490w = 0;
        this.f4481m = 0L;
        this.D = 0L;
        this.G = 0L;
        this.f4479k = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
    
        if (r4 != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(AudioTrack audioTrack, boolean z10, int i10, int i11, int i12) {
        boolean z11;
        long j10;
        boolean z12;
        this.f4472c = audioTrack;
        this.f4473d = i11;
        this.f4474e = i12;
        this.f4475f = new g(audioTrack);
        this.f4476g = audioTrack.getSampleRate();
        if (z10) {
            z11 = true;
            if (y.f11361a < 23 && (i10 == 5 || i10 == 6)) {
                z12 = true;
            } else {
                z12 = false;
            }
        }
        z11 = false;
        this.h = z11;
        boolean H = y.H(i10);
        this.f4485q = H;
        if (H) {
            j10 = ((i12 / i11) * 1000000) / this.f4476g;
        } else {
            j10 = -9223372036854775807L;
        }
        this.f4477i = j10;
        this.f4488t = 0L;
        this.u = 0L;
        this.f4489v = 0L;
        this.f4484p = false;
        this.f4492y = -9223372036854775807L;
        this.f4493z = -9223372036854775807L;
        this.f4486r = 0L;
        this.f4483o = 0L;
        this.f4478j = 1.0f;
    }
}
