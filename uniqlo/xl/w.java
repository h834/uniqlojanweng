package xl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f36157a;

    /* renamed from: b, reason: collision with root package name */
    public final float f36158b;

    /* renamed from: c, reason: collision with root package name */
    public final x f36159c;

    public w(@NotNull String currency, float f10, x xVar) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.f36157a = currency;
        this.f36158b = f10;
        this.f36159c = xVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        if (Intrinsics.a(this.f36157a, wVar.f36157a) && Float.compare(this.f36158b, wVar.f36158b) == 0 && Intrinsics.a(this.f36159c, wVar.f36159c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int b9 = ag.x.b(this.f36158b, this.f36157a.hashCode() * 31, 31);
        x xVar = this.f36159c;
        if (xVar == null) {
            hashCode = 0;
        } else {
            hashCode = xVar.hashCode();
        }
        return b9 + hashCode;
    }

    @NotNull
    public final String toString() {
        return "ProductAlterationPrice(currency=" + this.f36157a + ", value=" + this.f36158b + ", rebateInfo=" + this.f36159c + ")";
    }
}
