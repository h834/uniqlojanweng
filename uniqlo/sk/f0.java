package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class f0 extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f30909a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f30910b;

    public f0(@NotNull String title, @NotNull String imageUrl) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        this.f30909a = title;
        this.f30910b = imageUrl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        if (Intrinsics.a(this.f30909a, f0Var.f30909a) && Intrinsics.a(this.f30910b, f0Var.f30910b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f30910b.hashCode() + (this.f30909a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ImageWithOverLayTextItemData(title=");
        sb2.append(this.f30909a);
        sb2.append(", imageUrl=");
        return a0.a.n(sb2, this.f30910b, ")");
    }
}
