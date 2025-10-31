package androidx.media3.exoplayer.audio;

import a2.n;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import androidx.media3.common.i;
import androidx.media3.common.o;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.a;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.exoplayer.mediacodec.c;
import androidx.media3.exoplayer.mediacodec.e;
import d2.k;
import d2.y;
import h2.d0;
import h2.e1;
import h2.f;
import h2.f1;
import h2.g;
import h2.g1;
import h2.j0;
import h2.m0;
import h2.u0;
import i.q;
import i2.i0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import p2.j;
import xd.n0;
import xd.t;

/* compiled from: MediaCodecAudioRenderer.java */
/* loaded from: classes.dex */
public final class d extends MediaCodecRenderer implements m0 {
    public final Context K0;
    public final a.C0041a L0;
    public final AudioSink M0;
    public int N0;
    public boolean O0;
    public i P0;
    public i Q0;
    public long R0;
    public boolean S0;
    public boolean T0;
    public boolean U0;
    public e1.a V0;

    /* compiled from: MediaCodecAudioRenderer.java */
    /* loaded from: classes.dex */
    public static final class a {
        public static void a(AudioSink audioSink, Object obj) {
            audioSink.setPreferredDevice((AudioDeviceInfo) obj);
        }
    }

    /* compiled from: MediaCodecAudioRenderer.java */
    /* loaded from: classes.dex */
    public final class b implements AudioSink.a {
        public b() {
        }

        public final void a(Exception exc) {
            k.d("MediaCodecAudioRenderer", "Audio sink error", exc);
            a.C0041a c0041a = d.this.L0;
            Handler handler = c0041a.f4468a;
            if (handler != null) {
                handler.post(new j2.b(c0041a, exc, 1));
            }
        }
    }

    public d(Context context, androidx.media3.exoplayer.mediacodec.b bVar, boolean z10, Handler handler, d0.b bVar2, DefaultAudioSink defaultAudioSink) {
        super(1, bVar, z10, 44100.0f);
        this.K0 = context.getApplicationContext();
        this.M0 = defaultAudioSink;
        this.L0 = new a.C0041a(handler, bVar2);
        defaultAudioSink.f4430r = new b();
    }

    public static t B0(e eVar, i iVar, boolean z10, AudioSink audioSink) {
        androidx.media3.exoplayer.mediacodec.d dVar;
        String str = iVar.f3973t;
        if (str == null) {
            t.b bVar = t.f35504b;
            return n0.f35468e;
        }
        if (audioSink.e(iVar)) {
            List<androidx.media3.exoplayer.mediacodec.d> e10 = MediaCodecUtil.e("audio/raw", false, false);
            if (e10.isEmpty()) {
                dVar = null;
            } else {
                dVar = e10.get(0);
            }
            if (dVar != null) {
                return t.w(dVar);
            }
        }
        List<androidx.media3.exoplayer.mediacodec.d> a10 = eVar.a(str, z10, false);
        String b9 = MediaCodecUtil.b(iVar);
        if (b9 == null) {
            return t.q(a10);
        }
        List<androidx.media3.exoplayer.mediacodec.d> a11 = eVar.a(b9, z10, false);
        t.b bVar2 = t.f35504b;
        t.a aVar = new t.a();
        aVar.d(a10);
        aVar.d(a11);
        return aVar.e();
    }

    public final int A0(i iVar, androidx.media3.exoplayer.mediacodec.d dVar) {
        int i10;
        if ("OMX.google.raw.decoder".equals(dVar.f4863a) && (i10 = y.f11361a) < 24 && (i10 != 23 || !y.J(this.K0))) {
            return -1;
        }
        return iVar.u;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, h2.e
    public final void B() {
        a.C0041a c0041a = this.L0;
        this.U0 = true;
        this.P0 = null;
        try {
            this.M0.flush();
            try {
                super.B();
            } finally {
            }
        } catch (Throwable th2) {
            try {
                super.B();
                throw th2;
            } finally {
            }
        }
    }

    @Override // h2.e
    public final void C(boolean z10, boolean z11) {
        f fVar = new f();
        this.F0 = fVar;
        a.C0041a c0041a = this.L0;
        Handler handler = c0041a.f4468a;
        if (handler != null) {
            handler.post(new s1.a(4, c0041a, fVar));
        }
        g1 g1Var = this.f15232c;
        g1Var.getClass();
        boolean z12 = g1Var.f15263a;
        AudioSink audioSink = this.M0;
        if (z12) {
            audioSink.q();
        } else {
            audioSink.l();
        }
        i0 i0Var = this.f15234e;
        i0Var.getClass();
        audioSink.u(i0Var);
    }

    public final void C0() {
        long k10 = this.M0.k(c());
        if (k10 != Long.MIN_VALUE) {
            if (!this.T0) {
                k10 = Math.max(this.R0, k10);
            }
            this.R0 = k10;
            this.T0 = false;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, h2.e
    public final void D(long j10, boolean z10) {
        super.D(j10, z10);
        this.M0.flush();
        this.R0 = j10;
        this.S0 = true;
        this.T0 = true;
    }

    @Override // h2.e
    public final void E() {
        AudioSink audioSink = this.M0;
        try {
            try {
                M();
                o0();
            } finally {
                DrmSession.e(this.I, null);
                this.I = null;
            }
        } finally {
            if (this.U0) {
                this.U0 = false;
                audioSink.reset();
            }
        }
    }

    @Override // h2.e
    public final void F() {
        this.M0.f();
    }

    @Override // h2.e
    public final void G() {
        C0();
        this.M0.b();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final g K(androidx.media3.exoplayer.mediacodec.d dVar, i iVar, i iVar2) {
        int i10;
        g b9 = dVar.b(iVar, iVar2);
        int A0 = A0(iVar2, dVar);
        int i11 = this.N0;
        int i12 = b9.f15260e;
        if (A0 > i11) {
            i12 |= 64;
        }
        int i13 = i12;
        String str = dVar.f4863a;
        if (i13 != 0) {
            i10 = 0;
        } else {
            i10 = b9.f15259d;
        }
        return new g(str, iVar, iVar2, i10, i13);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final float U(float f10, i[] iVarArr) {
        int i10 = -1;
        for (i iVar : iVarArr) {
            int i11 = iVar.H;
            if (i11 != -1) {
                i10 = Math.max(i10, i11);
            }
        }
        if (i10 == -1) {
            return -1.0f;
        }
        return f10 * i10;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final ArrayList V(e eVar, i iVar, boolean z10) {
        t B0 = B0(eVar, iVar, z10, this.M0);
        Pattern pattern = MediaCodecUtil.f4842a;
        ArrayList arrayList = new ArrayList(B0);
        Collections.sort(arrayList, new j(new a1.c(iVar, 6), 0));
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010d  */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final c.a X(androidx.media3.exoplayer.mediacodec.d dVar, i iVar, MediaCrypto mediaCrypto, float f10) {
        boolean z10;
        MediaFormat mediaFormat;
        i iVar2;
        boolean z11;
        i[] iVarArr = this.f15237p;
        iVarArr.getClass();
        int A0 = A0(iVar, dVar);
        boolean z12 = false;
        if (iVarArr.length != 1) {
            for (i iVar3 : iVarArr) {
                if (dVar.b(iVar, iVar3).f15259d != 0) {
                    A0 = Math.max(A0, A0(iVar3, dVar));
                }
            }
        }
        this.N0 = A0;
        int i10 = y.f11361a;
        if (i10 < 24 && "OMX.SEC.aac.dec".equals(dVar.f4863a) && "samsung".equals(y.f11363c)) {
            String str = y.f11362b;
            if (str.startsWith("zeroflte") || str.startsWith("herolte") || str.startsWith("heroqlte")) {
                z10 = true;
                this.O0 = z10;
                int i11 = this.N0;
                mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", dVar.f4865c);
                mediaFormat.setInteger("channel-count", iVar.G);
                int i12 = iVar.H;
                mediaFormat.setInteger("sample-rate", i12);
                aj.t.a0(mediaFormat, iVar.f3974v);
                aj.t.V(mediaFormat, "max-input-size", i11);
                if (i10 >= 23) {
                    mediaFormat.setInteger("priority", 0);
                    if (f10 != -1.0f) {
                        if (i10 == 23) {
                            String str2 = y.f11364d;
                            if ("ZTE B2017G".equals(str2) || "AXON 7 mini".equals(str2)) {
                                z11 = true;
                                if (!z11) {
                                    mediaFormat.setFloat("operating-rate", f10);
                                }
                            }
                        }
                        z11 = false;
                        if (!z11) {
                        }
                    }
                }
                String str3 = iVar.f3973t;
                if (i10 <= 28 && "audio/ac4".equals(str3)) {
                    mediaFormat.setInteger("ac4-is-sync", 1);
                }
                if (i10 >= 24) {
                    i.a aVar = new i.a();
                    aVar.f3988k = "audio/raw";
                    aVar.f4000x = iVar.G;
                    aVar.f4001y = i12;
                    aVar.f4002z = 4;
                    if (this.M0.r(aVar.a()) == 2) {
                        mediaFormat.setInteger("pcm-encoding", 4);
                    }
                }
                if (i10 >= 32) {
                    mediaFormat.setInteger("max-output-channel-count", 99);
                }
                if ("audio/raw".equals(dVar.f4864b) && !"audio/raw".equals(str3)) {
                    z12 = true;
                }
                if (!z12) {
                    iVar2 = iVar;
                } else {
                    iVar2 = null;
                }
                this.Q0 = iVar2;
                return new c.a(dVar, mediaFormat, iVar, null, mediaCrypto);
            }
        }
        z10 = false;
        this.O0 = z10;
        int i112 = this.N0;
        mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", dVar.f4865c);
        mediaFormat.setInteger("channel-count", iVar.G);
        int i122 = iVar.H;
        mediaFormat.setInteger("sample-rate", i122);
        aj.t.a0(mediaFormat, iVar.f3974v);
        aj.t.V(mediaFormat, "max-input-size", i112);
        if (i10 >= 23) {
        }
        String str32 = iVar.f3973t;
        if (i10 <= 28) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i10 >= 24) {
        }
        if (i10 >= 32) {
        }
        if ("audio/raw".equals(dVar.f4864b)) {
            z12 = true;
        }
        if (!z12) {
        }
        this.Q0 = iVar2;
        return new c.a(dVar, mediaFormat, iVar, null, mediaCrypto);
    }

    @Override // h2.m0
    public final void a(o oVar) {
        this.M0.a(oVar);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, h2.e1
    public final boolean b() {
        if (!this.M0.i() && !super.b()) {
            return false;
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, h2.e1
    public final boolean c() {
        if (this.B0 && this.M0.c()) {
            return true;
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void c0(Exception exc) {
        k.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        a.C0041a c0041a = this.L0;
        Handler handler = c0041a.f4468a;
        if (handler != null) {
            handler.post(new j2.b(c0041a, exc, 0));
        }
    }

    @Override // h2.m0
    public final o d() {
        return this.M0.d();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void d0(final String str, final long j10, final long j11) {
        final a.C0041a c0041a = this.L0;
        Handler handler = c0041a.f4468a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: j2.d
                @Override // java.lang.Runnable
                public final void run() {
                    String str2 = str;
                    long j12 = j10;
                    long j13 = j11;
                    androidx.media3.exoplayer.audio.a aVar = a.C0041a.this.f4469b;
                    int i10 = y.f11361a;
                    aVar.w(j12, j13, str2);
                }
            });
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void e0(String str) {
        a.C0041a c0041a = this.L0;
        Handler handler = c0041a.f4468a;
        if (handler != null) {
            handler.post(new q(3, c0041a, str));
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final g f0(j0 j0Var) {
        i iVar = (i) j0Var.f15337c;
        iVar.getClass();
        this.P0 = iVar;
        g f02 = super.f0(j0Var);
        i iVar2 = this.P0;
        a.C0041a c0041a = this.L0;
        Handler handler = c0041a.f4468a;
        if (handler != null) {
            handler.post(new u0(1, c0041a, iVar2, f02));
        }
        return f02;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void g0(i iVar, MediaFormat mediaFormat) {
        int i10;
        int i11;
        i iVar2 = this.Q0;
        int[] iArr = null;
        if (iVar2 != null) {
            iVar = iVar2;
        } else if (this.O != null) {
            if ("audio/raw".equals(iVar.f3973t)) {
                i10 = iVar.I;
            } else if (y.f11361a >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                i10 = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                i10 = y.v(mediaFormat.getInteger("v-bits-per-sample"));
            } else {
                i10 = 2;
            }
            i.a aVar = new i.a();
            aVar.f3988k = "audio/raw";
            aVar.f4002z = i10;
            aVar.A = iVar.J;
            aVar.B = iVar.K;
            aVar.f4000x = mediaFormat.getInteger("channel-count");
            aVar.f4001y = mediaFormat.getInteger("sample-rate");
            i iVar3 = new i(aVar);
            if (this.O0 && iVar3.G == 6 && (i11 = iVar.G) < 6) {
                int[] iArr2 = new int[i11];
                for (int i12 = 0; i12 < i11; i12++) {
                    iArr2[i12] = i12;
                }
                iArr = iArr2;
            }
            iVar = iVar3;
        }
        try {
            this.M0.m(iVar, iArr);
        } catch (AudioSink.ConfigurationException e10) {
            throw z(5001, e10.f4403a, e10, false);
        }
    }

    @Override // h2.e1, h2.f1
    public final String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void h0(long j10) {
        this.M0.getClass();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void j0() {
        this.M0.o();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void k0(DecoderInputBuffer decoderInputBuffer) {
        if (this.S0 && !decoderInputBuffer.m()) {
            if (Math.abs(decoderInputBuffer.f4392e - this.R0) > 500000) {
                this.R0 = decoderInputBuffer.f4392e;
            }
            this.S0 = false;
        }
    }

    @Override // h2.m0
    public final long l() {
        if (this.f15235f == 2) {
            C0();
        }
        return this.R0;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final boolean m0(long j10, long j11, androidx.media3.exoplayer.mediacodec.c cVar, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, i iVar) {
        byteBuffer.getClass();
        if (this.Q0 != null && (i11 & 2) != 0) {
            cVar.getClass();
            cVar.k(i10, false);
            return true;
        }
        AudioSink audioSink = this.M0;
        if (z10) {
            if (cVar != null) {
                cVar.k(i10, false);
            }
            this.F0.f15248f += i12;
            audioSink.o();
            return true;
        }
        try {
            if (!audioSink.s(byteBuffer, j12, i12)) {
                return false;
            }
            if (cVar != null) {
                cVar.k(i10, false);
            }
            this.F0.f15247e += i12;
            return true;
        } catch (AudioSink.InitializationException e10) {
            throw z(5001, this.P0, e10, e10.f4405b);
        } catch (AudioSink.WriteException e11) {
            throw z(5002, iVar, e11, e11.f4407b);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void p0() {
        try {
            this.M0.h();
        } catch (AudioSink.WriteException e10) {
            throw z(5002, e10.f4408c, e10, e10.f4407b);
        }
    }

    @Override // h2.e, h2.c1.b
    public final void r(int i10, Object obj) {
        AudioSink audioSink = this.M0;
        if (i10 != 2) {
            if (i10 != 3) {
                if (i10 != 6) {
                    switch (i10) {
                        case 9:
                            audioSink.t(((Boolean) obj).booleanValue());
                            return;
                        case 10:
                            audioSink.j(((Integer) obj).intValue());
                            return;
                        case 11:
                            this.V0 = (e1.a) obj;
                            return;
                        case 12:
                            if (y.f11361a >= 23) {
                                a.a(audioSink, obj);
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                }
                audioSink.n((a2.f) obj);
                return;
            }
            audioSink.g((androidx.media3.common.b) obj);
            return;
        }
        audioSink.p(((Float) obj).floatValue());
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final boolean v0(i iVar) {
        return this.M0.e(iVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        if (r4 != null) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int w0(e eVar, i iVar) {
        int i10;
        boolean z10;
        boolean z11;
        boolean z12;
        int i11;
        androidx.media3.exoplayer.mediacodec.d dVar;
        int i12 = 0;
        if (!n.k(iVar.f3973t)) {
            return f1.k(0, 0, 0);
        }
        if (y.f11361a >= 21) {
            i10 = 32;
        } else {
            i10 = 0;
        }
        boolean z13 = true;
        int i13 = iVar.O;
        if (i13 != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (i13 != 0 && i13 != 2) {
            z11 = false;
        } else {
            z11 = true;
        }
        int i14 = 8;
        int i15 = 4;
        AudioSink audioSink = this.M0;
        if (z11 && audioSink.e(iVar)) {
            if (z10) {
                List<androidx.media3.exoplayer.mediacodec.d> e10 = MediaCodecUtil.e("audio/raw", false, false);
                if (e10.isEmpty()) {
                    dVar = null;
                } else {
                    dVar = e10.get(0);
                }
            }
            return f1.k(4, 8, i10);
        }
        if ("audio/raw".equals(iVar.f3973t) && !audioSink.e(iVar)) {
            return f1.k(1, 0, 0);
        }
        i.a aVar = new i.a();
        aVar.f3988k = "audio/raw";
        aVar.f4000x = iVar.G;
        aVar.f4001y = iVar.H;
        aVar.f4002z = 2;
        if (!audioSink.e(aVar.a())) {
            return f1.k(1, 0, 0);
        }
        t B0 = B0(eVar, iVar, false, audioSink);
        if (B0.isEmpty()) {
            return f1.k(1, 0, 0);
        }
        if (!z11) {
            return f1.k(2, 0, 0);
        }
        androidx.media3.exoplayer.mediacodec.d dVar2 = (androidx.media3.exoplayer.mediacodec.d) B0.get(0);
        boolean d5 = dVar2.d(iVar);
        if (!d5) {
            for (int i16 = 1; i16 < B0.size(); i16++) {
                androidx.media3.exoplayer.mediacodec.d dVar3 = (androidx.media3.exoplayer.mediacodec.d) B0.get(i16);
                if (dVar3.d(iVar)) {
                    z12 = false;
                    dVar2 = dVar3;
                    break;
                }
            }
        }
        z12 = true;
        z13 = d5;
        if (!z13) {
            i15 = 3;
        }
        if (z13 && dVar2.e(iVar)) {
            i14 = 16;
        }
        if (dVar2.f4869g) {
            i11 = 64;
        } else {
            i11 = 0;
        }
        if (z12) {
            i12 = 128;
        }
        return i15 | i14 | i10 | i11 | i12;
    }

    @Override // h2.e, h2.e1
    public final m0 x() {
        return this;
    }
}
