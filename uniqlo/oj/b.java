package oj;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MessageTransitionBusinessModel.kt */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f25864a;

    /* renamed from: b, reason: collision with root package name */
    public final String f25865b;

    /* renamed from: c, reason: collision with root package name */
    public final String f25866c;

    public b(String str, String str2, boolean z10) {
        this.f25864a = z10;
        this.f25865b = str;
        this.f25866c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f25864a == bVar.f25864a && Intrinsics.a(this.f25865b, bVar.f25865b) && Intrinsics.a(this.f25866c, bVar.f25866c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = Boolean.hashCode(this.f25864a) * 31;
        int i10 = 0;
        String str = this.f25865b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode2 + hashCode) * 31;
        String str2 = this.f25866c;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MessageReceiveBusinessModel(sameIdWithLastMessage=");
        sb2.append(this.f25864a);
        sb2.append(", messageId=");
        sb2.append(this.f25865b);
        sb2.append(", transition=");
        return a0.a.n(sb2, this.f25866c, ")");
    }
}
