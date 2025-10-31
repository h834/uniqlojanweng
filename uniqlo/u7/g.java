package u7;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LogoImage.kt */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("_type")
    private final String f32287a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("src")
    private final String f32288b;

    /* renamed from: c, reason: collision with root package name */
    @kh.b("alt")
    private final String f32289c;

    /* renamed from: d, reason: collision with root package name */
    @kh.b("width")
    private final Integer f32290d;

    /* renamed from: e, reason: collision with root package name */
    @kh.b("height")
    private final Integer f32291e;

    public final String a() {
        return this.f32289c;
    }

    public final String b() {
        return this.f32288b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (Intrinsics.a(this.f32287a, gVar.f32287a) && Intrinsics.a(this.f32288b, gVar.f32288b) && Intrinsics.a(this.f32289c, gVar.f32289c) && Intrinsics.a(this.f32290d, gVar.f32290d) && Intrinsics.a(this.f32291e, gVar.f32291e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        String str = this.f32287a;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f32288b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f32289c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Integer num = this.f32290d;
        if (num == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = num.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        Integer num2 = this.f32291e;
        if (num2 != null) {
            i10 = num2.hashCode();
        }
        return i14 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LogoImage(type=");
        sb2.append(this.f32287a);
        sb2.append(", src=");
        sb2.append(this.f32288b);
        sb2.append(", alt=");
        sb2.append(this.f32289c);
        sb2.append(", width=");
        sb2.append(this.f32290d);
        sb2.append(", height=");
        return a0.a.m(sb2, this.f32291e, ')');
    }
}
