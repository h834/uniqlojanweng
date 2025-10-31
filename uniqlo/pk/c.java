package pk;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FavoriteSelectionItem.kt */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f27550a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<p> f27551b;

    /* renamed from: c, reason: collision with root package name */
    public final String f27552c;

    public c(@NotNull a color, @NotNull ArrayList sizeList, String str) {
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(sizeList, "sizeList");
        this.f27550a = color;
        this.f27551b = sizeList;
        this.f27552c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (Intrinsics.a(this.f27550a, cVar.f27550a) && Intrinsics.a(this.f27551b, cVar.f27551b) && Intrinsics.a(this.f27552c, cVar.f27552c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int c10 = a2.p.c(this.f27551b, this.f27550a.hashCode() * 31, 31);
        String str = this.f27552c;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return c10 + hashCode;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FavoriteSelectionItem(color=");
        sb2.append(this.f27550a);
        sb2.append(", sizeList=");
        sb2.append(this.f27551b);
        sb2.append(", imageUrl=");
        return a0.a.n(sb2, this.f27552c, ")");
    }
}
