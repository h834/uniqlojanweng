package androidx.media3.common;

import java.util.Arrays;

/* compiled from: ThumbRating.java */
/* loaded from: classes.dex */
public final class s extends q {

    /* renamed from: e, reason: collision with root package name */
    public static final String f4202e = d2.y.G(1);

    /* renamed from: f, reason: collision with root package name */
    public static final String f4203f = d2.y.G(2);

    /* renamed from: i, reason: collision with root package name */
    public static final a2.d f4204i = new a2.d(3);

    /* renamed from: c, reason: collision with root package name */
    public final boolean f4205c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f4206d;

    public s() {
        this.f4205c = false;
        this.f4206d = false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        if (this.f4206d != sVar.f4206d || this.f4205c != sVar.f4205c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f4205c), Boolean.valueOf(this.f4206d)});
    }

    public s(boolean z10) {
        this.f4205c = true;
        this.f4206d = z10;
    }
}
