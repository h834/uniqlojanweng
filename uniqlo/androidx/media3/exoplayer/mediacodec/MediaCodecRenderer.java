package androidx.media3.exoplayer.mediacodec;

import ag.x;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.media3.common.i;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.exoplayer.mediacodec.c;
import b3.a0;
import b3.z;
import com.facebook.stetho.dumpapp.Framer;
import d2.k;
import d2.u;
import d2.y;
import h2.j0;
import i2.i0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;
import mp.t;
import p2.g;
import p2.h;
import t2.o;

/* loaded from: classes.dex */
public abstract class MediaCodecRenderer extends h2.e {
    public static final byte[] J0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, Framer.STDOUT_FRAME_PREFIX, -61, 39, 93, Framer.EXIT_FRAME_PREFIX};
    public final DecoderInputBuffer A;
    public boolean A0;
    public final g B;
    public boolean B0;
    public final ArrayList<Long> C;
    public boolean C0;
    public final MediaCodec.BufferInfo D;
    public boolean D0;
    public final ArrayDeque<b> E;
    public ExoPlaybackException E0;
    public i F;
    public h2.f F0;
    public i G;
    public b G0;
    public DrmSession H;
    public long H0;
    public DrmSession I;
    public boolean I0;
    public MediaCrypto J;
    public boolean K;
    public final long L;
    public float M;
    public float N;
    public c O;
    public i P;
    public MediaFormat Q;
    public boolean R;
    public float S;
    public ArrayDeque<d> T;
    public DecoderInitializationException U;
    public d V;
    public int W;
    public boolean X;
    public boolean Y;
    public boolean Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f4805a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f4806b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f4807c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f4808d0;
    public boolean e0;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f4809f0;
    public boolean g0;

    /* renamed from: h0, reason: collision with root package name */
    public h f4810h0;

    /* renamed from: i0, reason: collision with root package name */
    public long f4811i0;

    /* renamed from: j0, reason: collision with root package name */
    public int f4812j0;

    /* renamed from: k0, reason: collision with root package name */
    public int f4813k0;

    /* renamed from: l0, reason: collision with root package name */
    public ByteBuffer f4814l0;

    /* renamed from: m0, reason: collision with root package name */
    public boolean f4815m0;

    /* renamed from: n0, reason: collision with root package name */
    public boolean f4816n0;

    /* renamed from: o0, reason: collision with root package name */
    public boolean f4817o0;

    /* renamed from: p0, reason: collision with root package name */
    public boolean f4818p0;

    /* renamed from: q0, reason: collision with root package name */
    public boolean f4819q0;

    /* renamed from: r0, reason: collision with root package name */
    public boolean f4820r0;

    /* renamed from: s0, reason: collision with root package name */
    public int f4821s0;

    /* renamed from: t0, reason: collision with root package name */
    public int f4822t0;
    public final c.b u;

    /* renamed from: u0, reason: collision with root package name */
    public int f4823u0;

    /* renamed from: v, reason: collision with root package name */
    public final e f4824v;

    /* renamed from: v0, reason: collision with root package name */
    public boolean f4825v0;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f4826w;

    /* renamed from: w0, reason: collision with root package name */
    public boolean f4827w0;

    /* renamed from: x, reason: collision with root package name */
    public final float f4828x;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f4829x0;

    /* renamed from: y, reason: collision with root package name */
    public final DecoderInputBuffer f4830y;

    /* renamed from: y0, reason: collision with root package name */
    public long f4831y0;

    /* renamed from: z, reason: collision with root package name */
    public final DecoderInputBuffer f4832z;

    /* renamed from: z0, reason: collision with root package name */
    public long f4833z0;

    /* loaded from: classes.dex */
    public static final class a {
        public static void a(c.a aVar, i0 i0Var) {
            LogSessionId logSessionId;
            boolean equals;
            String stringId;
            i0.a aVar2 = i0Var.f16847a;
            aVar2.getClass();
            logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
            LogSessionId logSessionId2 = aVar2.f16849a;
            equals = logSessionId2.equals(logSessionId);
            if (!equals) {
                MediaFormat mediaFormat = aVar.f4859b;
                stringId = logSessionId2.getStringId();
                mediaFormat.setString("log-session-id", stringId);
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: d, reason: collision with root package name */
        public static final b f4838d = new b(-9223372036854775807L, -9223372036854775807L);

        /* renamed from: a, reason: collision with root package name */
        public final long f4839a;

        /* renamed from: b, reason: collision with root package name */
        public final long f4840b;

        /* renamed from: c, reason: collision with root package name */
        public final u f4841c = new u();

        public b(long j10, long j11) {
            this.f4839a = j10;
            this.f4840b = j11;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaCodecRenderer(int i10, androidx.media3.exoplayer.mediacodec.b bVar, boolean z10, float f10) {
        super(i10);
        x xVar = e.h;
        this.u = bVar;
        this.f4824v = xVar;
        this.f4826w = z10;
        this.f4828x = f10;
        this.f4830y = new DecoderInputBuffer(0);
        this.f4832z = new DecoderInputBuffer(0);
        this.A = new DecoderInputBuffer(2);
        g gVar = new g();
        this.B = gVar;
        this.C = new ArrayList<>();
        this.D = new MediaCodec.BufferInfo();
        this.M = 1.0f;
        this.N = 1.0f;
        this.L = -9223372036854775807L;
        this.E = new ArrayDeque<>();
        t0(b.f4838d);
        gVar.p(0);
        gVar.f4390c.order(ByteOrder.nativeOrder());
        this.S = -1.0f;
        this.W = 0;
        this.f4821s0 = 0;
        this.f4812j0 = -1;
        this.f4813k0 = -1;
        this.f4811i0 = -9223372036854775807L;
        this.f4831y0 = -9223372036854775807L;
        this.f4833z0 = -9223372036854775807L;
        this.H0 = -9223372036854775807L;
        this.f4822t0 = 0;
        this.f4823u0 = 0;
    }

    @Override // h2.e
    public void B() {
        this.F = null;
        t0(b.f4838d);
        this.E.clear();
        R();
    }

    @Override // h2.e
    public void D(long j10, boolean z10) {
        int i10;
        this.A0 = false;
        this.B0 = false;
        this.D0 = false;
        if (this.f4817o0) {
            this.B.n();
            this.A.n();
            this.f4818p0 = false;
        } else if (R()) {
            a0();
        }
        u uVar = this.G0.f4841c;
        synchronized (uVar) {
            i10 = uVar.f11353b;
        }
        if (i10 > 0) {
            this.C0 = true;
        }
        this.G0.f4841c.b();
        this.E.clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        if (r2 >= r7) goto L13;
     */
    @Override // h2.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(i[] iVarArr, long j10, long j11) {
        if (this.G0.f4840b == -9223372036854775807L) {
            t0(new b(-9223372036854775807L, j11));
            return;
        }
        ArrayDeque<b> arrayDeque = this.E;
        if (arrayDeque.isEmpty()) {
            long j12 = this.f4831y0;
            if (j12 != -9223372036854775807L) {
                long j13 = this.H0;
                if (j13 != -9223372036854775807L) {
                }
            }
            t0(new b(-9223372036854775807L, j11));
            if (this.G0.f4840b != -9223372036854775807L) {
                j0();
                return;
            }
            return;
        }
        arrayDeque.add(new b(this.f4831y0, j11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    public final boolean J(long j10, long j11) {
        boolean z10;
        boolean z11;
        g gVar;
        boolean z12;
        boolean z13;
        boolean z14;
        ac.g.i(!this.B0);
        g gVar2 = this.B;
        int i10 = gVar2.f27007r;
        if (i10 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (m0(j10, j11, null, gVar2.f4390c, this.f4813k0, 0, i10, gVar2.f4392e, gVar2.m(), gVar2.l(4), this.G)) {
                gVar = gVar2;
                i0(gVar.f27006q);
                gVar.n();
                z11 = 0;
            } else {
                return false;
            }
        } else {
            z11 = 0;
            gVar = gVar2;
        }
        if (this.A0) {
            this.B0 = true;
            return z11;
        }
        boolean z15 = this.f4818p0;
        DecoderInputBuffer decoderInputBuffer = this.A;
        if (z15) {
            ac.g.i(gVar.r(decoderInputBuffer));
            this.f4818p0 = z11;
        }
        if (this.f4819q0) {
            if (gVar.f27007r > 0) {
                z14 = true;
            } else {
                z14 = z11;
            }
            if (z14) {
                return true;
            }
            M();
            this.f4819q0 = z11;
            a0();
            if (!this.f4817o0) {
                return z11;
            }
        }
        ac.g.i(!this.A0);
        j0 j0Var = this.f15231b;
        j0Var.a();
        decoderInputBuffer.n();
        while (true) {
            decoderInputBuffer.n();
            int I = I(j0Var, decoderInputBuffer, z11);
            if (I != -5) {
                if (I != -4) {
                    if (I != -3) {
                        throw new IllegalStateException();
                    }
                } else {
                    if (decoderInputBuffer.l(4)) {
                        this.A0 = true;
                        break;
                    }
                    if (this.C0) {
                        i iVar = this.F;
                        iVar.getClass();
                        this.G = iVar;
                        g0(iVar, null);
                        this.C0 = z11;
                    }
                    decoderInputBuffer.q();
                    if (!gVar.r(decoderInputBuffer)) {
                        this.f4818p0 = true;
                        break;
                    }
                }
            } else {
                f0(j0Var);
                break;
            }
        }
        if (gVar.f27007r > 0) {
            z12 = true;
        } else {
            z12 = z11;
        }
        if (z12) {
            gVar.q();
        }
        if (gVar.f27007r > 0) {
            z13 = true;
        } else {
            z13 = z11;
        }
        if (z13 || this.A0 || this.f4819q0) {
            return true;
        }
        return z11;
    }

    public abstract h2.g K(d dVar, i iVar, i iVar2);

    public MediaCodecDecoderException L(IllegalStateException illegalStateException, d dVar) {
        return new MediaCodecDecoderException(illegalStateException, dVar);
    }

    public final void M() {
        this.f4819q0 = false;
        this.B.n();
        this.A.n();
        this.f4818p0 = false;
        this.f4817o0 = false;
    }

    public final boolean N() {
        if (this.f4825v0) {
            this.f4822t0 = 1;
            if (!this.Y && !this.f4805a0) {
                this.f4823u0 = 2;
            } else {
                this.f4823u0 = 3;
                return false;
            }
        } else {
            y0();
        }
        return true;
    }

    public final boolean O(long j10, long j11) {
        boolean z10;
        boolean z11;
        boolean z12;
        MediaCodec.BufferInfo bufferInfo;
        boolean m02;
        boolean z13;
        int i10;
        boolean z14;
        boolean z15;
        if (this.f4813k0 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        MediaCodec.BufferInfo bufferInfo2 = this.D;
        if (!z10) {
            if (this.f4806b0 && this.f4827w0) {
                try {
                    i10 = this.O.i(bufferInfo2);
                } catch (IllegalStateException unused) {
                    l0();
                    if (this.B0) {
                        o0();
                    }
                    return false;
                }
            } else {
                i10 = this.O.i(bufferInfo2);
            }
            if (i10 < 0) {
                if (i10 == -2) {
                    this.f4829x0 = true;
                    MediaFormat d5 = this.O.d();
                    if (this.W != 0 && d5.getInteger("width") == 32 && d5.getInteger("height") == 32) {
                        this.f4809f0 = true;
                    } else {
                        if (this.f4808d0) {
                            d5.setInteger("channel-count", 1);
                        }
                        this.Q = d5;
                        this.R = true;
                    }
                    return true;
                }
                if (this.g0 && (this.A0 || this.f4822t0 == 2)) {
                    l0();
                }
                return false;
            }
            if (this.f4809f0) {
                this.f4809f0 = false;
                this.O.k(i10, false);
                return true;
            }
            if (bufferInfo2.size == 0 && (bufferInfo2.flags & 4) != 0) {
                l0();
                return false;
            }
            this.f4813k0 = i10;
            ByteBuffer o10 = this.O.o(i10);
            this.f4814l0 = o10;
            if (o10 != null) {
                o10.position(bufferInfo2.offset);
                this.f4814l0.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            if (this.f4807c0 && bufferInfo2.presentationTimeUs == 0 && (bufferInfo2.flags & 4) != 0) {
                long j12 = this.f4831y0;
                if (j12 != -9223372036854775807L) {
                    bufferInfo2.presentationTimeUs = j12;
                }
            }
            long j13 = bufferInfo2.presentationTimeUs;
            ArrayList<Long> arrayList = this.C;
            int size = arrayList.size();
            int i11 = 0;
            while (true) {
                if (i11 < size) {
                    if (arrayList.get(i11).longValue() == j13) {
                        arrayList.remove(i11);
                        z14 = true;
                        break;
                    }
                    i11++;
                } else {
                    z14 = false;
                    break;
                }
            }
            this.f4815m0 = z14;
            long j14 = this.f4833z0;
            long j15 = bufferInfo2.presentationTimeUs;
            if (j14 == j15) {
                z15 = true;
            } else {
                z15 = false;
            }
            this.f4816n0 = z15;
            z0(j15);
        }
        if (this.f4806b0 && this.f4827w0) {
            try {
                z11 = true;
                z12 = false;
            } catch (IllegalStateException unused2) {
                z12 = false;
            }
            try {
                m02 = m0(j10, j11, this.O, this.f4814l0, this.f4813k0, bufferInfo2.flags, 1, bufferInfo2.presentationTimeUs, this.f4815m0, this.f4816n0, this.G);
                bufferInfo = bufferInfo2;
            } catch (IllegalStateException unused3) {
                l0();
                if (this.B0) {
                    o0();
                }
                return z12;
            }
        } else {
            z11 = true;
            z12 = false;
            bufferInfo = bufferInfo2;
            m02 = m0(j10, j11, this.O, this.f4814l0, this.f4813k0, bufferInfo2.flags, 1, bufferInfo2.presentationTimeUs, this.f4815m0, this.f4816n0, this.G);
        }
        if (m02) {
            i0(bufferInfo.presentationTimeUs);
            if ((bufferInfo.flags & 4) != 0) {
                z13 = z11;
            } else {
                z13 = z12;
            }
            this.f4813k0 = -1;
            this.f4814l0 = null;
            if (!z13) {
                return z11;
            }
            l0();
        }
        return z12;
    }

    public final boolean P() {
        boolean z10;
        g2.c cVar;
        c cVar2 = this.O;
        if (cVar2 == null || this.f4822t0 == 2 || this.A0) {
            return false;
        }
        int i10 = this.f4812j0;
        DecoderInputBuffer decoderInputBuffer = this.f4832z;
        if (i10 < 0) {
            int g4 = cVar2.g();
            this.f4812j0 = g4;
            if (g4 < 0) {
                return false;
            }
            decoderInputBuffer.f4390c = this.O.m(g4);
            decoderInputBuffer.n();
        }
        if (this.f4822t0 == 1) {
            if (!this.g0) {
                this.f4827w0 = true;
                this.O.j(this.f4812j0, 0, 4, 0L);
                this.f4812j0 = -1;
                decoderInputBuffer.f4390c = null;
            }
            this.f4822t0 = 2;
            return false;
        }
        if (this.e0) {
            this.e0 = false;
            decoderInputBuffer.f4390c.put(J0);
            this.O.j(this.f4812j0, 38, 0, 0L);
            this.f4812j0 = -1;
            decoderInputBuffer.f4390c = null;
            this.f4825v0 = true;
            return true;
        }
        if (this.f4821s0 == 1) {
            for (int i11 = 0; i11 < this.P.f3974v.size(); i11++) {
                decoderInputBuffer.f4390c.put(this.P.f3974v.get(i11));
            }
            this.f4821s0 = 2;
        }
        int position = decoderInputBuffer.f4390c.position();
        j0 j0Var = this.f15231b;
        j0Var.a();
        try {
            int I = I(j0Var, decoderInputBuffer, 0);
            if (h() || decoderInputBuffer.l(536870912)) {
                this.f4833z0 = this.f4831y0;
            }
            if (I == -3) {
                return false;
            }
            if (I == -5) {
                if (this.f4821s0 == 2) {
                    decoderInputBuffer.n();
                    this.f4821s0 = 1;
                }
                f0(j0Var);
                return true;
            }
            if (decoderInputBuffer.l(4)) {
                if (this.f4821s0 == 2) {
                    decoderInputBuffer.n();
                    this.f4821s0 = 1;
                }
                this.A0 = true;
                if (!this.f4825v0) {
                    l0();
                    return false;
                }
                try {
                    if (!this.g0) {
                        this.f4827w0 = true;
                        this.O.j(this.f4812j0, 0, 4, 0L);
                        this.f4812j0 = -1;
                        decoderInputBuffer.f4390c = null;
                    }
                    return false;
                } catch (MediaCodec.CryptoException e10) {
                    throw z(y.r(e10.getErrorCode()), this.F, e10, false);
                }
            }
            if (!this.f4825v0 && !decoderInputBuffer.l(1)) {
                decoderInputBuffer.n();
                if (this.f4821s0 == 2) {
                    this.f4821s0 = 1;
                }
                return true;
            }
            boolean l10 = decoderInputBuffer.l(1073741824);
            g2.c cVar3 = decoderInputBuffer.f4389b;
            if (l10) {
                if (position == 0) {
                    cVar3.getClass();
                } else {
                    if (cVar3.f14550d == null) {
                        int[] iArr = new int[1];
                        cVar3.f14550d = iArr;
                        cVar3.f14554i.numBytesOfClearData = iArr;
                    }
                    int[] iArr2 = cVar3.f14550d;
                    iArr2[0] = iArr2[0] + position;
                }
            }
            if (this.X && !l10) {
                ByteBuffer byteBuffer = decoderInputBuffer.f4390c;
                byte[] bArr = a0.f6390a;
                int position2 = byteBuffer.position();
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    int i14 = i12 + 1;
                    if (i14 < position2) {
                        int i15 = byteBuffer.get(i12) & 255;
                        if (i13 == 3) {
                            if (i15 == 1 && (byteBuffer.get(i14) & 31) == 7) {
                                ByteBuffer duplicate = byteBuffer.duplicate();
                                duplicate.position(i12 - 3);
                                duplicate.limit(position2);
                                byteBuffer.position(0);
                                byteBuffer.put(duplicate);
                                break;
                            }
                        } else if (i15 == 0) {
                            i13++;
                        }
                        if (i15 != 0) {
                            i13 = 0;
                        }
                        i12 = i14;
                    } else {
                        byteBuffer.clear();
                        break;
                    }
                }
                if (decoderInputBuffer.f4390c.position() == 0) {
                    return true;
                }
                this.X = false;
            }
            long j10 = decoderInputBuffer.f4392e;
            h hVar = this.f4810h0;
            if (hVar != null) {
                i iVar = this.F;
                if (hVar.f27010b == 0) {
                    hVar.f27009a = j10;
                }
                if (!hVar.f27011c) {
                    ByteBuffer byteBuffer2 = decoderInputBuffer.f4390c;
                    byteBuffer2.getClass();
                    int i16 = 0;
                    int i17 = 0;
                    for (int i18 = 4; i16 < i18; i18 = 4) {
                        i17 = (i17 << 8) | (byteBuffer2.get(i16) & 255);
                        i16++;
                    }
                    int b9 = z.b(i17);
                    if (b9 == -1) {
                        hVar.f27011c = true;
                        hVar.f27010b = 0L;
                        hVar.f27009a = decoderInputBuffer.f4392e;
                        k.f("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
                        j10 = decoderInputBuffer.f4392e;
                    } else {
                        z10 = l10;
                        long max = Math.max(0L, ((hVar.f27010b - 529) * 1000000) / iVar.H) + hVar.f27009a;
                        hVar.f27010b += b9;
                        j10 = max;
                        long j11 = this.f4831y0;
                        h hVar2 = this.f4810h0;
                        i iVar2 = this.F;
                        hVar2.getClass();
                        cVar = cVar3;
                        this.f4831y0 = Math.max(j11, Math.max(0L, ((hVar2.f27010b - 529) * 1000000) / iVar2.H) + hVar2.f27009a);
                    }
                }
                z10 = l10;
                long j112 = this.f4831y0;
                h hVar22 = this.f4810h0;
                i iVar22 = this.F;
                hVar22.getClass();
                cVar = cVar3;
                this.f4831y0 = Math.max(j112, Math.max(0L, ((hVar22.f27010b - 529) * 1000000) / iVar22.H) + hVar22.f27009a);
            } else {
                z10 = l10;
                cVar = cVar3;
            }
            if (decoderInputBuffer.m()) {
                this.C.add(Long.valueOf(j10));
            }
            if (this.C0) {
                ArrayDeque<b> arrayDeque = this.E;
                if (!arrayDeque.isEmpty()) {
                    arrayDeque.peekLast().f4841c.a(j10, this.F);
                } else {
                    this.G0.f4841c.a(j10, this.F);
                }
                this.C0 = false;
            }
            this.f4831y0 = Math.max(this.f4831y0, j10);
            decoderInputBuffer.q();
            if (decoderInputBuffer.l(268435456)) {
                Y(decoderInputBuffer);
            }
            k0(decoderInputBuffer);
            try {
                if (z10) {
                    this.O.h(this.f4812j0, cVar, j10);
                } else {
                    this.O.j(this.f4812j0, decoderInputBuffer.f4390c.limit(), 0, j10);
                }
                this.f4812j0 = -1;
                decoderInputBuffer.f4390c = null;
                this.f4825v0 = true;
                this.f4821s0 = 0;
                this.F0.f15245c++;
                return true;
            } catch (MediaCodec.CryptoException e11) {
                throw z(y.r(e11.getErrorCode()), this.F, e11, false);
            }
        } catch (DecoderInputBuffer.InsufficientCapacityException e12) {
            c0(e12);
            n0(0);
            Q();
            return true;
        }
    }

    public final void Q() {
        try {
            this.O.flush();
        } finally {
            q0();
        }
    }

    public final boolean R() {
        boolean z10;
        if (this.O == null) {
            return false;
        }
        int i10 = this.f4823u0;
        if (i10 != 3 && !this.Y && ((!this.Z || this.f4829x0) && (!this.f4805a0 || !this.f4827w0))) {
            if (i10 == 2) {
                int i11 = y.f11361a;
                if (i11 >= 23) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                ac.g.i(z10);
                if (i11 >= 23) {
                    try {
                        y0();
                    } catch (ExoPlaybackException e10) {
                        k.g("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e10);
                        o0();
                        return true;
                    }
                }
            }
            Q();
            return false;
        }
        o0();
        return true;
    }

    public final List<d> S(boolean z10) {
        i iVar = this.F;
        e eVar = this.f4824v;
        ArrayList V = V(eVar, iVar, z10);
        if (V.isEmpty() && z10) {
            V = V(eVar, this.F, false);
            if (!V.isEmpty()) {
                k.f("MediaCodecRenderer", "Drm session requires secure decoder for " + this.F.f3973t + ", but no secure decoder available. Trying to proceed with " + V + ".");
            }
        }
        return V;
    }

    public boolean T() {
        return false;
    }

    public abstract float U(float f10, i[] iVarArr);

    public abstract ArrayList V(e eVar, i iVar, boolean z10);

    public final m2.g W(DrmSession drmSession) {
        g2.b h = drmSession.h();
        if (h != null && !(h instanceof m2.g)) {
            throw z(6001, this.F, new IllegalArgumentException("Expecting FrameworkCryptoConfig but found: " + h), false);
        }
        return (m2.g) h;
    }

    public abstract c.a X(d dVar, i iVar, MediaCrypto mediaCrypto, float f10);

    /* JADX WARN: Code restructure failed: missing block: B:143:0x0382, code lost:
    
        if ("stvm8".equals(r11) == false) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0392, code lost:
    
        if ("OMX.amlogic.avc.decoder.awesome.secure".equals(r2) == false) goto L205;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0321 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x040d  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v52 */
    /* JADX WARN: Type inference failed for: r11v9, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(d dVar, MediaCrypto mediaCrypto) {
        float U;
        boolean z10;
        ?? r11;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        String str;
        boolean z18;
        String str2;
        String sb2;
        int i10;
        androidx.media3.common.g gVar;
        String str3 = dVar.f4863a;
        int i11 = y.f11361a;
        if (i11 < 23) {
            U = -1.0f;
        } else {
            float f10 = this.N;
            i[] iVarArr = this.f15237p;
            iVarArr.getClass();
            U = U(f10, iVarArr);
        }
        if (U <= this.f4828x) {
            U = -1.0f;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        c.a X = X(dVar, this.F, mediaCrypto, U);
        if (i11 >= 31) {
            i0 i0Var = this.f15234e;
            i0Var.getClass();
            a.a(X, i0Var);
        }
        try {
            t.c("createCodec:" + str3);
            this.O = this.u.a(X);
            t.o();
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!dVar.d(this.F)) {
                Object[] objArr = new Object[2];
                i iVar = this.F;
                if (iVar == null) {
                    sb2 = "null";
                } else {
                    StringBuilder o10 = a0.a.o("id=");
                    o10.append(iVar.f3962a);
                    o10.append(", mimeType=");
                    o10.append(iVar.f3973t);
                    int i12 = iVar.f3969p;
                    if (i12 != -1) {
                        o10.append(", bitrate=");
                        o10.append(i12);
                    }
                    String str4 = iVar.f3970q;
                    if (str4 != null) {
                        o10.append(", codecs=");
                        o10.append(str4);
                    }
                    androidx.media3.common.g gVar2 = iVar.f3975w;
                    if (gVar2 != null) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        int i13 = 0;
                        while (i13 < gVar2.f3931d) {
                            UUID uuid = gVar2.f3928a[i13].f3933b;
                            if (uuid.equals(a2.g.f148b)) {
                                linkedHashSet.add("cenc");
                            } else if (uuid.equals(a2.g.f149c)) {
                                linkedHashSet.add("clearkey");
                            } else if (uuid.equals(a2.g.f151e)) {
                                linkedHashSet.add("playready");
                            } else if (uuid.equals(a2.g.f150d)) {
                                linkedHashSet.add("widevine");
                            } else if (uuid.equals(a2.g.f147a)) {
                                linkedHashSet.add("universal");
                            } else {
                                gVar = gVar2;
                                linkedHashSet.add("unknown (" + uuid + ")");
                                i13++;
                                gVar2 = gVar;
                            }
                            gVar = gVar2;
                            i13++;
                            gVar2 = gVar;
                        }
                        o10.append(", drm=[");
                        new wd.g(String.valueOf(',')).a(o10, linkedHashSet.iterator());
                        o10.append(']');
                    }
                    int i14 = iVar.f3977y;
                    if (i14 != -1 && (i10 = iVar.f3978z) != -1) {
                        o10.append(", res=");
                        o10.append(i14);
                        o10.append("x");
                        o10.append(i10);
                    }
                    float f11 = iVar.A;
                    if (f11 != -1.0f) {
                        o10.append(", fps=");
                        o10.append(f11);
                    }
                    int i15 = iVar.G;
                    if (i15 != -1) {
                        o10.append(", channels=");
                        o10.append(i15);
                    }
                    int i16 = iVar.H;
                    if (i16 != -1) {
                        o10.append(", sample_rate=");
                        o10.append(i16);
                    }
                    String str5 = iVar.f3964c;
                    if (str5 != null) {
                        o10.append(", language=");
                        o10.append(str5);
                    }
                    String str6 = iVar.f3963b;
                    if (str6 != null) {
                        o10.append(", label=");
                        o10.append(str6);
                    }
                    int i17 = iVar.f3965d;
                    if (i17 != 0) {
                        ArrayList arrayList = new ArrayList();
                        if ((i17 & 4) != 0) {
                            arrayList.add("auto");
                        }
                        if ((i17 & 1) != 0) {
                            arrayList.add("default");
                        }
                        if ((i17 & 2) != 0) {
                            arrayList.add("forced");
                        }
                        o10.append(", selectionFlags=[");
                        new wd.g(String.valueOf(',')).a(o10, arrayList.iterator());
                        o10.append("]");
                    }
                    int i18 = iVar.f3966e;
                    if (i18 != 0) {
                        ArrayList arrayList2 = new ArrayList();
                        if ((i18 & 1) != 0) {
                            arrayList2.add("main");
                        }
                        if ((i18 & 2) != 0) {
                            arrayList2.add("alt");
                        }
                        if ((i18 & 4) != 0) {
                            arrayList2.add("supplementary");
                        }
                        if ((i18 & 8) != 0) {
                            arrayList2.add("commentary");
                        }
                        if ((i18 & 16) != 0) {
                            arrayList2.add("dub");
                        }
                        if ((i18 & 32) != 0) {
                            arrayList2.add("emergency");
                        }
                        if ((i18 & 64) != 0) {
                            arrayList2.add("caption");
                        }
                        if ((i18 & 128) != 0) {
                            arrayList2.add("subtitle");
                        }
                        if ((i18 & 256) != 0) {
                            arrayList2.add("sign");
                        }
                        if ((i18 & 512) != 0) {
                            arrayList2.add("describes-video");
                        }
                        if ((i18 & 1024) != 0) {
                            arrayList2.add("describes-music");
                        }
                        if ((i18 & 2048) != 0) {
                            arrayList2.add("enhanced-intelligibility");
                        }
                        if ((i18 & 4096) != 0) {
                            arrayList2.add("transcribes-dialog");
                        }
                        if ((i18 & 8192) != 0) {
                            arrayList2.add("easy-read");
                        }
                        if ((i18 & 16384) != 0) {
                            arrayList2.add("trick-play");
                        }
                        o10.append(", roleFlags=[");
                        new wd.g(String.valueOf(',')).a(o10, arrayList2.iterator());
                        o10.append("]");
                    }
                    sb2 = o10.toString();
                }
                z10 = false;
                objArr[0] = sb2;
                objArr[1] = str3;
                k.f("MediaCodecRenderer", y.l("Format exceeds selected codec's capabilities [%s, %s]", objArr));
            } else {
                z10 = false;
            }
            this.V = dVar;
            this.S = U;
            this.P = this.F;
            int i19 = y.f11361a;
            if (i19 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str3)) {
                String str7 = y.f11364d;
                if (str7.startsWith("SM-T585") || str7.startsWith("SM-A510") || str7.startsWith("SM-A520") || str7.startsWith("SM-J700")) {
                    r11 = 2;
                    this.W = r11;
                    i iVar2 = this.P;
                    if (i19 >= 21 && iVar2.f3974v.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str3)) {
                        z11 = true;
                    } else {
                        z11 = z10;
                    }
                    this.X = z11;
                    if (i19 < 18 && ((i19 != 18 || (!"OMX.SEC.avc.dec".equals(str3) && !"OMX.SEC.avc.dec.secure".equals(str3))) && (i19 != 19 || !y.f11364d.startsWith("SM-G800") || (!"OMX.Exynos.avc.dec".equals(str3) && !"OMX.Exynos.avc.dec.secure".equals(str3))))) {
                        z12 = z10;
                    } else {
                        z12 = true;
                    }
                    this.Y = z12;
                    if (i19 != 29 && "c2.android.aac.decoder".equals(str3)) {
                        z13 = true;
                    } else {
                        z13 = z10;
                    }
                    this.Z = z13;
                    if (i19 <= 23 || !"OMX.google.vorbis.decoder".equals(str3)) {
                        if (i19 <= 19) {
                            String str8 = y.f11362b;
                            if (!"hb2000".equals(str8)) {
                            }
                            if (!"OMX.amlogic.avc.decoder.awesome".equals(str3)) {
                            }
                        }
                        z14 = z10;
                        this.f4805a0 = z14;
                        if (i19 != 21 && "OMX.google.aac.decoder".equals(str3)) {
                            z15 = true;
                        } else {
                            z15 = z10;
                        }
                        this.f4806b0 = z15;
                        if (i19 < 21 && "OMX.SEC.mp3.dec".equals(str3) && "samsung".equals(y.f11363c)) {
                            str2 = y.f11362b;
                            if (!str2.startsWith("baffin") || str2.startsWith("grand") || str2.startsWith("fortuna") || str2.startsWith("gprimelte") || str2.startsWith("j2y18lte") || str2.startsWith("ms01")) {
                                z16 = true;
                                this.f4807c0 = z16;
                                i iVar3 = this.P;
                                if (i19 > 18 && iVar3.G == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str3)) {
                                    z17 = true;
                                } else {
                                    z17 = z10;
                                }
                                this.f4808d0 = z17;
                                str = dVar.f4863a;
                                if ((i19 > 25 && "OMX.rk.video_decoder.avc".equals(str)) || ((i19 <= 17 && "OMX.allwinner.video.decoder.avc".equals(str)) || ((i19 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str) || "OMX.bcm.vdec.avc.tunnel".equals(str) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str) || "OMX.bcm.vdec.hevc.tunnel".equals(str) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str))) || ("Amazon".equals(y.f11363c) && "AFTS".equals(y.f11364d) && dVar.f4868f)))) {
                                    z18 = true;
                                } else {
                                    z18 = z10;
                                }
                                if (!z18 || T()) {
                                    z10 = true;
                                }
                                this.g0 = z10;
                                this.O.b();
                                if ("c2.android.mp3.decoder".equals(str)) {
                                    this.f4810h0 = new h();
                                }
                                if (this.f15235f == 2) {
                                    this.f4811i0 = SystemClock.elapsedRealtime() + 1000;
                                }
                                this.F0.f15243a++;
                                d0(str3, elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
                            }
                        }
                        z16 = z10;
                        this.f4807c0 = z16;
                        i iVar32 = this.P;
                        if (i19 > 18) {
                        }
                        z17 = z10;
                        this.f4808d0 = z17;
                        str = dVar.f4863a;
                        if (i19 > 25) {
                        }
                        z18 = z10;
                        if (!z18) {
                        }
                        z10 = true;
                        this.g0 = z10;
                        this.O.b();
                        if ("c2.android.mp3.decoder".equals(str)) {
                        }
                        if (this.f15235f == 2) {
                        }
                        this.F0.f15243a++;
                        d0(str3, elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
                    }
                    z14 = true;
                    this.f4805a0 = z14;
                    if (i19 != 21) {
                    }
                    z15 = z10;
                    this.f4806b0 = z15;
                    if (i19 < 21) {
                        str2 = y.f11362b;
                        if (!str2.startsWith("baffin")) {
                        }
                        z16 = true;
                        this.f4807c0 = z16;
                        i iVar322 = this.P;
                        if (i19 > 18) {
                        }
                        z17 = z10;
                        this.f4808d0 = z17;
                        str = dVar.f4863a;
                        if (i19 > 25) {
                        }
                        z18 = z10;
                        if (!z18) {
                        }
                        z10 = true;
                        this.g0 = z10;
                        this.O.b();
                        if ("c2.android.mp3.decoder".equals(str)) {
                        }
                        if (this.f15235f == 2) {
                        }
                        this.F0.f15243a++;
                        d0(str3, elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
                    }
                    z16 = z10;
                    this.f4807c0 = z16;
                    i iVar3222 = this.P;
                    if (i19 > 18) {
                    }
                    z17 = z10;
                    this.f4808d0 = z17;
                    str = dVar.f4863a;
                    if (i19 > 25) {
                    }
                    z18 = z10;
                    if (!z18) {
                    }
                    z10 = true;
                    this.g0 = z10;
                    this.O.b();
                    if ("c2.android.mp3.decoder".equals(str)) {
                    }
                    if (this.f15235f == 2) {
                    }
                    this.F0.f15243a++;
                    d0(str3, elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
                }
            }
            if (i19 < 24 && ("OMX.Nvidia.h264.decode".equals(str3) || "OMX.Nvidia.h264.decode.secure".equals(str3))) {
                String str9 = y.f11362b;
                if ("flounder".equals(str9) || "flounder_lte".equals(str9) || "grouper".equals(str9) || "tilapia".equals(str9)) {
                    r11 = 1;
                    this.W = r11;
                    i iVar22 = this.P;
                    if (i19 >= 21) {
                    }
                    z11 = z10;
                    this.X = z11;
                    if (i19 < 18) {
                    }
                    z12 = true;
                    this.Y = z12;
                    if (i19 != 29) {
                    }
                    z13 = z10;
                    this.Z = z13;
                    if (i19 <= 23) {
                    }
                    if (i19 <= 19) {
                    }
                    z14 = z10;
                    this.f4805a0 = z14;
                    if (i19 != 21) {
                    }
                    z15 = z10;
                    this.f4806b0 = z15;
                    if (i19 < 21) {
                    }
                    z16 = z10;
                    this.f4807c0 = z16;
                    i iVar32222 = this.P;
                    if (i19 > 18) {
                    }
                    z17 = z10;
                    this.f4808d0 = z17;
                    str = dVar.f4863a;
                    if (i19 > 25) {
                    }
                    z18 = z10;
                    if (!z18) {
                    }
                    z10 = true;
                    this.g0 = z10;
                    this.O.b();
                    if ("c2.android.mp3.decoder".equals(str)) {
                    }
                    if (this.f15235f == 2) {
                    }
                    this.F0.f15243a++;
                    d0(str3, elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
                }
            }
            r11 = z10;
            this.W = r11;
            i iVar222 = this.P;
            if (i19 >= 21) {
            }
            z11 = z10;
            this.X = z11;
            if (i19 < 18) {
            }
            z12 = true;
            this.Y = z12;
            if (i19 != 29) {
            }
            z13 = z10;
            this.Z = z13;
            if (i19 <= 23) {
            }
            if (i19 <= 19) {
            }
            z14 = z10;
            this.f4805a0 = z14;
            if (i19 != 21) {
            }
            z15 = z10;
            this.f4806b0 = z15;
            if (i19 < 21) {
            }
            z16 = z10;
            this.f4807c0 = z16;
            i iVar322222 = this.P;
            if (i19 > 18) {
            }
            z17 = z10;
            this.f4808d0 = z17;
            str = dVar.f4863a;
            if (i19 > 25) {
            }
            z18 = z10;
            if (!z18) {
            }
            z10 = true;
            this.g0 = z10;
            this.O.b();
            if ("c2.android.mp3.decoder".equals(str)) {
            }
            if (this.f15235f == 2) {
            }
            this.F0.f15243a++;
            d0(str3, elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
        } catch (Throwable th2) {
            t.o();
            throw th2;
        }
    }

    public final void a0() {
        i iVar;
        boolean z10;
        if (this.O == null && !this.f4817o0 && (iVar = this.F) != null) {
            if (this.I == null && v0(iVar)) {
                i iVar2 = this.F;
                M();
                String str = iVar2.f3973t;
                boolean equals = "audio/mp4a-latm".equals(str);
                g gVar = this.B;
                if (!equals && !"audio/mpeg".equals(str) && !"audio/opus".equals(str)) {
                    gVar.getClass();
                    gVar.f27008s = 1;
                } else {
                    gVar.getClass();
                    gVar.f27008s = 32;
                }
                this.f4817o0 = true;
                return;
            }
            s0(this.I);
            String str2 = this.F.f3973t;
            DrmSession drmSession = this.H;
            if (drmSession != null) {
                if (this.J == null) {
                    m2.g W = W(drmSession);
                    if (W == null) {
                        if (this.H.g() == null) {
                            return;
                        }
                    } else {
                        try {
                            MediaCrypto mediaCrypto = new MediaCrypto(W.f23056a, W.f23057b);
                            this.J = mediaCrypto;
                            if (!W.f23058c && mediaCrypto.requiresSecureDecoderComponent(str2)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            this.K = z10;
                        } catch (MediaCryptoException e10) {
                            throw z(6006, this.F, e10, false);
                        }
                    }
                }
                if (m2.g.f23055d) {
                    int state = this.H.getState();
                    if (state != 1) {
                        if (state != 4) {
                            return;
                        }
                    } else {
                        DrmSession.DrmSessionException g4 = this.H.g();
                        g4.getClass();
                        throw z(g4.f4648a, this.F, g4, false);
                    }
                }
            }
            try {
                b0(this.J, this.K);
            } catch (DecoderInitializationException e11) {
                throw z(4001, this.F, e11, false);
            }
        }
    }

    @Override // h2.e1
    public boolean b() {
        boolean b9;
        boolean z10;
        if (this.F == null) {
            return false;
        }
        if (h()) {
            b9 = this.f15240s;
        } else {
            o oVar = this.f15236i;
            oVar.getClass();
            b9 = oVar.b();
        }
        if (!b9) {
            if (this.f4813k0 >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10 && (this.f4811i0 == -9223372036854775807L || SystemClock.elapsedRealtime() >= this.f4811i0)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0049 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(MediaCrypto mediaCrypto, boolean z10) {
        String str;
        DecoderInitializationException decoderInitializationException;
        if (this.T == null) {
            try {
                List<d> S = S(z10);
                ArrayDeque<d> arrayDeque = new ArrayDeque<>();
                this.T = arrayDeque;
                if (this.f4826w) {
                    arrayDeque.addAll(S);
                } else if (!S.isEmpty()) {
                    this.T.add(S.get(0));
                }
                this.U = null;
            } catch (MediaCodecUtil.DecoderQueryException e10) {
                throw new DecoderInitializationException(-49998, this.F, e10, z10);
            }
        }
        if (!this.T.isEmpty()) {
            d peekFirst = this.T.peekFirst();
            while (this.O == null) {
                d peekFirst2 = this.T.peekFirst();
                if (!u0(peekFirst2)) {
                    return;
                }
                try {
                    Z(peekFirst2, mediaCrypto);
                } catch (Exception e11) {
                    if (peekFirst2 == peekFirst) {
                        try {
                            k.f("MediaCodecRenderer", "Preferred decoder instantiation failed. Sleeping for 50ms then retrying.");
                            Thread.sleep(50L);
                            Z(peekFirst2, mediaCrypto);
                        } catch (Exception e12) {
                            k.g("MediaCodecRenderer", "Failed to initialize decoder: " + peekFirst2, e12);
                            this.T.removeFirst();
                            i iVar = this.F;
                            String str2 = "Decoder init failed: " + peekFirst2.f4863a + ", " + iVar;
                            String str3 = iVar.f3973t;
                            if (y.f11361a < 21 && (e12 instanceof MediaCodec.CodecException)) {
                                str = ((MediaCodec.CodecException) e12).getDiagnosticInfo();
                            } else {
                                str = null;
                            }
                            DecoderInitializationException decoderInitializationException2 = new DecoderInitializationException(str2, e12, str3, z10, peekFirst2, str);
                            c0(decoderInitializationException2);
                            decoderInitializationException = this.U;
                            if (decoderInitializationException != null) {
                                this.U = decoderInitializationException2;
                            } else {
                                this.U = new DecoderInitializationException(decoderInitializationException.getMessage(), decoderInitializationException.getCause(), decoderInitializationException.f4834a, decoderInitializationException.f4835b, decoderInitializationException.f4836c, decoderInitializationException.f4837d);
                            }
                            if (!this.T.isEmpty()) {
                                throw this.U;
                            }
                        }
                    } else {
                        throw e11;
                        break;
                    }
                    k.g("MediaCodecRenderer", "Failed to initialize decoder: " + peekFirst2, e12);
                    this.T.removeFirst();
                    i iVar2 = this.F;
                    String str22 = "Decoder init failed: " + peekFirst2.f4863a + ", " + iVar2;
                    String str32 = iVar2.f3973t;
                    if (y.f11361a < 21) {
                    }
                    str = null;
                    DecoderInitializationException decoderInitializationException22 = new DecoderInitializationException(str22, e12, str32, z10, peekFirst2, str);
                    c0(decoderInitializationException22);
                    decoderInitializationException = this.U;
                    if (decoderInitializationException != null) {
                    }
                    if (!this.T.isEmpty()) {
                    }
                }
            }
            this.T = null;
            return;
        }
        throw new DecoderInitializationException(-49999, this.F, null, z10);
    }

    @Override // h2.e1
    public boolean c() {
        return this.B0;
    }

    public abstract void c0(Exception exc);

    public abstract void d0(String str, long j10, long j11);

    @Override // h2.f1
    public final int e(i iVar) {
        try {
            return w0(this.f4824v, iVar);
        } catch (MediaCodecUtil.DecoderQueryException e10) {
            throw A(e10, iVar);
        }
    }

    public abstract void e0(String str);

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0138, code lost:
    
        if (r0 == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007f, code lost:
    
        if (r12 != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00d9, code lost:
    
        if (N() == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x013a, code lost:
    
        r12 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00fe, code lost:
    
        if (r5.f3978z == r6.f3978z) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x010c, code lost:
    
        if (N() == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0120, code lost:
    
        if (N() == false) goto L111;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h2.g f0(j0 j0Var) {
        boolean z10;
        boolean z11;
        boolean z12;
        int i10;
        m2.g W;
        boolean f10;
        boolean z13 = true;
        this.C0 = true;
        i iVar = (i) j0Var.f15337c;
        iVar.getClass();
        String str = iVar.f3973t;
        if (str != null) {
            DrmSession drmSession = (DrmSession) j0Var.f15336b;
            DrmSession.e(this.I, drmSession);
            this.I = drmSession;
            this.F = iVar;
            if (this.f4817o0) {
                this.f4819q0 = true;
                return null;
            }
            c cVar = this.O;
            if (cVar == null) {
                this.T = null;
                a0();
                return null;
            }
            d dVar = this.V;
            i iVar2 = this.P;
            DrmSession drmSession2 = this.H;
            if (drmSession2 != drmSession) {
                if (drmSession != null && drmSession2 != null && drmSession.b().equals(drmSession2.b()) && y.f11361a >= 23) {
                    UUID uuid = a2.g.f151e;
                    if (!uuid.equals(drmSession2.b()) && !uuid.equals(drmSession.b()) && (W = W(drmSession)) != null) {
                        if (W.f23058c) {
                            f10 = false;
                        } else {
                            f10 = drmSession.f(str);
                        }
                        if (!dVar.f4868f) {
                        }
                    }
                }
                z10 = true;
                if (!z10) {
                    if (this.f4825v0) {
                        this.f4822t0 = 1;
                        this.f4823u0 = 3;
                    } else {
                        o0();
                        a0();
                    }
                    return new h2.g(dVar.f4863a, iVar2, iVar, 0, 128);
                }
                if (this.I != this.H) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11 && y.f11361a < 23) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                ac.g.i(z12);
                h2.g K = K(dVar, iVar2, iVar);
                int i11 = K.f15259d;
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            if (i11 == 3) {
                                if (x0(iVar)) {
                                    this.P = iVar;
                                    if (z11) {
                                    }
                                }
                                i10 = 16;
                            } else {
                                throw new IllegalStateException();
                            }
                        } else {
                            if (x0(iVar)) {
                                this.f4820r0 = true;
                                this.f4821s0 = 1;
                                int i12 = this.W;
                                if (i12 != 2) {
                                    if (i12 == 1) {
                                        if (iVar.f3977y == iVar2.f3977y) {
                                        }
                                    }
                                    z13 = false;
                                }
                                this.e0 = z13;
                                this.P = iVar;
                                if (z11) {
                                }
                            }
                            i10 = 16;
                        }
                    } else {
                        if (x0(iVar)) {
                            this.P = iVar;
                            if (!z11) {
                                if (this.f4825v0) {
                                    this.f4822t0 = 1;
                                    if (!this.Y && !this.f4805a0) {
                                        this.f4823u0 = 1;
                                    } else {
                                        this.f4823u0 = 3;
                                        z13 = false;
                                    }
                                }
                            }
                        }
                        i10 = 16;
                    }
                    if (K.f15259d == 0 && (this.O != cVar || this.f4823u0 == 3)) {
                        return new h2.g(dVar.f4863a, iVar2, iVar, 0, i10);
                    }
                    return K;
                }
                if (this.f4825v0) {
                    this.f4822t0 = 1;
                    this.f4823u0 = 3;
                } else {
                    o0();
                    a0();
                }
                i10 = 0;
                if (K.f15259d == 0) {
                }
                return K;
            }
            z10 = false;
            if (!z10) {
            }
        } else {
            throw z(4005, iVar, new IllegalArgumentException(), false);
        }
    }

    public abstract void g0(i iVar, MediaFormat mediaFormat);

    public void i0(long j10) {
        this.H0 = j10;
        while (true) {
            ArrayDeque<b> arrayDeque = this.E;
            if (!arrayDeque.isEmpty() && j10 >= arrayDeque.peek().f4839a) {
                t0(arrayDeque.poll());
                j0();
            } else {
                return;
            }
        }
    }

    public abstract void j0();

    public abstract void k0(DecoderInputBuffer decoderInputBuffer);

    public final void l0() {
        int i10 = this.f4823u0;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    this.B0 = true;
                    p0();
                    return;
                } else {
                    o0();
                    a0();
                    return;
                }
            }
            Q();
            y0();
            return;
        }
        Q();
    }

    @Override // h2.e1
    public void m(float f10, float f11) {
        this.M = f10;
        this.N = f11;
        x0(this.P);
    }

    public abstract boolean m0(long j10, long j11, c cVar, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, i iVar);

    public final boolean n0(int i10) {
        j0 j0Var = this.f15231b;
        j0Var.a();
        DecoderInputBuffer decoderInputBuffer = this.f4830y;
        decoderInputBuffer.n();
        int I = I(j0Var, decoderInputBuffer, i10 | 4);
        if (I == -5) {
            f0(j0Var);
            return true;
        }
        if (I == -4 && decoderInputBuffer.l(4)) {
            this.A0 = true;
            l0();
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o0() {
        try {
            c cVar = this.O;
            if (cVar != null) {
                cVar.a();
                this.F0.f15244b++;
                e0(this.V.f4863a);
            }
            this.O = null;
            try {
                MediaCrypto mediaCrypto = this.J;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th2) {
            this.O = null;
            try {
                MediaCrypto mediaCrypto2 = this.J;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th2;
            } finally {
            }
        }
    }

    @Override // h2.e, h2.f1
    public final int p() {
        return 8;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0068 A[LOOP:1: B:33:0x0048->B:42:0x0068, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0069 A[EDGE_INSN: B:43:0x0069->B:44:0x0069 BREAK  A[LOOP:1: B:33:0x0048->B:42:0x0068], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0084 A[LOOP:2: B:45:0x0069->B:54:0x0084, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0085 A[EDGE_INSN: B:55:0x0085->B:56:0x0085 BREAK  A[LOOP:2: B:45:0x0069->B:54:0x0084], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f3  */
    @Override // h2.e1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(long j10, long j11) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14 = false;
        if (this.D0) {
            this.D0 = false;
            l0();
        }
        ExoPlaybackException exoPlaybackException = this.E0;
        if (exoPlaybackException == null) {
            try {
                if (this.B0) {
                    p0();
                    return;
                }
                if (this.F == null && !n0(2)) {
                    return;
                }
                a0();
                if (this.f4817o0) {
                    t.c("bypassRender");
                    do {
                    } while (J(j10, j11));
                    t.o();
                } else if (this.O != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    t.c("drainAndFeed");
                    while (O(j10, j11)) {
                        long j12 = this.L;
                        if (j12 != -9223372036854775807L && SystemClock.elapsedRealtime() - elapsedRealtime >= j12) {
                            z13 = false;
                            if (z13) {
                                break;
                            }
                        }
                        z13 = true;
                        if (z13) {
                        }
                    }
                    while (P()) {
                        long j13 = this.L;
                        if (j13 != -9223372036854775807L && SystemClock.elapsedRealtime() - elapsedRealtime >= j13) {
                            z12 = false;
                            if (z12) {
                                break;
                            }
                        }
                        z12 = true;
                        if (z12) {
                        }
                    }
                    t.o();
                } else {
                    h2.f fVar = this.F0;
                    int i10 = fVar.f15246d;
                    o oVar = this.f15236i;
                    oVar.getClass();
                    fVar.f15246d = i10 + oVar.o(j10 - this.f15238q);
                    n0(1);
                }
                synchronized (this.F0) {
                }
            } catch (IllegalStateException e10) {
                int i11 = y.f11361a;
                if (i11 < 21 || !(e10 instanceof MediaCodec.CodecException)) {
                    StackTraceElement[] stackTrace = e10.getStackTrace();
                    if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                        z10 = false;
                        if (!z10) {
                            c0(e10);
                            if (i11 >= 21) {
                                if (e10 instanceof MediaCodec.CodecException) {
                                    z11 = ((MediaCodec.CodecException) e10).isRecoverable();
                                } else {
                                    z11 = false;
                                }
                                if (z11) {
                                    z14 = true;
                                }
                            }
                            if (z14) {
                                o0();
                            }
                            throw z(4003, this.F, L(e10, this.V), z14);
                        }
                        throw e10;
                    }
                }
                z10 = true;
                if (!z10) {
                }
            }
        } else {
            this.E0 = null;
            throw exoPlaybackException;
        }
    }

    public void q0() {
        this.f4812j0 = -1;
        this.f4832z.f4390c = null;
        this.f4813k0 = -1;
        this.f4814l0 = null;
        this.f4811i0 = -9223372036854775807L;
        this.f4827w0 = false;
        this.f4825v0 = false;
        this.e0 = false;
        this.f4809f0 = false;
        this.f4815m0 = false;
        this.f4816n0 = false;
        this.C.clear();
        this.f4831y0 = -9223372036854775807L;
        this.f4833z0 = -9223372036854775807L;
        this.H0 = -9223372036854775807L;
        h hVar = this.f4810h0;
        if (hVar != null) {
            hVar.f27009a = 0L;
            hVar.f27010b = 0L;
            hVar.f27011c = false;
        }
        this.f4822t0 = 0;
        this.f4823u0 = 0;
        this.f4821s0 = this.f4820r0 ? 1 : 0;
    }

    public final void r0() {
        q0();
        this.E0 = null;
        this.f4810h0 = null;
        this.T = null;
        this.V = null;
        this.P = null;
        this.Q = null;
        this.R = false;
        this.f4829x0 = false;
        this.S = -1.0f;
        this.W = 0;
        this.X = false;
        this.Y = false;
        this.Z = false;
        this.f4805a0 = false;
        this.f4806b0 = false;
        this.f4807c0 = false;
        this.f4808d0 = false;
        this.g0 = false;
        this.f4820r0 = false;
        this.f4821s0 = 0;
        this.K = false;
    }

    public final void s0(DrmSession drmSession) {
        DrmSession.e(this.H, drmSession);
        this.H = drmSession;
    }

    public final void t0(b bVar) {
        this.G0 = bVar;
        long j10 = bVar.f4840b;
        if (j10 != -9223372036854775807L) {
            this.I0 = true;
            h0(j10);
        }
    }

    public boolean u0(d dVar) {
        return true;
    }

    public boolean v0(i iVar) {
        return false;
    }

    public abstract int w0(e eVar, i iVar);

    public final boolean x0(i iVar) {
        if (y.f11361a >= 23 && this.O != null && this.f4823u0 != 3 && this.f15235f != 0) {
            float f10 = this.N;
            i[] iVarArr = this.f15237p;
            iVarArr.getClass();
            float U = U(f10, iVarArr);
            float f11 = this.S;
            if (f11 == U) {
                return true;
            }
            if (U == -1.0f) {
                if (this.f4825v0) {
                    this.f4822t0 = 1;
                    this.f4823u0 = 3;
                    return false;
                }
                o0();
                a0();
                return false;
            }
            if (f11 == -1.0f && U <= this.f4828x) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", U);
            this.O.e(bundle);
            this.S = U;
        }
        return true;
    }

    public final void y0() {
        try {
            this.J.setMediaDrmSession(W(this.I).f23057b);
            s0(this.I);
            this.f4822t0 = 0;
            this.f4823u0 = 0;
        } catch (MediaCryptoException e10) {
            throw z(6006, this.F, e10, false);
        }
    }

    public final void z0(long j10) {
        boolean z10;
        Object e10;
        Object obj;
        u uVar = this.G0.f4841c;
        synchronized (uVar) {
            z10 = true;
            e10 = uVar.e(j10, true);
        }
        i iVar = (i) e10;
        if (iVar == null && this.I0 && this.Q != null) {
            u uVar2 = this.G0.f4841c;
            synchronized (uVar2) {
                if (uVar2.f11353b == 0) {
                    obj = null;
                } else {
                    obj = uVar2.f();
                }
            }
            iVar = (i) obj;
        }
        if (iVar != null) {
            this.G = iVar;
        } else {
            z10 = false;
        }
        if (z10 || (this.R && this.G != null)) {
            g0(this.G, this.Q);
            this.R = false;
            this.I0 = false;
        }
    }

    /* loaded from: classes.dex */
    public static class DecoderInitializationException extends Exception {

        /* renamed from: a, reason: collision with root package name */
        public final String f4834a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f4835b;

        /* renamed from: c, reason: collision with root package name */
        public final d f4836c;

        /* renamed from: d, reason: collision with root package name */
        public final String f4837d;

        public DecoderInitializationException(int i10, i iVar, MediaCodecUtil.DecoderQueryException decoderQueryException, boolean z10) {
            this("Decoder init failed: [" + i10 + "], " + iVar, decoderQueryException, iVar.f3973t, z10, null, "com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_" + (i10 < 0 ? "neg_" : "") + Math.abs(i10));
        }

        public DecoderInitializationException(String str, Throwable th2, String str2, boolean z10, d dVar, String str3) {
            super(str, th2);
            this.f4834a = str2;
            this.f4835b = z10;
            this.f4836c = dVar;
            this.f4837d = str3;
        }
    }

    public void p0() {
    }

    public void Y(DecoderInputBuffer decoderInputBuffer) {
    }

    public void h0(long j10) {
    }
}
