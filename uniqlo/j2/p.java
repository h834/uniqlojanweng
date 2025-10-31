package j2;

import androidx.media3.common.audio.AudioProcessor;
import d2.y;
import java.nio.ByteBuffer;

/* compiled from: TrimmingAudioProcessor.java */
/* loaded from: classes.dex */
public final class p extends h {

    /* renamed from: i, reason: collision with root package name */
    public int f17762i;

    /* renamed from: j, reason: collision with root package name */
    public int f17763j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f17764k;

    /* renamed from: l, reason: collision with root package name */
    public int f17765l;

    /* renamed from: m, reason: collision with root package name */
    public byte[] f17766m = y.f11366f;

    /* renamed from: n, reason: collision with root package name */
    public int f17767n;

    /* renamed from: o, reason: collision with root package name */
    public long f17768o;

    @Override // j2.h
    public final AudioProcessor.a a(AudioProcessor.a aVar) {
        if (aVar.f3904c == 2) {
            this.f17764k = true;
            if (this.f17762i == 0 && this.f17763j == 0) {
                return AudioProcessor.a.f3901e;
            }
            return aVar;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(aVar);
    }

    @Override // j2.h
    public final void b() {
        if (this.f17764k) {
            this.f17764k = false;
            int i10 = this.f17763j;
            int i11 = this.f17706b.f3905d;
            this.f17766m = new byte[i10 * i11];
            this.f17765l = this.f17762i * i11;
        }
        this.f17767n = 0;
    }

    @Override // j2.h, androidx.media3.common.audio.AudioProcessor
    public final boolean c() {
        if (super.c() && this.f17767n == 0) {
            return true;
        }
        return false;
    }

    @Override // j2.h, androidx.media3.common.audio.AudioProcessor
    public final ByteBuffer d() {
        int i10;
        if (super.c() && (i10 = this.f17767n) > 0) {
            j(i10).put(this.f17766m, 0, this.f17767n).flip();
            this.f17767n = 0;
        }
        return super.d();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void e(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i10 = limit - position;
        if (i10 == 0) {
            return;
        }
        int min = Math.min(i10, this.f17765l);
        this.f17768o += min / this.f17706b.f3905d;
        this.f17765l -= min;
        byteBuffer.position(position + min);
        if (this.f17765l > 0) {
            return;
        }
        int i11 = i10 - min;
        int length = (this.f17767n + i11) - this.f17766m.length;
        ByteBuffer j10 = j(length);
        int h = y.h(length, 0, this.f17767n);
        j10.put(this.f17766m, 0, h);
        int h10 = y.h(length - h, 0, i11);
        byteBuffer.limit(byteBuffer.position() + h10);
        j10.put(byteBuffer);
        byteBuffer.limit(limit);
        int i12 = i11 - h10;
        int i13 = this.f17767n - h;
        this.f17767n = i13;
        byte[] bArr = this.f17766m;
        System.arraycopy(bArr, h, bArr, 0, i13);
        byteBuffer.get(this.f17766m, this.f17767n, i12);
        this.f17767n += i12;
        j10.flip();
    }

    @Override // j2.h
    public final void h() {
        if (this.f17764k) {
            if (this.f17767n > 0) {
                this.f17768o += r0 / this.f17706b.f3905d;
            }
            this.f17767n = 0;
        }
    }

    @Override // j2.h
    public final void i() {
        this.f17766m = y.f11366f;
    }
}
