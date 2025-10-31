package sk;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f30860a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<b> f30861b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f30862c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final m f30863d;

    public a() {
        throw null;
    }

    public a(String str, ArrayList items, h destination) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.f30860a = str;
        this.f30861b = items;
        this.f30862c = false;
        this.f30863d = destination;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f30860a, aVar.f30860a) && Intrinsics.a(this.f30861b, aVar.f30861b) && this.f30862c == aVar.f30862c && Intrinsics.a(this.f30863d, aVar.f30863d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        String str = this.f30860a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return this.f30863d.hashCode() + a0.f.d(this.f30862c, a2.p.c(this.f30861b, hashCode * 31, 31), 31);
    }

    @NotNull
    public final String toString() {
        return "AccordionData(headingText=" + this.f30860a + ", items=" + this.f30861b + ", isExpanded=" + this.f30862c + ", destination=" + this.f30863d + ")";
    }
}
