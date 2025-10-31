package hm;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewBusinessModel.kt */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final int f16000a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final gm.a f16001b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f16002c;

    public e(int i10, @NotNull gm.a feedbackType, boolean z10) {
        Intrinsics.checkNotNullParameter(feedbackType, "feedbackType");
        this.f16000a = i10;
        this.f16001b = feedbackType;
        this.f16002c = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f16000a == eVar.f16000a && this.f16001b == eVar.f16001b && this.f16002c == eVar.f16002c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f16002c) + ((this.f16001b.hashCode() + (Integer.hashCode(this.f16000a) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ReviewFeedbackLoadingItem(id=");
        sb2.append(this.f16000a);
        sb2.append(", feedbackType=");
        sb2.append(this.f16001b);
        sb2.append(", loading=");
        return a0.f.m(sb2, this.f16002c, ")");
    }
}
