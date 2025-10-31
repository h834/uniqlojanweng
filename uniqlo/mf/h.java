package mf;

import androidx.annotation.NonNull;
import com.google.firebase.encoders.EncodingException;

/* compiled from: ProtobufValueEncoderContext.java */
/* loaded from: classes2.dex */
public final class h implements jf.f {

    /* renamed from: a, reason: collision with root package name */
    public boolean f23193a = false;

    /* renamed from: b, reason: collision with root package name */
    public boolean f23194b = false;

    /* renamed from: c, reason: collision with root package name */
    public jf.b f23195c;

    /* renamed from: d, reason: collision with root package name */
    public final f f23196d;

    public h(f fVar) {
        this.f23196d = fVar;
    }

    @Override // jf.f
    @NonNull
    public final jf.f f(String str) {
        if (!this.f23193a) {
            this.f23193a = true;
            this.f23196d.f(this.f23195c, str, this.f23194b);
            return this;
        }
        throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
    }

    @Override // jf.f
    @NonNull
    public final jf.f g(boolean z10) {
        if (!this.f23193a) {
            this.f23193a = true;
            this.f23196d.h(this.f23195c, z10 ? 1 : 0, this.f23194b);
            return this;
        }
        throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
    }
}
