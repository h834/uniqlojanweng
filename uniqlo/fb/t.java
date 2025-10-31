package fb;

import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class t extends s {

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f13708c;

    public t(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f13708c = bArr;
    }

    @Override // fb.s
    public final byte[] c() {
        return this.f13708c;
    }
}
