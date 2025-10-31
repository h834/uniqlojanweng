package ol;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OnboardingSelectedData.kt */
/* loaded from: classes2.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<String> f26666a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<String, List<String>> f26667b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<String> f26668c;

    public n(@NotNull ArrayList category, @NotNull ArrayList gender, @NotNull LinkedHashMap fashionTaste) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(fashionTaste, "fashionTaste");
        Intrinsics.checkNotNullParameter(gender, "gender");
        this.f26666a = category;
        this.f26667b = fashionTaste;
        this.f26668c = gender;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (Intrinsics.a(this.f26666a, nVar.f26666a) && Intrinsics.a(this.f26667b, nVar.f26667b) && Intrinsics.a(this.f26668c, nVar.f26668c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f26668c.hashCode() + ((this.f26667b.hashCode() + (this.f26666a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OnboardingSelectedData(category=");
        sb2.append(this.f26666a);
        sb2.append(", fashionTaste=");
        sb2.append(this.f26667b);
        sb2.append(", gender=");
        return androidx.activity.b.i(sb2, this.f26668c, ")");
    }
}
