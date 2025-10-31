package androidx.media3.exoplayer.mediacodec;

import a2.n;
import android.media.MediaCodec;
import androidx.media3.exoplayer.mediacodec.a;
import androidx.media3.exoplayer.mediacodec.c;
import androidx.media3.exoplayer.mediacodec.f;
import d2.k;
import d2.y;
import java.io.IOException;
import mp.t;

/* compiled from: DefaultMediaCodecAdapterFactory.java */
/* loaded from: classes.dex */
public final class b implements c.b {
    @Override // androidx.media3.exoplayer.mediacodec.c.b
    public final c a(c.a aVar) {
        int i10 = y.f11361a;
        if (i10 >= 23 && i10 >= 31) {
            int i11 = n.i(aVar.f4860c.f3973t);
            k.e("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + y.B(i11));
            return new a.C0047a(i11).a(aVar);
        }
        MediaCodec mediaCodec = null;
        try {
            mediaCodec = f.a.b(aVar);
            t.c("configureCodec");
            mediaCodec.configure(aVar.f4859b, aVar.f4861d, aVar.f4862e, 0);
            t.o();
            t.c("startCodec");
            mediaCodec.start();
            t.o();
            return new f(mediaCodec);
        } catch (IOException | RuntimeException e10) {
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e10;
        }
    }
}
