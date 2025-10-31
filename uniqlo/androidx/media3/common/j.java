package androidx.media3.common;

import java.util.Arrays;

/* compiled from: HeartRating.java */
/* loaded from: classes.dex */
public final class j extends q {

    /* renamed from: e, reason: collision with root package name */
    public static final String f4003e = d2.y.G(1);

    /* renamed from: f, reason: collision with root package name */
    public static final String f4004f = d2.y.G(2);

    /* renamed from: i, reason: collision with root package name */
    public static final a2.k f4005i = new a2.k(0);

    /* renamed from: c, reason: collision with root package name */
    public final boolean f4006c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f4007d;

    public j() {
        this.f4006c = false;
        this.f4007d = false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (this.f4007d != jVar.f4007d || this.f4006c != jVar.f4006c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f4006c), Boolean.valueOf(this.f4007d)});
    }

    public j(boolean z10) {
        this.f4006c = true;
        this.f4007d = z10;
    }
}
