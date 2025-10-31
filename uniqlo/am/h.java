package am;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListBusinessModel.kt */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f1267a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<c> f1268b;

    public h(String str, @NotNull ArrayList items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.f1267a = str;
        this.f1268b = items;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (Intrinsics.a(this.f1267a, hVar.f1267a) && Intrinsics.a(this.f1268b, hVar.f1268b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        String str = this.f1267a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return this.f1268b.hashCode() + (hashCode * 31);
    }

    @NotNull
    public final String toString() {
        return "QueryRelaxationItemData(query=" + this.f1267a + ", items=" + this.f1268b + ")";
    }
}
