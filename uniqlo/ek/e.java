package ek;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class e extends o {

    /* renamed from: a, reason: collision with root package name */
    public final String f13048a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f13049b;

    /* renamed from: c, reason: collision with root package name */
    public final List<o> f13050c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final r f13051d;

    /* JADX WARN: Multi-variable type inference failed */
    public e(String str, boolean z10, List<? extends o> list, @NotNull r contentCardER) {
        Intrinsics.checkNotNullParameter(contentCardER, "contentCardER");
        this.f13048a = str;
        this.f13049b = z10;
        this.f13050c = list;
        this.f13051d = contentCardER;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (Intrinsics.a(this.f13048a, eVar.f13048a) && this.f13049b == eVar.f13049b && Intrinsics.a(this.f13050c, eVar.f13050c) && Intrinsics.a(this.f13051d, eVar.f13051d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10 = 0;
        String str = this.f13048a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int d5 = a0.f.d(this.f13049b, hashCode * 31, 31);
        List<o> list = this.f13050c;
        if (list != null) {
            i10 = list.hashCode();
        }
        return this.f13051d.hashCode() + ((d5 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        return "ButtonModalGroupData(type=" + this.f13048a + ", isSwipe=" + this.f13049b + ", children=" + this.f13050c + ", contentCardER=" + this.f13051d + ")";
    }
}
