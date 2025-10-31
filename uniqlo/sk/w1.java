package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class w1 extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final h2 f31120a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f31121b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f31122c;

    /* renamed from: d, reason: collision with root package name */
    public final Float f31123d;

    /* renamed from: e, reason: collision with root package name */
    public final String f31124e;

    public w1(h2 videoImageData, String title, String description) {
        Intrinsics.checkNotNullParameter(videoImageData, "videoImageData");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        this.f31120a = videoImageData;
        this.f31121b = title;
        this.f31122c = description;
        this.f31123d = null;
        this.f31124e = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w1)) {
            return false;
        }
        w1 w1Var = (w1) obj;
        if (Intrinsics.a(this.f31120a, w1Var.f31120a) && Intrinsics.a(this.f31121b, w1Var.f31121b) && Intrinsics.a(this.f31122c, w1Var.f31122c) && Intrinsics.a(this.f31123d, w1Var.f31123d) && Intrinsics.a(this.f31124e, w1Var.f31124e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int d5 = a0.a.d(this.f31122c, a0.a.d(this.f31121b, this.f31120a.hashCode() * 31, 31), 31);
        int i10 = 0;
        Float f10 = this.f31123d;
        if (f10 == null) {
            hashCode = 0;
        } else {
            hashCode = f10.hashCode();
        }
        int i11 = (d5 + hashCode) * 31;
        String str = this.f31124e;
        if (str != null) {
            i10 = str.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SingleMediaData(videoImageData=");
        sb2.append(this.f31120a);
        sb2.append(", title=");
        sb2.append(this.f31121b);
        sb2.append(", description=");
        sb2.append(this.f31122c);
        sb2.append(", price=");
        sb2.append(this.f31123d);
        sb2.append(", currency=");
        return a0.a.n(sb2, this.f31124e, ")");
    }
}
