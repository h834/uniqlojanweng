package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a2 extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f30878a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f30879b;

    public a2(Integer num, @NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.f30878a = text;
        this.f30879b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a2)) {
            return false;
        }
        a2 a2Var = (a2) obj;
        if (Intrinsics.a(this.f30878a, a2Var.f30878a) && Intrinsics.a(this.f30879b, a2Var.f30879b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.f30878a.hashCode() * 31;
        Integer num = this.f30879b;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        return hashCode2 + hashCode;
    }

    @NotNull
    public final String toString() {
        return "SubTitleData(text=" + this.f30878a + ", color=" + this.f30879b + ")";
    }
}
