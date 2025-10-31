package u3;

import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.extractor.text.SubtitleDecoderException;
import com.google.android.gms.common.api.a;
import java.nio.ByteBuffer;

/* compiled from: SimpleSubtitleDecoder.java */
/* loaded from: classes.dex */
public abstract class c extends g2.f<f, g, SubtitleDecoderException> implements e {
    public c() {
        super(new f[2], new g[2]);
        boolean z10;
        int i10 = this.f14565g;
        DecoderInputBuffer[] decoderInputBufferArr = this.f14563e;
        if (i10 == decoderInputBufferArr.length) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.i(z10);
        for (DecoderInputBuffer decoderInputBuffer : decoderInputBufferArr) {
            decoderInputBuffer.p(1024);
        }
    }

    @Override // g2.f
    public final SubtitleDecoderException f(DecoderInputBuffer decoderInputBuffer, g2.e eVar, boolean z10) {
        f fVar = (f) decoderInputBuffer;
        g gVar = (g) eVar;
        try {
            ByteBuffer byteBuffer = fVar.f4390c;
            byteBuffer.getClass();
            gVar.o(fVar.f4392e, h(byteBuffer.array(), byteBuffer.limit(), z10), fVar.f32042q);
            gVar.f14546a &= a.e.API_PRIORITY_OTHER;
            return null;
        } catch (SubtitleDecoderException e10) {
            return e10;
        }
    }

    public abstract d h(byte[] bArr, int i10, boolean z10);

    @Override // u3.e
    public final void c(long j10) {
    }
}
