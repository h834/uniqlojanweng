package u7;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FloatingTickers.kt */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("_type")
    private final String f32244a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("enableClose")
    private final Boolean f32245b;

    /* renamed from: c, reason: collision with root package name */
    @kh.b("message")
    private final String f32246c;

    /* renamed from: d, reason: collision with root package name */
    @kh.b("linkUrl")
    private final String f32247d;

    /* renamed from: e, reason: collision with root package name */
    @kh.b("linkTarget")
    private final String f32248e;

    /* renamed from: f, reason: collision with root package name */
    @kh.b("gaCategory")
    private final String f32249f;

    /* renamed from: g, reason: collision with root package name */
    @kh.b("gaLabel")
    private final String f32250g;

    public final Boolean a() {
        return this.f32245b;
    }

    public final String b() {
        return this.f32249f;
    }

    public final String c() {
        return this.f32250g;
    }

    public final String d() {
        return this.f32247d;
    }

    public final String e() {
        return this.f32246c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (Intrinsics.a(this.f32244a, cVar.f32244a) && Intrinsics.a(this.f32245b, cVar.f32245b) && Intrinsics.a(this.f32246c, cVar.f32246c) && Intrinsics.a(this.f32247d, cVar.f32247d) && Intrinsics.a(this.f32248e, cVar.f32248e) && Intrinsics.a(this.f32249f, cVar.f32249f) && Intrinsics.a(this.f32250g, cVar.f32250g)) {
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
        int hashCode6;
        String str = this.f32244a;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        Boolean bool = this.f32245b;
        if (bool == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = bool.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.f32246c;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str3 = this.f32247d;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str4 = this.f32248e;
        if (str4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str4.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str5 = this.f32249f;
        if (str5 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str5.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str6 = this.f32250g;
        if (str6 != null) {
            i10 = str6.hashCode();
        }
        return i16 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FloatingTickers(type=");
        sb2.append(this.f32244a);
        sb2.append(", enableClose=");
        sb2.append(this.f32245b);
        sb2.append(", message=");
        sb2.append(this.f32246c);
        sb2.append(", linkUrl=");
        sb2.append(this.f32247d);
        sb2.append(", linkTarget=");
        sb2.append(this.f32248e);
        sb2.append(", gaCategory=");
        sb2.append(this.f32249f);
        sb2.append(", gaLabel=");
        return androidx.activity.b.h(sb2, this.f32250g, ')');
    }
}
