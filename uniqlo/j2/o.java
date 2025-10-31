package j2;

import androidx.media3.common.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* compiled from: SonicAudioProcessor.java */
/* loaded from: classes.dex */
public final class o implements AudioProcessor {

    /* renamed from: b, reason: collision with root package name */
    public int f17748b;

    /* renamed from: c, reason: collision with root package name */
    public float f17749c = 1.0f;

    /* renamed from: d, reason: collision with root package name */
    public float f17750d = 1.0f;

    /* renamed from: e, reason: collision with root package name */
    public AudioProcessor.a f17751e;

    /* renamed from: f, reason: collision with root package name */
    public AudioProcessor.a f17752f;

    /* renamed from: g, reason: collision with root package name */
    public AudioProcessor.a f17753g;
    public AudioProcessor.a h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f17754i;

    /* renamed from: j, reason: collision with root package name */
    public n f17755j;

    /* renamed from: k, reason: collision with root package name */
    public ByteBuffer f17756k;

    /* renamed from: l, reason: collision with root package name */
    public ShortBuffer f17757l;

    /* renamed from: m, reason: collision with root package name */
    public ByteBuffer f17758m;

    /* renamed from: n, reason: collision with root package name */
    public long f17759n;

    /* renamed from: o, reason: collision with root package name */
    public long f17760o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f17761p;

    public o() {
        AudioProcessor.a aVar = AudioProcessor.a.f3901e;
        this.f17751e = aVar;
        this.f17752f = aVar;
        this.f17753g = aVar;
        this.h = aVar;
        ByteBuffer byteBuffer = AudioProcessor.f3900a;
        this.f17756k = byteBuffer;
        this.f17757l = byteBuffer.asShortBuffer();
        this.f17758m = byteBuffer;
        this.f17748b = -1;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final boolean c() {
        n nVar;
        if (this.f17761p && ((nVar = this.f17755j) == null || nVar.f17739m * nVar.f17729b * 2 == 0)) {
            return true;
        }
        return false;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final ByteBuffer d() {
        n nVar = this.f17755j;
        if (nVar != null) {
            int i10 = nVar.f17739m;
            int i11 = nVar.f17729b;
            int i12 = i10 * i11 * 2;
            if (i12 > 0) {
                if (this.f17756k.capacity() < i12) {
                    ByteBuffer order = ByteBuffer.allocateDirect(i12).order(ByteOrder.nativeOrder());
                    this.f17756k = order;
                    this.f17757l = order.asShortBuffer();
                } else {
                    this.f17756k.clear();
                    this.f17757l.clear();
                }
                ShortBuffer shortBuffer = this.f17757l;
                int min = Math.min(shortBuffer.remaining() / i11, nVar.f17739m);
                int i13 = min * i11;
                shortBuffer.put(nVar.f17738l, 0, i13);
                int i14 = nVar.f17739m - min;
                nVar.f17739m = i14;
                short[] sArr = nVar.f17738l;
                System.arraycopy(sArr, i13, sArr, 0, i14 * i11);
                this.f17760o += i12;
                this.f17756k.limit(i12);
                this.f17758m = this.f17756k;
            }
        }
        ByteBuffer byteBuffer = this.f17758m;
        this.f17758m = AudioProcessor.f3900a;
        return byteBuffer;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void e(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        n nVar = this.f17755j;
        nVar.getClass();
        ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
        int remaining = byteBuffer.remaining();
        this.f17759n += remaining;
        int remaining2 = asShortBuffer.remaining();
        int i10 = nVar.f17729b;
        int i11 = remaining2 / i10;
        short[] b9 = nVar.b(nVar.f17736j, nVar.f17737k, i11);
        nVar.f17736j = b9;
        asShortBuffer.get(b9, nVar.f17737k * i10, ((i11 * i10) * 2) / 2);
        nVar.f17737k += i11;
        nVar.e();
        byteBuffer.position(byteBuffer.position() + remaining);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void f() {
        n nVar = this.f17755j;
        if (nVar != null) {
            int i10 = nVar.f17737k;
            float f10 = nVar.f17730c;
            float f11 = nVar.f17731d;
            int i11 = nVar.f17739m + ((int) ((((i10 / (f10 / f11)) + nVar.f17741o) / (nVar.f17732e * f11)) + 0.5f));
            short[] sArr = nVar.f17736j;
            int i12 = nVar.h * 2;
            nVar.f17736j = nVar.b(sArr, i10, i12 + i10);
            int i13 = 0;
            while (true) {
                int i14 = nVar.f17729b;
                if (i13 >= i12 * i14) {
                    break;
                }
                nVar.f17736j[(i14 * i10) + i13] = 0;
                i13++;
            }
            nVar.f17737k = i12 + nVar.f17737k;
            nVar.e();
            if (nVar.f17739m > i11) {
                nVar.f17739m = i11;
            }
            nVar.f17737k = 0;
            nVar.f17744r = 0;
            nVar.f17741o = 0;
        }
        this.f17761p = true;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void flush() {
        if (isActive()) {
            AudioProcessor.a aVar = this.f17751e;
            this.f17753g = aVar;
            AudioProcessor.a aVar2 = this.f17752f;
            this.h = aVar2;
            if (this.f17754i) {
                this.f17755j = new n(this.f17749c, this.f17750d, aVar.f3902a, aVar.f3903b, aVar2.f3902a);
            } else {
                n nVar = this.f17755j;
                if (nVar != null) {
                    nVar.f17737k = 0;
                    nVar.f17739m = 0;
                    nVar.f17741o = 0;
                    nVar.f17742p = 0;
                    nVar.f17743q = 0;
                    nVar.f17744r = 0;
                    nVar.f17745s = 0;
                    nVar.f17746t = 0;
                    nVar.u = 0;
                    nVar.f17747v = 0;
                }
            }
        }
        this.f17758m = AudioProcessor.f3900a;
        this.f17759n = 0L;
        this.f17760o = 0L;
        this.f17761p = false;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final AudioProcessor.a g(AudioProcessor.a aVar) {
        if (aVar.f3904c == 2) {
            int i10 = this.f17748b;
            if (i10 == -1) {
                i10 = aVar.f3902a;
            }
            this.f17751e = aVar;
            AudioProcessor.a aVar2 = new AudioProcessor.a(i10, aVar.f3903b, 2);
            this.f17752f = aVar2;
            this.f17754i = true;
            return aVar2;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(aVar);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final boolean isActive() {
        if (this.f17752f.f3902a != -1 && (Math.abs(this.f17749c - 1.0f) >= 1.0E-4f || Math.abs(this.f17750d - 1.0f) >= 1.0E-4f || this.f17752f.f3902a != this.f17751e.f3902a)) {
            return true;
        }
        return false;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void reset() {
        this.f17749c = 1.0f;
        this.f17750d = 1.0f;
        AudioProcessor.a aVar = AudioProcessor.a.f3901e;
        this.f17751e = aVar;
        this.f17752f = aVar;
        this.f17753g = aVar;
        this.h = aVar;
        ByteBuffer byteBuffer = AudioProcessor.f3900a;
        this.f17756k = byteBuffer;
        this.f17757l = byteBuffer.asShortBuffer();
        this.f17758m = byteBuffer;
        this.f17748b = -1;
        this.f17754i = false;
        this.f17755j = null;
        this.f17759n = 0L;
        this.f17760o = 0L;
        this.f17761p = false;
    }
}
