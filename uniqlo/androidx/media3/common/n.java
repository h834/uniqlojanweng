package androidx.media3.common;

import java.util.Arrays;

/* compiled from: PercentageRating.java */
/* loaded from: classes.dex */
public final class n extends q {

    /* renamed from: d, reason: collision with root package name */
    public static final String f4176d = d2.y.G(1);

    /* renamed from: e, reason: collision with root package name */
    public static final a2.b f4177e = new a2.b(3);

    /* renamed from: c, reason: collision with root package name */
    public final float f4178c;

    public n() {
        this.f4178c = -1.0f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        if (this.f4178c != ((n) obj).f4178c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f4178c)});
    }

    public n(float f10) {
        ac.g.b("percent must be in the range of [0, 100]", f10 >= 0.0f && f10 <= 100.0f);
        this.f4178c = f10;
    }
}
