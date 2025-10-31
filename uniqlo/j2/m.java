package j2;

import androidx.media3.common.audio.AudioProcessor;
import d2.y;
import java.nio.ByteBuffer;

/* compiled from: SilenceSkippingAudioProcessor.java */
/* loaded from: classes.dex */
public final class m extends h {

    /* renamed from: i, reason: collision with root package name */
    public final long f17716i = 150000;

    /* renamed from: j, reason: collision with root package name */
    public final long f17717j = 20000;

    /* renamed from: k, reason: collision with root package name */
    public final short f17718k = 1024;

    /* renamed from: l, reason: collision with root package name */
    public int f17719l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f17720m;

    /* renamed from: n, reason: collision with root package name */
    public byte[] f17721n;

    /* renamed from: o, reason: collision with root package name */
    public byte[] f17722o;

    /* renamed from: p, reason: collision with root package name */
    public int f17723p;

    /* renamed from: q, reason: collision with root package name */
    public int f17724q;

    /* renamed from: r, reason: collision with root package name */
    public int f17725r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f17726s;

    /* renamed from: t, reason: collision with root package name */
    public long f17727t;

    public m() {
        byte[] bArr = y.f11366f;
        this.f17721n = bArr;
        this.f17722o = bArr;
    }

    @Override // j2.h
    public final AudioProcessor.a a(AudioProcessor.a aVar) {
        if (aVar.f3904c == 2) {
            if (!this.f17720m) {
                return AudioProcessor.a.f3901e;
            }
            return aVar;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(aVar);
    }

    @Override // j2.h
    public final void b() {
        if (this.f17720m) {
            AudioProcessor.a aVar = this.f17706b;
            int i10 = aVar.f3905d;
            this.f17719l = i10;
            int i11 = aVar.f3902a;
            int i12 = ((int) ((this.f17716i * i11) / 1000000)) * i10;
            if (this.f17721n.length != i12) {
                this.f17721n = new byte[i12];
            }
            int i13 = ((int) ((this.f17717j * i11) / 1000000)) * i10;
            this.f17725r = i13;
            if (this.f17722o.length != i13) {
                this.f17722o = new byte[i13];
            }
        }
        this.f17723p = 0;
        this.f17727t = 0L;
        this.f17724q = 0;
        this.f17726s = false;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void e(ByteBuffer byteBuffer) {
        int position;
        while (byteBuffer.hasRemaining() && !this.f17711g.hasRemaining()) {
            int i10 = this.f17723p;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        int limit = byteBuffer.limit();
                        int k10 = k(byteBuffer);
                        byteBuffer.limit(k10);
                        this.f17727t += byteBuffer.remaining() / this.f17719l;
                        m(byteBuffer, this.f17722o, this.f17725r);
                        if (k10 < limit) {
                            l(this.f17722o, this.f17725r);
                            this.f17723p = 0;
                            byteBuffer.limit(limit);
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                } else {
                    int limit2 = byteBuffer.limit();
                    int k11 = k(byteBuffer);
                    int position2 = k11 - byteBuffer.position();
                    byte[] bArr = this.f17721n;
                    int length = bArr.length;
                    int i11 = this.f17724q;
                    int i12 = length - i11;
                    if (k11 < limit2 && position2 < i12) {
                        l(bArr, i11);
                        this.f17724q = 0;
                        this.f17723p = 0;
                    } else {
                        int min = Math.min(position2, i12);
                        byteBuffer.limit(byteBuffer.position() + min);
                        byteBuffer.get(this.f17721n, this.f17724q, min);
                        int i13 = this.f17724q + min;
                        this.f17724q = i13;
                        byte[] bArr2 = this.f17721n;
                        if (i13 == bArr2.length) {
                            if (this.f17726s) {
                                l(bArr2, this.f17725r);
                                this.f17727t += (this.f17724q - (this.f17725r * 2)) / this.f17719l;
                            } else {
                                this.f17727t += (i13 - this.f17725r) / this.f17719l;
                            }
                            m(byteBuffer, this.f17721n, this.f17724q);
                            this.f17724q = 0;
                            this.f17723p = 2;
                        }
                        byteBuffer.limit(limit2);
                    }
                }
            } else {
                int limit3 = byteBuffer.limit();
                byteBuffer.limit(Math.min(limit3, byteBuffer.position() + this.f17721n.length));
                int limit4 = byteBuffer.limit();
                while (true) {
                    limit4 -= 2;
                    if (limit4 >= byteBuffer.position()) {
                        if (Math.abs((int) byteBuffer.getShort(limit4)) > this.f17718k) {
                            int i14 = this.f17719l;
                            position = ((limit4 / i14) * i14) + i14;
                            break;
                        }
                    } else {
                        position = byteBuffer.position();
                        break;
                    }
                }
                if (position == byteBuffer.position()) {
                    this.f17723p = 1;
                } else {
                    byteBuffer.limit(position);
                    int remaining = byteBuffer.remaining();
                    j(remaining).put(byteBuffer).flip();
                    if (remaining > 0) {
                        this.f17726s = true;
                    }
                }
                byteBuffer.limit(limit3);
            }
        }
    }

    @Override // j2.h
    public final void h() {
        int i10 = this.f17724q;
        if (i10 > 0) {
            l(this.f17721n, i10);
        }
        if (!this.f17726s) {
            this.f17727t += this.f17725r / this.f17719l;
        }
    }

    @Override // j2.h
    public final void i() {
        this.f17720m = false;
        this.f17725r = 0;
        byte[] bArr = y.f11366f;
        this.f17721n = bArr;
        this.f17722o = bArr;
    }

    @Override // j2.h, androidx.media3.common.audio.AudioProcessor
    public final boolean isActive() {
        return this.f17720m;
    }

    public final int k(ByteBuffer byteBuffer) {
        for (int position = byteBuffer.position(); position < byteBuffer.limit(); position += 2) {
            if (Math.abs((int) byteBuffer.getShort(position)) > this.f17718k) {
                int i10 = this.f17719l;
                return (position / i10) * i10;
            }
        }
        return byteBuffer.limit();
    }

    public final void l(byte[] bArr, int i10) {
        j(i10).put(bArr, 0, i10).flip();
        if (i10 > 0) {
            this.f17726s = true;
        }
    }

    public final void m(ByteBuffer byteBuffer, byte[] bArr, int i10) {
        int min = Math.min(byteBuffer.remaining(), this.f17725r);
        int i11 = this.f17725r - min;
        System.arraycopy(bArr, i10 - i11, this.f17722o, 0, i11);
        byteBuffer.position(byteBuffer.limit() - min);
        byteBuffer.get(this.f17722o, i11, min);
    }
}
