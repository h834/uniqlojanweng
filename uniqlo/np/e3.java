package np;

import java.util.logging.Logger;

/* compiled from: TransportFrameUtil.java */
/* loaded from: classes2.dex */
public final class e3 {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f24788a = Logger.getLogger(e3.class.getName());

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f24789b = "-bin".getBytes(wd.d.f34168a);

    public static boolean a(byte[] bArr, byte[] bArr2) {
        int length = bArr.length - bArr2.length;
        if (length < 0) {
            return false;
        }
        for (int i10 = length; i10 < bArr.length; i10++) {
            if (bArr[i10] != bArr2[i10 - length]) {
                return false;
            }
        }
        return true;
    }
}
