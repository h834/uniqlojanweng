package i2;

import android.util.Base64;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class d0 implements wd.r {
    @Override // wd.r
    public final Object get() {
        byte[] bArr = new byte[12];
        e0.h.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }
}
