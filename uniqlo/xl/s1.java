package xl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductStylingBusinessModel.kt */
/* loaded from: classes2.dex */
public final class s1 implements c1 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f36075a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f36076b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final q1 f36077c;

    public s1(@NotNull String styleId, @NotNull String imageUrl, @NotNull q1 userInfo) {
        Intrinsics.checkNotNullParameter(styleId, "styleId");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        this.f36075a = styleId;
        this.f36076b = imageUrl;
        this.f36077c = userInfo;
    }

    @Override // xl.c1
    @NotNull
    public final String a() {
        return this.f36076b;
    }

    @Override // xl.c1
    @NotNull
    public final String b() {
        return this.f36075a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s1)) {
            return false;
        }
        s1 s1Var = (s1) obj;
        if (Intrinsics.a(this.f36075a, s1Var.f36075a) && Intrinsics.a(this.f36076b, s1Var.f36076b) && Intrinsics.a(this.f36077c, s1Var.f36077c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f36077c.hashCode() + a0.a.d(this.f36076b, this.f36075a.hashCode() * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "UserStyleItems(styleId=" + this.f36075a + ", imageUrl=" + this.f36076b + ", userInfo=" + this.f36077c + ")";
    }
}
