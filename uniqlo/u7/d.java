package u7;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GenderTab.kt */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("_type")
    private final String f32251a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("label")
    private final String f32252b;

    /* renamed from: c, reason: collision with root package name */
    @kh.b("url")
    private final String f32253c;

    /* renamed from: d, reason: collision with root package name */
    @kh.b("target")
    private final String f32254d;

    /* renamed from: e, reason: collision with root package name */
    @kh.b("gaCategory")
    private final String f32255e;

    /* renamed from: f, reason: collision with root package name */
    @kh.b("gaLabel")
    private final String f32256f;

    public final String a() {
        return this.f32255e;
    }

    public final String b() {
        return this.f32256f;
    }

    public final String c() {
        return this.f32252b;
    }

    public final String d() {
        return this.f32254d;
    }

    public final String e() {
        return this.f32253c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (Intrinsics.a(this.f32251a, dVar.f32251a) && Intrinsics.a(this.f32252b, dVar.f32252b) && Intrinsics.a(this.f32253c, dVar.f32253c) && Intrinsics.a(this.f32254d, dVar.f32254d) && Intrinsics.a(this.f32255e, dVar.f32255e) && Intrinsics.a(this.f32256f, dVar.f32256f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        String str = this.f32251a;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f32252b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f32253c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f32254d;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.f32255e;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str6 = this.f32256f;
        if (str6 != null) {
            i10 = str6.hashCode();
        }
        return i15 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GenderTab(type=");
        sb2.append(this.f32251a);
        sb2.append(", label=");
        sb2.append(this.f32252b);
        sb2.append(", url=");
        sb2.append(this.f32253c);
        sb2.append(", target=");
        sb2.append(this.f32254d);
        sb2.append(", gaCategory=");
        sb2.append(this.f32255e);
        sb2.append(", gaLabel=");
        return androidx.activity.b.h(sb2, this.f32256f, ')');
    }
}
