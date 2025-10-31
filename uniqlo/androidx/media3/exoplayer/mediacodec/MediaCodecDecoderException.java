package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import androidx.media3.decoder.DecoderException;
import d2.y;

/* loaded from: classes.dex */
public class MediaCodecDecoderException extends DecoderException {

    /* renamed from: a, reason: collision with root package name */
    public final String f4804a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MediaCodecDecoderException(IllegalStateException illegalStateException, d dVar) {
        super(r0.toString(), illegalStateException);
        String str;
        StringBuilder sb2 = new StringBuilder("Decoder failed: ");
        String str2 = null;
        if (dVar == null) {
            str = null;
        } else {
            str = dVar.f4863a;
        }
        sb2.append(str);
        if (y.f11361a >= 21 && (illegalStateException instanceof MediaCodec.CodecException)) {
            str2 = ((MediaCodec.CodecException) illegalStateException).getDiagnosticInfo();
        }
        this.f4804a = str2;
    }
}
