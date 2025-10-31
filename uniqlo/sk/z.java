package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class z extends b1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f31141a;

    /* renamed from: b, reason: collision with root package name */
    public final String f31142b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f31143c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f31144d;

    public z(String str, String str2, Integer num, Integer num2) {
        this.f31141a = str;
        this.f31142b = str2;
        this.f31143c = num;
        this.f31144d = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        if (Intrinsics.a(this.f31141a, zVar.f31141a) && Intrinsics.a(this.f31142b, zVar.f31142b) && Intrinsics.a(this.f31143c, zVar.f31143c) && Intrinsics.a(this.f31144d, zVar.f31144d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int i10 = 0;
        String str = this.f31141a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f31142b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Integer num = this.f31143c;
        if (num == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = num.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Integer num2 = this.f31144d;
        if (num2 != null) {
            i10 = num2.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public final String toString() {
        return "ImageER(imageUrl=" + this.f31141a + ", altText=" + this.f31142b + ", width=" + this.f31143c + ", height=" + this.f31144d + ")";
    }
}
