package hl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MemberBusinessModel.kt */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f15965a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f15966b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f15967c;

    /* renamed from: d, reason: collision with root package name */
    public final String f15968d;

    public b(@NotNull String memberId, @NotNull String basketId, String str, boolean z10) {
        Intrinsics.checkNotNullParameter(memberId, "memberId");
        Intrinsics.checkNotNullParameter(basketId, "basketId");
        this.f15965a = memberId;
        this.f15966b = basketId;
        this.f15967c = z10;
        this.f15968d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (Intrinsics.a(this.f15965a, bVar.f15965a) && Intrinsics.a(this.f15966b, bVar.f15966b) && this.f15967c == bVar.f15967c && Intrinsics.a(this.f15968d, bVar.f15968d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int d5 = a0.f.d(this.f15967c, a0.a.d(this.f15966b, this.f15965a.hashCode() * 31, 31), 31);
        String str = this.f15968d;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return d5 + hashCode;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MemberBusinessModel(memberId=");
        sb2.append(this.f15965a);
        sb2.append(", basketId=");
        sb2.append(this.f15966b);
        sb2.append(", changeAccount=");
        sb2.append(this.f15967c);
        sb2.append(", mergeNotifyFlag=");
        return a0.a.n(sb2, this.f15968d, ")");
    }
}
