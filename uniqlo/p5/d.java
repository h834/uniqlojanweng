package p5;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Preference.kt */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f27049a;

    /* renamed from: b, reason: collision with root package name */
    public final Long f27050b;

    public d(Long l10, @NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f27049a = key;
        this.f27050b = l10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (Intrinsics.a(this.f27049a, dVar.f27049a) && Intrinsics.a(this.f27050b, dVar.f27050b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.f27049a.hashCode() * 31;
        Long l10 = this.f27050b;
        if (l10 == null) {
            hashCode = 0;
        } else {
            hashCode = l10.hashCode();
        }
        return hashCode2 + hashCode;
    }

    @NotNull
    public final String toString() {
        return "Preference(key=" + this.f27049a + ", value=" + this.f27050b + ')';
    }
}
