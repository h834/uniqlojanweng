package androidx.media3.common;

import java.util.Arrays;

/* compiled from: StarRating.java */
/* loaded from: classes.dex */
public final class r extends q {

    /* renamed from: e, reason: collision with root package name */
    public static final String f4197e = d2.y.G(1);

    /* renamed from: f, reason: collision with root package name */
    public static final String f4198f = d2.y.G(2);

    /* renamed from: i, reason: collision with root package name */
    public static final a2.c f4199i = new a2.c(4);

    /* renamed from: c, reason: collision with root package name */
    public final int f4200c;

    /* renamed from: d, reason: collision with root package name */
    public final float f4201d;

    public r(int i10) {
        ac.g.b("maxStars must be a positive integer", i10 > 0);
        this.f4200c = i10;
        this.f4201d = -1.0f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (this.f4200c != rVar.f4200c || this.f4201d != rVar.f4201d) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4200c), Float.valueOf(this.f4201d)});
    }

    public r(int i10, float f10) {
        ac.g.b("maxStars must be a positive integer", i10 > 0);
        ac.g.b("starRating is out of range [0, maxStars]", f10 >= 0.0f && f10 <= ((float) i10));
        this.f4200c = i10;
        this.f4201d = f10;
    }
}
