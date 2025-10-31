package androidx.media3.extractor.flv;

import androidx.media3.common.ParserException;
import b3.f0;

/* loaded from: classes.dex */
public abstract class TagPayloadReader {

    /* renamed from: a, reason: collision with root package name */
    public final f0 f5236a;

    /* loaded from: classes.dex */
    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String str) {
            super(str, null, false, 1);
        }
    }

    public TagPayloadReader(f0 f0Var) {
        this.f5236a = f0Var;
    }
}
