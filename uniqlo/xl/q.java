package xl;

import com.fastretailing.data.product.entity.LimitedPurchaseDescriptionKind;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final int f36040a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public String f36041b;

    /* renamed from: c, reason: collision with root package name */
    public final LimitedPurchaseDescriptionKind f36042c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final List<String> f36043d;

    public q(int i10, @NotNull String description, LimitedPurchaseDescriptionKind limitedPurchaseDescriptionKind, @NotNull List<String> descriptionArgs) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(descriptionArgs, "descriptionArgs");
        this.f36040a = i10;
        this.f36041b = description;
        this.f36042c = limitedPurchaseDescriptionKind;
        this.f36043d = descriptionArgs;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (this.f36040a == qVar.f36040a && Intrinsics.a(this.f36041b, qVar.f36041b) && this.f36042c == qVar.f36042c && Intrinsics.a(this.f36043d, qVar.f36043d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int d5 = a0.a.d(this.f36041b, Integer.hashCode(this.f36040a) * 31, 31);
        LimitedPurchaseDescriptionKind limitedPurchaseDescriptionKind = this.f36042c;
        if (limitedPurchaseDescriptionKind == null) {
            hashCode = 0;
        } else {
            hashCode = limitedPurchaseDescriptionKind.hashCode();
        }
        return this.f36043d.hashCode() + ((d5 + hashCode) * 31);
    }

    @NotNull
    public final String toString() {
        return "LimitedPurchase(quantity=" + this.f36040a + ", description=" + this.f36041b + ", descriptionKind=" + this.f36042c + ", descriptionArgs=" + this.f36043d + ")";
    }
}
