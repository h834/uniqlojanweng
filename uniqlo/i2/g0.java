package i2;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import androidx.media3.common.ParserException;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.i;
import androidx.media3.common.k;
import androidx.media3.common.t;
import androidx.media3.common.x;
import androidx.media3.datasource.FileDataSource;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.datasource.UdpDataSource;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.UnsupportedDrmException;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.source.i;
import com.facebook.stetho.websocket.CloseCodes;
import i2.b;
import i2.e0;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import xd.t;

/* compiled from: MediaMetricsListener.java */
/* loaded from: classes.dex */
public final class g0 implements i2.b, h0 {
    public boolean A;

    /* renamed from: a, reason: collision with root package name */
    public final Context f16817a;

    /* renamed from: b, reason: collision with root package name */
    public final e0 f16818b;

    /* renamed from: c, reason: collision with root package name */
    public final PlaybackSession f16819c;

    /* renamed from: i, reason: collision with root package name */
    public String f16824i;

    /* renamed from: j, reason: collision with root package name */
    public PlaybackMetrics.Builder f16825j;

    /* renamed from: k, reason: collision with root package name */
    public int f16826k;

    /* renamed from: n, reason: collision with root package name */
    public PlaybackException f16829n;

    /* renamed from: o, reason: collision with root package name */
    public b f16830o;

    /* renamed from: p, reason: collision with root package name */
    public b f16831p;

    /* renamed from: q, reason: collision with root package name */
    public b f16832q;

    /* renamed from: r, reason: collision with root package name */
    public androidx.media3.common.i f16833r;

    /* renamed from: s, reason: collision with root package name */
    public androidx.media3.common.i f16834s;

    /* renamed from: t, reason: collision with root package name */
    public androidx.media3.common.i f16835t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public int f16836v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f16837w;

    /* renamed from: x, reason: collision with root package name */
    public int f16838x;

    /* renamed from: y, reason: collision with root package name */
    public int f16839y;

    /* renamed from: z, reason: collision with root package name */
    public int f16840z;

    /* renamed from: e, reason: collision with root package name */
    public final t.c f16821e = new t.c();

    /* renamed from: f, reason: collision with root package name */
    public final t.b f16822f = new t.b();
    public final HashMap<String, Long> h = new HashMap<>();

    /* renamed from: g, reason: collision with root package name */
    public final HashMap<String, Long> f16823g = new HashMap<>();

    /* renamed from: d, reason: collision with root package name */
    public final long f16820d = SystemClock.elapsedRealtime();

    /* renamed from: l, reason: collision with root package name */
    public int f16827l = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f16828m = 0;

    /* compiled from: MediaMetricsListener.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f16841a;

        /* renamed from: b, reason: collision with root package name */
        public final int f16842b;

        public a(int i10, int i11) {
            this.f16841a = i10;
            this.f16842b = i11;
        }
    }

    /* compiled from: MediaMetricsListener.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final androidx.media3.common.i f16843a;

        /* renamed from: b, reason: collision with root package name */
        public final int f16844b;

        /* renamed from: c, reason: collision with root package name */
        public final String f16845c;

        public b(androidx.media3.common.i iVar, int i10, String str) {
            this.f16843a = iVar;
            this.f16844b = i10;
            this.f16845c = str;
        }
    }

    public g0(Context context, PlaybackSession playbackSession) {
        this.f16817a = context.getApplicationContext();
        this.f16819c = playbackSession;
        e0 e0Var = new e0();
        this.f16818b = e0Var;
        e0Var.f16803d = this;
    }

    public static int k(int i10) {
        switch (d2.y.r(i10)) {
            case 6002:
                return 24;
            case 6003:
                return 28;
            case 6004:
                return 25;
            case 6005:
                return 26;
            default:
                return 27;
        }
    }

    @Override // i2.b
    public final void a(int i10) {
        if (i10 == 1) {
            this.u = true;
        }
        this.f16826k = i10;
    }

    @Override // i2.b
    public final void b(androidx.media3.common.y yVar) {
        b bVar = this.f16830o;
        if (bVar != null) {
            androidx.media3.common.i iVar = bVar.f16843a;
            if (iVar.f3978z == -1) {
                i.a aVar = new i.a(iVar);
                aVar.f3993p = yVar.f4322a;
                aVar.f3994q = yVar.f4323b;
                this.f16830o = new b(new androidx.media3.common.i(aVar), bVar.f16844b, bVar.f16845c);
            }
        }
    }

    @Override // i2.b
    public final void c(h2.f fVar) {
        this.f16838x += fVar.f15249g;
        this.f16839y += fVar.f15247e;
    }

    @Override // i2.b
    public final void d(b.a aVar, t2.k kVar) {
        String str;
        if (aVar.f16763d == null) {
            return;
        }
        androidx.media3.common.i iVar = kVar.f31423c;
        iVar.getClass();
        e0 e0Var = this.f16818b;
        i.b bVar = aVar.f16763d;
        bVar.getClass();
        androidx.media3.common.t tVar = aVar.f16761b;
        synchronized (e0Var) {
            str = e0Var.a(tVar.g(bVar.f156a, e0Var.f16801b).f4215c, bVar).f16806a;
        }
        b bVar2 = new b(iVar, kVar.f31424d, str);
        int i10 = kVar.f31422b;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        this.f16832q = bVar2;
                        return;
                    }
                    return;
                }
            } else {
                this.f16831p = bVar2;
                return;
            }
        }
        this.f16830o = bVar2;
    }

    @Override // i2.b
    public final void e(b.a aVar, int i10, long j10) {
        String str;
        long longValue;
        i.b bVar = aVar.f16763d;
        if (bVar != null) {
            e0 e0Var = this.f16818b;
            androidx.media3.common.t tVar = aVar.f16761b;
            synchronized (e0Var) {
                str = e0Var.a(tVar.g(bVar.f156a, e0Var.f16801b).f4215c, bVar).f16806a;
            }
            HashMap<String, Long> hashMap = this.h;
            Long l10 = hashMap.get(str);
            HashMap<String, Long> hashMap2 = this.f16823g;
            Long l11 = hashMap2.get(str);
            long j11 = 0;
            if (l10 == null) {
                longValue = 0;
            } else {
                longValue = l10.longValue();
            }
            hashMap.put(str, Long.valueOf(longValue + j10));
            if (l11 != null) {
                j11 = l11.longValue();
            }
            hashMap2.put(str, Long.valueOf(j11 + i10));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0510 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // i2.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(androidx.media3.common.p pVar, b.C0231b c0231b) {
        boolean z10;
        int i10;
        boolean z11;
        int i11;
        int i12;
        a aVar;
        a aVar2;
        int i13;
        a aVar3;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        d2.o b9;
        int i22;
        int i23;
        int i24;
        h0 h0Var;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        androidx.media3.common.g gVar;
        int i31;
        if (c0231b.f16769a.b() == 0) {
            return;
        }
        int i32 = 0;
        while (true) {
            boolean z12 = true;
            if (i32 >= c0231b.f16769a.b()) {
                break;
            }
            int a10 = c0231b.f16769a.a(i32);
            b.a aVar4 = c0231b.f16770b.get(a10);
            aVar4.getClass();
            if (a10 == 0) {
                e0 e0Var = this.f16818b;
                synchronized (e0Var) {
                    e0Var.f16803d.getClass();
                    androidx.media3.common.t tVar = e0Var.f16804e;
                    e0Var.f16804e = aVar4.f16761b;
                    Iterator<e0.a> it = e0Var.f16802c.values().iterator();
                    while (it.hasNext()) {
                        e0.a next = it.next();
                        if (!next.b(tVar, e0Var.f16804e) || next.a(aVar4)) {
                            it.remove();
                            if (next.f16810e) {
                                if (next.f16806a.equals(e0Var.f16805f)) {
                                    e0Var.f16805f = null;
                                }
                                ((g0) e0Var.f16803d).n(aVar4, next.f16806a);
                            }
                        }
                    }
                    e0Var.b(aVar4);
                }
            } else if (a10 == 11) {
                e0 e0Var2 = this.f16818b;
                int i33 = this.f16826k;
                synchronized (e0Var2) {
                    e0Var2.f16803d.getClass();
                    if (i33 != 0) {
                        z12 = false;
                    }
                    Iterator<e0.a> it2 = e0Var2.f16802c.values().iterator();
                    while (it2.hasNext()) {
                        e0.a next2 = it2.next();
                        if (next2.a(aVar4)) {
                            it2.remove();
                            if (next2.f16810e) {
                                boolean equals = next2.f16806a.equals(e0Var2.f16805f);
                                if (z12 && equals) {
                                    boolean z13 = next2.f16811f;
                                }
                                if (equals) {
                                    e0Var2.f16805f = null;
                                }
                                ((g0) e0Var2.f16803d).n(aVar4, next2.f16806a);
                            }
                        }
                    }
                    e0Var2.b(aVar4);
                }
            } else {
                this.f16818b.c(aVar4);
            }
            i32++;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (c0231b.a(0)) {
            b.a aVar5 = c0231b.f16770b.get(0);
            aVar5.getClass();
            if (this.f16825j != null) {
                l(aVar5.f16761b, aVar5.f16763d);
            }
        }
        if (c0231b.a(2) && this.f16825j != null) {
            t.b listIterator = pVar.A().f4311a.listIterator(0);
            loop3: while (true) {
                if (listIterator.hasNext()) {
                    x.a aVar6 = (x.a) listIterator.next();
                    for (int i34 = 0; i34 < aVar6.f4316a; i34++) {
                        if (aVar6.f4320e[i34] && (gVar = aVar6.f4317b.f4243d[i34].f3975w) != null) {
                            break loop3;
                        }
                    }
                } else {
                    gVar = null;
                    break;
                }
            }
            if (gVar != null) {
                PlaybackMetrics.Builder builder = this.f16825j;
                int i35 = 0;
                while (true) {
                    if (i35 < gVar.f3931d) {
                        UUID uuid = gVar.f3928a[i35].f3933b;
                        if (uuid.equals(a2.g.f150d)) {
                            i31 = 3;
                            break;
                        } else if (uuid.equals(a2.g.f151e)) {
                            i31 = 2;
                            break;
                        } else {
                            if (uuid.equals(a2.g.f149c)) {
                                i31 = 6;
                                break;
                            }
                            i35++;
                        }
                    } else {
                        i31 = 1;
                        break;
                    }
                }
                builder.setDrmType(i31);
            }
        }
        if (c0231b.a(CloseCodes.UNEXPECTED_CONDITION)) {
            this.f16840z++;
        }
        PlaybackException playbackException = this.f16829n;
        if (playbackException == null) {
            i16 = 1;
            i17 = 2;
            i11 = 7;
            i12 = 8;
        } else {
            if (this.f16836v == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            int i36 = playbackException.f3870a;
            if (i36 == 1001) {
                aVar = new a(20, 0);
            } else {
                if (playbackException instanceof ExoPlaybackException) {
                    ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
                    if (exoPlaybackException.f4396c == 1) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    i10 = exoPlaybackException.f4400i;
                } else {
                    i10 = 0;
                    z11 = false;
                }
                Throwable cause = playbackException.getCause();
                cause.getClass();
                if (cause instanceof IOException) {
                    if (cause instanceof HttpDataSource.InvalidResponseCodeException) {
                        aVar = new a(5, ((HttpDataSource.InvalidResponseCodeException) cause).f4341d);
                    } else {
                        if (!(cause instanceof HttpDataSource.InvalidContentTypeException) && !(cause instanceof ParserException)) {
                            boolean z14 = cause instanceof HttpDataSource.HttpDataSourceException;
                            if (!z14 && !(cause instanceof UdpDataSource.UdpDataSourceException)) {
                                if (i36 == 1002) {
                                    aVar = new a(21, 0);
                                } else if (cause instanceof DrmSession.DrmSessionException) {
                                    Throwable cause2 = cause.getCause();
                                    cause2.getClass();
                                    int i37 = d2.y.f11361a;
                                    if (i37 >= 21 && (cause2 instanceof MediaDrm.MediaDrmStateException)) {
                                        int s10 = d2.y.s(((MediaDrm.MediaDrmStateException) cause2).getDiagnosticInfo());
                                        aVar = new a(k(s10), s10);
                                    } else if (i37 >= 23 && (cause2 instanceof MediaDrmResetException)) {
                                        aVar = new a(27, 0);
                                    } else if (i37 >= 18 && (cause2 instanceof NotProvisionedException)) {
                                        aVar = new a(24, 0);
                                    } else if (i37 >= 18 && (cause2 instanceof DeniedByServerException)) {
                                        aVar = new a(29, 0);
                                    } else if (cause2 instanceof UnsupportedDrmException) {
                                        aVar = new a(23, 0);
                                    } else if (cause2 instanceof DefaultDrmSessionManager.MissingSchemeDataException) {
                                        aVar = new a(28, 0);
                                    } else {
                                        aVar = new a(30, 0);
                                    }
                                } else if ((cause instanceof FileDataSource.FileDataSourceException) && (cause.getCause() instanceof FileNotFoundException)) {
                                    Throwable cause3 = cause.getCause();
                                    cause3.getClass();
                                    Throwable cause4 = cause3.getCause();
                                    if (d2.y.f11361a >= 21 && (cause4 instanceof ErrnoException) && ((ErrnoException) cause4).errno == OsConstants.EACCES) {
                                        aVar = new a(32, 0);
                                    } else {
                                        aVar = new a(31, 0);
                                    }
                                } else {
                                    aVar = new a(9, 0);
                                }
                            } else {
                                d2.o b10 = d2.o.b(this.f16817a);
                                synchronized (b10.f11333c) {
                                    i15 = b10.f11334d;
                                }
                                if (i15 == 1) {
                                    aVar = new a(3, 0);
                                } else {
                                    Throwable cause5 = cause.getCause();
                                    if (cause5 instanceof UnknownHostException) {
                                        aVar = new a(6, 0);
                                        i11 = 7;
                                        i12 = 8;
                                        this.f16819c.reportPlaybackErrorEvent(new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.f16820d).setErrorCode(aVar.f16841a).setSubErrorCode(aVar.f16842b).setException(playbackException).build());
                                        i16 = 1;
                                        this.A = true;
                                        this.f16829n = null;
                                        i17 = 2;
                                    } else {
                                        if (cause5 instanceof SocketTimeoutException) {
                                            i11 = 7;
                                            aVar3 = new a(7, 0);
                                        } else {
                                            i11 = 7;
                                            if (z14 && ((HttpDataSource.HttpDataSourceException) cause).f4340c == 1) {
                                                aVar3 = new a(4, 0);
                                            } else {
                                                i13 = 8;
                                                aVar3 = new a(8, 0);
                                            }
                                        }
                                        i13 = 8;
                                    }
                                }
                            }
                        } else {
                            i13 = 8;
                            i11 = 7;
                            if (z10) {
                                i14 = 10;
                            } else {
                                i14 = 11;
                            }
                            aVar3 = new a(i14, 0);
                        }
                        aVar = aVar3;
                        i12 = i13;
                    }
                } else {
                    i11 = 7;
                    i12 = 8;
                    if (z11 && (i10 == 0 || i10 == 1)) {
                        aVar2 = new a(35, 0);
                    } else if (z11 && i10 == 3) {
                        aVar2 = new a(15, 0);
                    } else if (z11 && i10 == 2) {
                        aVar2 = new a(23, 0);
                    } else {
                        if (cause instanceof MediaCodecRenderer.DecoderInitializationException) {
                            aVar = new a(13, d2.y.s(((MediaCodecRenderer.DecoderInitializationException) cause).f4837d));
                        } else if (cause instanceof MediaCodecDecoderException) {
                            aVar = new a(14, d2.y.s(((MediaCodecDecoderException) cause).f4804a));
                        } else if (cause instanceof OutOfMemoryError) {
                            aVar = new a(14, 0);
                        } else if (cause instanceof AudioSink.InitializationException) {
                            aVar = new a(17, ((AudioSink.InitializationException) cause).f4404a);
                        } else if (cause instanceof AudioSink.WriteException) {
                            aVar = new a(18, ((AudioSink.WriteException) cause).f4406a);
                        } else if (d2.y.f11361a >= 16 && (cause instanceof MediaCodec.CryptoException)) {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            aVar = new a(k(errorCode), errorCode);
                        } else {
                            aVar = new a(22, 0);
                        }
                        this.f16819c.reportPlaybackErrorEvent(new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.f16820d).setErrorCode(aVar.f16841a).setSubErrorCode(aVar.f16842b).setException(playbackException).build());
                        i16 = 1;
                        this.A = true;
                        this.f16829n = null;
                        i17 = 2;
                    }
                    aVar = aVar2;
                }
                this.f16819c.reportPlaybackErrorEvent(new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.f16820d).setErrorCode(aVar.f16841a).setSubErrorCode(aVar.f16842b).setException(playbackException).build());
                i16 = 1;
                this.A = true;
                this.f16829n = null;
                i17 = 2;
            }
            i11 = 7;
            i12 = 8;
            this.f16819c.reportPlaybackErrorEvent(new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.f16820d).setErrorCode(aVar.f16841a).setSubErrorCode(aVar.f16842b).setException(playbackException).build());
            i16 = 1;
            this.A = true;
            this.f16829n = null;
            i17 = 2;
        }
        if (c0231b.a(i17)) {
            androidx.media3.common.x A = pVar.A();
            boolean a11 = A.a(i17);
            boolean a12 = A.a(i16);
            boolean a13 = A.a(3);
            if (!a11 && !a12 && !a13) {
                i18 = 9;
                i20 = 3;
                i19 = 10;
            } else {
                if (!a11 && !d2.y.a(this.f16833r, null)) {
                    if (this.f16833r == null) {
                        i30 = 1;
                    } else {
                        i30 = 0;
                    }
                    this.f16833r = null;
                    i18 = 9;
                    i19 = 10;
                    i21 = 13;
                    i20 = 3;
                    o(1, elapsedRealtime, null, i30);
                } else {
                    i18 = 9;
                    i20 = 3;
                    i19 = 10;
                    i21 = 13;
                }
                if (!a12 && !d2.y.a(this.f16834s, null)) {
                    if (this.f16834s == null) {
                        i29 = 1;
                    } else {
                        i29 = 0;
                    }
                    this.f16834s = null;
                    o(0, elapsedRealtime, null, i29);
                }
                if (!a13 && !d2.y.a(this.f16835t, null)) {
                    if (this.f16835t == null) {
                        i28 = 1;
                    } else {
                        i28 = 0;
                    }
                    this.f16835t = null;
                    o(2, elapsedRealtime, null, i28);
                }
                if (i(this.f16830o)) {
                    b bVar = this.f16830o;
                    androidx.media3.common.i iVar = bVar.f16843a;
                    if (iVar.f3978z != -1) {
                        int i38 = bVar.f16844b;
                        if (!d2.y.a(this.f16833r, iVar)) {
                            if (this.f16833r == null && i38 == 0) {
                                i27 = 1;
                            } else {
                                i27 = i38;
                            }
                            this.f16833r = iVar;
                            o(1, elapsedRealtime, iVar, i27);
                        }
                        this.f16830o = null;
                    }
                }
                if (i(this.f16831p)) {
                    b bVar2 = this.f16831p;
                    androidx.media3.common.i iVar2 = bVar2.f16843a;
                    int i39 = bVar2.f16844b;
                    if (!d2.y.a(this.f16834s, iVar2)) {
                        if (this.f16834s == null && i39 == 0) {
                            i26 = 1;
                        } else {
                            i26 = i39;
                        }
                        this.f16834s = iVar2;
                        o(0, elapsedRealtime, iVar2, i26);
                    }
                    this.f16831p = null;
                }
                if (i(this.f16832q)) {
                    b bVar3 = this.f16832q;
                    androidx.media3.common.i iVar3 = bVar3.f16843a;
                    int i40 = bVar3.f16844b;
                    if (!d2.y.a(this.f16835t, iVar3)) {
                        if (this.f16835t == null && i40 == 0) {
                            i25 = 1;
                        } else {
                            i25 = i40;
                        }
                        this.f16835t = iVar3;
                        o(2, elapsedRealtime, iVar3, i25);
                    }
                    this.f16832q = null;
                }
                b9 = d2.o.b(this.f16817a);
                synchronized (b9.f11333c) {
                    i22 = b9.f11334d;
                }
                switch (i22) {
                    case 0:
                        i23 = 0;
                        break;
                    case 1:
                        i23 = i18;
                        break;
                    case 2:
                        i23 = 2;
                        break;
                    case 3:
                        i23 = 4;
                        break;
                    case 4:
                        i23 = 5;
                        break;
                    case 5:
                        i23 = 6;
                        break;
                    case 6:
                    case 8:
                    default:
                        i23 = 1;
                        break;
                    case 7:
                        i23 = i20;
                        break;
                    case 9:
                        i23 = i12;
                        break;
                    case 10:
                        i23 = i11;
                        break;
                }
                if (i23 != this.f16828m) {
                    this.f16828m = i23;
                    this.f16819c.reportNetworkEvent(new NetworkEvent.Builder().setNetworkType(i23).setTimeSinceCreatedMillis(elapsedRealtime - this.f16820d).build());
                }
                if (pVar.z() != 2) {
                    this.u = false;
                }
                if (pVar.v() == null) {
                    this.f16837w = false;
                } else if (c0231b.a(i19)) {
                    this.f16837w = true;
                }
                int z15 = pVar.z();
                if (this.u) {
                    i24 = 5;
                } else if (this.f16837w) {
                    i24 = i21;
                } else if (z15 == 4) {
                    i24 = 11;
                } else if (z15 == 2) {
                    int i41 = this.f16827l;
                    if (i41 != 0 && i41 != 2) {
                        if (!pVar.j()) {
                            i24 = i11;
                        } else if (pVar.N() != 0) {
                            i24 = i19;
                        } else {
                            i24 = 6;
                        }
                    } else {
                        i24 = 2;
                    }
                } else if (z15 == i20) {
                    if (!pVar.j()) {
                        i24 = 4;
                    } else if (pVar.N() != 0) {
                        i24 = i18;
                    } else {
                        i24 = i20;
                    }
                } else if (z15 == 1 && this.f16827l != 0) {
                    i24 = 12;
                } else {
                    i24 = this.f16827l;
                }
                if (this.f16827l != i24) {
                    this.f16827l = i24;
                    this.A = true;
                    this.f16819c.reportPlaybackStateEvent(new PlaybackStateEvent.Builder().setState(this.f16827l).setTimeSinceCreatedMillis(elapsedRealtime - this.f16820d).build());
                }
                if (c0231b.a(1028)) {
                    e0 e0Var3 = this.f16818b;
                    b.a aVar7 = c0231b.f16770b.get(1028);
                    aVar7.getClass();
                    synchronized (e0Var3) {
                        e0Var3.f16805f = null;
                        Iterator<e0.a> it3 = e0Var3.f16802c.values().iterator();
                        while (it3.hasNext()) {
                            e0.a next3 = it3.next();
                            it3.remove();
                            if (next3.f16810e && (h0Var = e0Var3.f16803d) != null) {
                                ((g0) h0Var).n(aVar7, next3.f16806a);
                            }
                        }
                    }
                    return;
                }
                return;
            }
        } else {
            i18 = 9;
            i19 = 10;
            i20 = 3;
        }
        i21 = 13;
        if (i(this.f16830o)) {
        }
        if (i(this.f16831p)) {
        }
        if (i(this.f16832q)) {
        }
        b9 = d2.o.b(this.f16817a);
        synchronized (b9.f11333c) {
        }
    }

    @Override // i2.b
    public final void g(t2.k kVar) {
        this.f16836v = kVar.f31421a;
    }

    @Override // i2.b
    public final void h(PlaybackException playbackException) {
        this.f16829n = playbackException;
    }

    public final boolean i(b bVar) {
        String str;
        if (bVar != null) {
            String str2 = bVar.f16845c;
            e0 e0Var = this.f16818b;
            synchronized (e0Var) {
                str = e0Var.f16805f;
            }
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public final void j() {
        long longValue;
        long longValue2;
        int i10;
        PlaybackMetrics build;
        PlaybackMetrics.Builder builder = this.f16825j;
        if (builder != null && this.A) {
            builder.setAudioUnderrunCount(this.f16840z);
            this.f16825j.setVideoFramesDropped(this.f16838x);
            this.f16825j.setVideoFramesPlayed(this.f16839y);
            Long l10 = this.f16823g.get(this.f16824i);
            PlaybackMetrics.Builder builder2 = this.f16825j;
            if (l10 == null) {
                longValue = 0;
            } else {
                longValue = l10.longValue();
            }
            builder2.setNetworkTransferDurationMillis(longValue);
            Long l11 = this.h.get(this.f16824i);
            PlaybackMetrics.Builder builder3 = this.f16825j;
            if (l11 == null) {
                longValue2 = 0;
            } else {
                longValue2 = l11.longValue();
            }
            builder3.setNetworkBytesRead(longValue2);
            PlaybackMetrics.Builder builder4 = this.f16825j;
            if (l11 != null && l11.longValue() > 0) {
                i10 = 1;
            } else {
                i10 = 0;
            }
            builder4.setStreamSource(i10);
            build = this.f16825j.build();
            this.f16819c.reportPlaybackMetrics(build);
        }
        this.f16825j = null;
        this.f16824i = null;
        this.f16840z = 0;
        this.f16838x = 0;
        this.f16839y = 0;
        this.f16833r = null;
        this.f16834s = null;
        this.f16835t = null;
        this.A = false;
    }

    public final void l(androidx.media3.common.t tVar, i.b bVar) {
        int b9;
        PlaybackMetrics.Builder builder = this.f16825j;
        if (bVar == null || (b9 = tVar.b(bVar.f156a)) == -1) {
            return;
        }
        t.b bVar2 = this.f16822f;
        int i10 = 0;
        tVar.f(b9, bVar2, false);
        int i11 = bVar2.f4215c;
        t.c cVar = this.f16821e;
        tVar.m(i11, cVar);
        k.g gVar = cVar.f4223c.f4015b;
        int i12 = 2;
        if (gVar != null) {
            int E = d2.y.E(gVar.f4079a, gVar.f4080b);
            if (E != 0) {
                if (E != 1) {
                    if (E != 2) {
                        i10 = 1;
                    } else {
                        i10 = 4;
                    }
                } else {
                    i10 = 5;
                }
            } else {
                i10 = 3;
            }
        }
        builder.setStreamType(i10);
        if (cVar.f4233v != -9223372036854775807L && !cVar.f4232t && !cVar.f4229q && !cVar.a()) {
            builder.setMediaDurationMillis(d2.y.U(cVar.f4233v));
        }
        if (!cVar.a()) {
            i12 = 1;
        }
        builder.setPlaybackType(i12);
        this.A = true;
    }

    public final void m(b.a aVar, String str) {
        i.b bVar = aVar.f16763d;
        if (bVar != null && bVar.a()) {
            return;
        }
        j();
        this.f16824i = str;
        this.f16825j = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.0.2");
        l(aVar.f16761b, bVar);
    }

    public final void n(b.a aVar, String str) {
        i.b bVar = aVar.f16763d;
        if ((bVar == null || !bVar.a()) && str.equals(this.f16824i)) {
            j();
        }
        this.f16823g.remove(str);
        this.h.remove(str);
    }

    public final void o(int i10, long j10, androidx.media3.common.i iVar, int i11) {
        int i12;
        String str;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i10).setTimeSinceCreatedMillis(j10 - this.f16820d);
        if (iVar != null) {
            timeSinceCreatedMillis.setTrackState(1);
            if (i11 != 1) {
                i12 = 3;
                if (i11 != 2) {
                    if (i11 != 3) {
                        i12 = 1;
                    } else {
                        i12 = 4;
                    }
                }
            } else {
                i12 = 2;
            }
            timeSinceCreatedMillis.setTrackChangeReason(i12);
            String str2 = iVar.f3972s;
            if (str2 != null) {
                timeSinceCreatedMillis.setContainerMimeType(str2);
            }
            String str3 = iVar.f3973t;
            if (str3 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str3);
            }
            String str4 = iVar.f3970q;
            if (str4 != null) {
                timeSinceCreatedMillis.setCodecName(str4);
            }
            int i13 = iVar.f3969p;
            if (i13 != -1) {
                timeSinceCreatedMillis.setBitrate(i13);
            }
            int i14 = iVar.f3977y;
            if (i14 != -1) {
                timeSinceCreatedMillis.setWidth(i14);
            }
            int i15 = iVar.f3978z;
            if (i15 != -1) {
                timeSinceCreatedMillis.setHeight(i15);
            }
            int i16 = iVar.G;
            if (i16 != -1) {
                timeSinceCreatedMillis.setChannelCount(i16);
            }
            int i17 = iVar.H;
            if (i17 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i17);
            }
            String str5 = iVar.f3964c;
            if (str5 != null) {
                int i18 = d2.y.f11361a;
                String[] split = str5.split("-", -1);
                String str6 = split[0];
                if (split.length >= 2) {
                    str = split[1];
                } else {
                    str = null;
                }
                Pair create = Pair.create(str6, str);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f10 = iVar.A;
            if (f10 != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f10);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.A = true;
        this.f16819c.reportTrackChangeEvent(timeSinceCreatedMillis.build());
    }
}
