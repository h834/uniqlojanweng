package j2;

import androidx.media3.common.audio.AudioProcessor;
import java.nio.ByteBuffer;

/* compiled from: ChannelMappingAudioProcessor.java */
/* loaded from: classes.dex */
public final class i extends h {

    /* renamed from: i, reason: collision with root package name */
    public int[] f17712i;

    /* renamed from: j, reason: collision with root package name */
    public int[] f17713j;

    @Override // j2.h
    public final AudioProcessor.a a(AudioProcessor.a aVar) {
        boolean z10;
        boolean z11;
        int[] iArr = this.f17712i;
        if (iArr == null) {
            return AudioProcessor.a.f3901e;
        }
        if (aVar.f3904c == 2) {
            int length = iArr.length;
            int i10 = aVar.f3903b;
            if (i10 != length) {
                z10 = true;
            } else {
                z10 = false;
            }
            for (int i11 = 0; i11 < iArr.length; i11++) {
                int i12 = iArr[i11];
                if (i12 < i10) {
                    if (i12 != i11) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z10 |= z11;
                } else {
                    throw new AudioProcessor.UnhandledAudioFormatException(aVar);
                }
            }
            if (z10) {
                return new AudioProcessor.a(aVar.f3902a, iArr.length, 2);
            }
            return AudioProcessor.a.f3901e;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(aVar);
    }

    @Override // j2.h
    public final void b() {
        this.f17713j = this.f17712i;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void e(ByteBuffer byteBuffer) {
        int[] iArr = this.f17713j;
        iArr.getClass();
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer j10 = j(((limit - position) / this.f17706b.f3905d) * this.f17707c.f3905d);
        while (position < limit) {
            for (int i10 : iArr) {
                j10.putShort(byteBuffer.getShort((i10 * 2) + position));
            }
            position += this.f17706b.f3905d;
        }
        byteBuffer.position(limit);
        j10.flip();
    }

    @Override // j2.h
    public final void i() {
        this.f17713j = null;
        this.f17712i = null;
    }
}
