package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class h0 extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f30947a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f30948b;

    public h0(Integer num, @NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.f30947a = title;
        this.f30948b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        if (Intrinsics.a(this.f30947a, h0Var.f30947a) && Intrinsics.a(this.f30948b, h0Var.f30948b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.f30947a.hashCode() * 31;
        Integer num = this.f30948b;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        return hashCode2 + hashCode;
    }

    @NotNull
    public final String toString() {
        return "LinkListData(title=" + this.f30947a + ", icon=" + this.f30948b + ")";
    }
}
