package j2;

import androidx.media3.common.audio.AudioProcessor;
import java.nio.ByteBuffer;

/* compiled from: FloatResamplingAudioProcessor.java */
/* loaded from: classes.dex */
public final class k extends h {

    /* renamed from: i, reason: collision with root package name */
    public static final int f17715i = Float.floatToIntBits(Float.NaN);

    @Override // j2.h
    public final AudioProcessor.a a(AudioProcessor.a aVar) {
        boolean z10;
        int i10 = aVar.f3904c;
        if (i10 != 536870912 && i10 != 805306368 && i10 != 4) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            if (i10 != 4) {
                return new AudioProcessor.a(aVar.f3902a, aVar.f3903b, 4);
            }
            return AudioProcessor.a.f3901e;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(aVar);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void e(ByteBuffer byteBuffer) {
        ByteBuffer j10;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i10 = limit - position;
        int i11 = this.f17706b.f3904c;
        int i12 = f17715i;
        if (i11 != 536870912) {
            if (i11 == 805306368) {
                j10 = j(i10);
                while (position < limit) {
                    int floatToIntBits = Float.floatToIntBits((float) (((byteBuffer.get(position) & 255) | ((byteBuffer.get(position + 1) & 255) << 8) | ((byteBuffer.get(position + 2) & 255) << 16) | ((byteBuffer.get(position + 3) & 255) << 24)) * 4.656612875245797E-10d));
                    if (floatToIntBits == i12) {
                        floatToIntBits = Float.floatToIntBits(0.0f);
                    }
                    j10.putInt(floatToIntBits);
                    position += 4;
                }
            } else {
                throw new IllegalStateException();
            }
        } else {
            j10 = j((i10 / 3) * 4);
            while (position < limit) {
                int floatToIntBits2 = Float.floatToIntBits((float) ((((byteBuffer.get(position) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position + 2) & 255) << 24)) * 4.656612875245797E-10d));
                if (floatToIntBits2 == i12) {
                    floatToIntBits2 = Float.floatToIntBits(0.0f);
                }
                j10.putInt(floatToIntBits2);
                position += 3;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        j10.flip();
    }
}
