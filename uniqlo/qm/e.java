package qm;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreAreaItemBusinessModel.kt */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final int f28560a;

    /* renamed from: b, reason: collision with root package name */
    public final String f28561b;

    public e(int i10, String str) {
        this.f28560a = i10;
        this.f28561b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f28560a == eVar.f28560a && Intrinsics.a(this.f28561b, eVar.f28561b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = Integer.hashCode(this.f28560a) * 31;
        String str = this.f28561b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return hashCode2 + hashCode;
    }

    @NotNull
    public final String toString() {
        return "StoreAreaItemBusinessModel(areaCode=" + this.f28560a + ", areaName=" + this.f28561b + ")";
    }
}
