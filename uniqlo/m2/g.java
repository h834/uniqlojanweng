package m2;

import d2.y;
import java.util.UUID;

/* compiled from: FrameworkCryptoConfig.java */
/* loaded from: classes.dex */
public final class g implements g2.b {

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f23055d;

    /* renamed from: a, reason: collision with root package name */
    public final UUID f23056a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f23057b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f23058c;

    static {
        boolean z10;
        if ("Amazon".equals(y.f11363c)) {
            String str = y.f11364d;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z10 = true;
                f23055d = z10;
            }
        }
        z10 = false;
        f23055d = z10;
    }

    public g(UUID uuid, byte[] bArr, boolean z10) {
        this.f23056a = uuid;
        this.f23057b = bArr;
        this.f23058c = z10;
    }
}
