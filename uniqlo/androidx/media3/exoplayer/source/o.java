package androidx.media3.exoplayer.source;

import android.media.MediaCodec;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.source.p;
import b3.f0;
import d2.y;
import g2.c;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* compiled from: SampleDataQueue.java */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final x2.b f5133a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5134b;

    /* renamed from: c, reason: collision with root package name */
    public final d2.q f5135c;

    /* renamed from: d, reason: collision with root package name */
    public a f5136d;

    /* renamed from: e, reason: collision with root package name */
    public a f5137e;

    /* renamed from: f, reason: collision with root package name */
    public a f5138f;

    /* renamed from: g, reason: collision with root package name */
    public long f5139g;

    /* compiled from: SampleDataQueue.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public long f5140a;

        /* renamed from: b, reason: collision with root package name */
        public long f5141b;

        /* renamed from: c, reason: collision with root package name */
        public x2.a f5142c;

        /* renamed from: d, reason: collision with root package name */
        public a f5143d;

        public a(int i10, long j10) {
            boolean z10;
            if (this.f5142c == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            ac.g.i(z10);
            this.f5140a = j10;
            this.f5141b = j10 + i10;
        }
    }

    public o(x2.b bVar) {
        this.f5133a = bVar;
        int i10 = ((x2.e) bVar).f35076b;
        this.f5134b = i10;
        this.f5135c = new d2.q(32);
        a aVar = new a(i10, 0L);
        this.f5136d = aVar;
        this.f5137e = aVar;
        this.f5138f = aVar;
    }

    public static a d(a aVar, long j10, ByteBuffer byteBuffer, int i10) {
        while (j10 >= aVar.f5141b) {
            aVar = aVar.f5143d;
        }
        while (i10 > 0) {
            int min = Math.min(i10, (int) (aVar.f5141b - j10));
            x2.a aVar2 = aVar.f5142c;
            byteBuffer.put(aVar2.f35065a, ((int) (j10 - aVar.f5140a)) + aVar2.f35066b, min);
            i10 -= min;
            j10 += min;
            if (j10 == aVar.f5141b) {
                aVar = aVar.f5143d;
            }
        }
        return aVar;
    }

    public static a e(a aVar, long j10, byte[] bArr, int i10) {
        while (j10 >= aVar.f5141b) {
            aVar = aVar.f5143d;
        }
        int i11 = i10;
        while (i11 > 0) {
            int min = Math.min(i11, (int) (aVar.f5141b - j10));
            x2.a aVar2 = aVar.f5142c;
            System.arraycopy(aVar2.f35065a, ((int) (j10 - aVar.f5140a)) + aVar2.f35066b, bArr, i10 - i11, min);
            i11 -= min;
            j10 += min;
            if (j10 == aVar.f5141b) {
                aVar = aVar.f5143d;
            }
        }
        return aVar;
    }

    public static a f(a aVar, DecoderInputBuffer decoderInputBuffer, p.a aVar2, d2.q qVar) {
        boolean z10;
        if (decoderInputBuffer.l(1073741824)) {
            long j10 = aVar2.f5169b;
            int i10 = 1;
            qVar.D(1);
            a e10 = e(aVar, j10, qVar.f11343a, 1);
            long j11 = j10 + 1;
            byte b9 = qVar.f11343a[0];
            if ((b9 & 128) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            int i11 = b9 & Byte.MAX_VALUE;
            g2.c cVar = decoderInputBuffer.f4389b;
            byte[] bArr = cVar.f14547a;
            if (bArr == null) {
                cVar.f14547a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            aVar = e(e10, j11, cVar.f14547a, i11);
            long j12 = j11 + i11;
            if (z10) {
                qVar.D(2);
                aVar = e(aVar, j12, qVar.f11343a, 2);
                j12 += 2;
                i10 = qVar.A();
            }
            int[] iArr = cVar.f14550d;
            if (iArr == null || iArr.length < i10) {
                iArr = new int[i10];
            }
            int[] iArr2 = cVar.f14551e;
            if (iArr2 == null || iArr2.length < i10) {
                iArr2 = new int[i10];
            }
            if (z10) {
                int i12 = i10 * 6;
                qVar.D(i12);
                aVar = e(aVar, j12, qVar.f11343a, i12);
                j12 += i12;
                qVar.G(0);
                for (int i13 = 0; i13 < i10; i13++) {
                    iArr[i13] = qVar.A();
                    iArr2[i13] = qVar.y();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = aVar2.f5168a - ((int) (j12 - aVar2.f5169b));
            }
            f0.a aVar3 = aVar2.f5170c;
            int i14 = y.f11361a;
            byte[] bArr2 = aVar3.f6470b;
            byte[] bArr3 = cVar.f14547a;
            cVar.f14552f = i10;
            cVar.f14550d = iArr;
            cVar.f14551e = iArr2;
            cVar.f14548b = bArr2;
            cVar.f14547a = bArr3;
            int i15 = aVar3.f6469a;
            cVar.f14549c = i15;
            int i16 = aVar3.f6471c;
            cVar.f14553g = i16;
            int i17 = aVar3.f6472d;
            cVar.h = i17;
            MediaCodec.CryptoInfo cryptoInfo = cVar.f14554i;
            cryptoInfo.numSubSamples = i10;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i15;
            if (y.f11361a >= 24) {
                c.a aVar4 = cVar.f14555j;
                aVar4.getClass();
                MediaCodec.CryptoInfo.Pattern pattern = aVar4.f14557b;
                pattern.set(i16, i17);
                aVar4.f14556a.setPattern(pattern);
            }
            long j13 = aVar2.f5169b;
            int i18 = (int) (j12 - j13);
            aVar2.f5169b = j13 + i18;
            aVar2.f5168a -= i18;
        }
        if (decoderInputBuffer.l(268435456)) {
            qVar.D(4);
            a e11 = e(aVar, aVar2.f5169b, qVar.f11343a, 4);
            int y10 = qVar.y();
            aVar2.f5169b += 4;
            aVar2.f5168a -= 4;
            decoderInputBuffer.p(y10);
            a d5 = d(e11, aVar2.f5169b, decoderInputBuffer.f4390c, y10);
            aVar2.f5169b += y10;
            int i19 = aVar2.f5168a - y10;
            aVar2.f5168a = i19;
            ByteBuffer byteBuffer = decoderInputBuffer.f4393f;
            if (byteBuffer != null && byteBuffer.capacity() >= i19) {
                decoderInputBuffer.f4393f.clear();
            } else {
                decoderInputBuffer.f4393f = ByteBuffer.allocate(i19);
            }
            return d(d5, aVar2.f5169b, decoderInputBuffer.f4393f, aVar2.f5168a);
        }
        decoderInputBuffer.p(aVar2.f5168a);
        return d(aVar, aVar2.f5169b, decoderInputBuffer.f4390c, aVar2.f5168a);
    }

    public final void a(a aVar) {
        if (aVar.f5142c == null) {
            return;
        }
        x2.e eVar = (x2.e) this.f5133a;
        synchronized (eVar) {
            a aVar2 = aVar;
            while (aVar2 != null) {
                x2.a[] aVarArr = eVar.f35080f;
                int i10 = eVar.f35079e;
                eVar.f35079e = i10 + 1;
                x2.a aVar3 = aVar2.f5142c;
                aVar3.getClass();
                aVarArr[i10] = aVar3;
                eVar.f35078d--;
                aVar2 = aVar2.f5143d;
                if (aVar2 == null || aVar2.f5142c == null) {
                    aVar2 = null;
                }
            }
            eVar.notifyAll();
        }
        aVar.f5142c = null;
        aVar.f5143d = null;
    }

    public final void b(long j10) {
        a aVar;
        if (j10 == -1) {
            return;
        }
        while (true) {
            aVar = this.f5136d;
            if (j10 < aVar.f5141b) {
                break;
            }
            x2.b bVar = this.f5133a;
            x2.a aVar2 = aVar.f5142c;
            x2.e eVar = (x2.e) bVar;
            synchronized (eVar) {
                x2.a[] aVarArr = eVar.f35080f;
                int i10 = eVar.f35079e;
                eVar.f35079e = i10 + 1;
                aVarArr[i10] = aVar2;
                eVar.f35078d--;
                eVar.notifyAll();
            }
            a aVar3 = this.f5136d;
            aVar3.f5142c = null;
            a aVar4 = aVar3.f5143d;
            aVar3.f5143d = null;
            this.f5136d = aVar4;
        }
        if (this.f5137e.f5140a < aVar.f5140a) {
            this.f5137e = aVar;
        }
    }

    public final int c(int i10) {
        x2.a aVar;
        a aVar2 = this.f5138f;
        if (aVar2.f5142c == null) {
            x2.e eVar = (x2.e) this.f5133a;
            synchronized (eVar) {
                int i11 = eVar.f35078d + 1;
                eVar.f35078d = i11;
                int i12 = eVar.f35079e;
                if (i12 > 0) {
                    x2.a[] aVarArr = eVar.f35080f;
                    int i13 = i12 - 1;
                    eVar.f35079e = i13;
                    aVar = aVarArr[i13];
                    aVar.getClass();
                    eVar.f35080f[eVar.f35079e] = null;
                } else {
                    x2.a aVar3 = new x2.a(new byte[eVar.f35076b], 0);
                    x2.a[] aVarArr2 = eVar.f35080f;
                    if (i11 > aVarArr2.length) {
                        eVar.f35080f = (x2.a[]) Arrays.copyOf(aVarArr2, aVarArr2.length * 2);
                    }
                    aVar = aVar3;
                }
            }
            a aVar4 = new a(this.f5134b, this.f5138f.f5141b);
            aVar2.f5142c = aVar;
            aVar2.f5143d = aVar4;
        }
        return Math.min(i10, (int) (this.f5138f.f5141b - this.f5139g));
    }
}
