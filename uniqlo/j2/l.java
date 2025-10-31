package j2;

import androidx.media3.common.audio.AudioProcessor;
import d2.y;
import java.nio.ByteBuffer;

/* compiled from: ResamplingAudioProcessor.java */
/* loaded from: classes.dex */
public final class l extends h {
    @Override // j2.h
    public final AudioProcessor.a a(AudioProcessor.a aVar) {
        int i10 = aVar.f3904c;
        if (i10 != 3 && i10 != 2 && i10 != 268435456 && i10 != 536870912 && i10 != 805306368 && i10 != 4) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        if (i10 != 2) {
            return new AudioProcessor.a(aVar.f3902a, aVar.f3903b, 2);
        }
        return AudioProcessor.a.f3901e;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00af A[ADDED_TO_REGION, LOOP:4: B:33:0x00af->B:34:0x00b1, LOOP_START, PHI: r0
      0x00af: PHI (r0v1 int) = (r0v0 int), (r0v2 int) binds: [B:12:0x0037, B:34:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.media3.common.audio.AudioProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(ByteBuffer byteBuffer) {
        int i10;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i11 = limit - position;
        int i12 = this.f17706b.f3904c;
        if (i12 != 3) {
            if (i12 != 4) {
                if (i12 != 268435456) {
                    if (i12 != 536870912) {
                        if (i12 != 805306368) {
                            throw new IllegalStateException();
                        }
                    } else {
                        i11 /= 3;
                    }
                }
                ByteBuffer j10 = j(i11);
                i10 = this.f17706b.f3904c;
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 != 268435456) {
                            if (i10 != 536870912) {
                                if (i10 == 805306368) {
                                    while (position < limit) {
                                        j10.put(byteBuffer.get(position + 2));
                                        j10.put(byteBuffer.get(position + 3));
                                        position += 4;
                                    }
                                } else {
                                    throw new IllegalStateException();
                                }
                            } else {
                                while (position < limit) {
                                    j10.put(byteBuffer.get(position + 1));
                                    j10.put(byteBuffer.get(position + 2));
                                    position += 3;
                                }
                            }
                        } else {
                            while (position < limit) {
                                j10.put(byteBuffer.get(position + 1));
                                j10.put(byteBuffer.get(position));
                                position += 2;
                            }
                        }
                    } else {
                        while (position < limit) {
                            short g4 = (short) (y.g(byteBuffer.getFloat(position), -1.0f, 1.0f) * 32767.0f);
                            j10.put((byte) (g4 & 255));
                            j10.put((byte) ((g4 >> 8) & 255));
                            position += 4;
                        }
                    }
                } else {
                    while (position < limit) {
                        j10.put((byte) 0);
                        j10.put((byte) ((byteBuffer.get(position) & 255) - 128));
                        position++;
                    }
                }
                byteBuffer.position(byteBuffer.limit());
                j10.flip();
            }
            i11 /= 2;
            ByteBuffer j102 = j(i11);
            i10 = this.f17706b.f3904c;
            if (i10 != 3) {
            }
            byteBuffer.position(byteBuffer.limit());
            j102.flip();
        }
        i11 *= 2;
        ByteBuffer j1022 = j(i11);
        i10 = this.f17706b.f3904c;
        if (i10 != 3) {
        }
        byteBuffer.position(byteBuffer.limit());
        j1022.flip();
    }
}
