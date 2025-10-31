package xl;

import com.fastretailing.data.product.entity.UserInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductStylingBusinessModel.kt */
/* loaded from: classes2.dex */
public final class r1 implements c1 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f36066a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f36067b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final UserInfo f36068c;

    public r1(@NotNull String styleId, @NotNull String imageUrl, @NotNull UserInfo userInfo) {
        Intrinsics.checkNotNullParameter(styleId, "styleId");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        this.f36066a = styleId;
        this.f36067b = imageUrl;
        this.f36068c = userInfo;
    }

    @Override // xl.c1
    @NotNull
    public final String a() {
        return this.f36067b;
    }

    @Override // xl.c1
    @NotNull
    public final String b() {
        return this.f36066a;
    }

    @NotNull
    public final String c(boolean z10) {
        String str;
        UserInfo userInfo = this.f36068c;
        if (z10) {
            if (userInfo.getHeight() == 0) {
                return "-'-\"";
            }
            int height = userInfo.getHeight() / 12;
            String str2 = "";
            if (height == 0) {
                str = "";
            } else {
                str = height + "'";
            }
            int height2 = userInfo.getHeight() % 12;
            if (height2 != 0) {
                str2 = height2 + "\"";
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append((Object) str);
            sb2.append((Object) str2);
            return sb2.toString();
        }
        if (userInfo.getHeight() == 0) {
            return "-";
        }
        return String.valueOf(userInfo.getHeight());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r1)) {
            return false;
        }
        r1 r1Var = (r1) obj;
        if (Intrinsics.a(this.f36066a, r1Var.f36066a) && Intrinsics.a(this.f36067b, r1Var.f36067b) && Intrinsics.a(this.f36068c, r1Var.f36068c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f36068c.hashCode() + a0.a.d(this.f36067b, this.f36066a.hashCode() * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "UserStyleItem(styleId=" + this.f36066a + ", imageUrl=" + this.f36067b + ", userInfo=" + this.f36068c + ")";
    }
}
