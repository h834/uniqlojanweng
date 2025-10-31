package oj;

import a2.p;
import ag.x;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FcmPayloadModel.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("message")
    private final String f25853a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("sound")
    private final String f25854b;

    /* renamed from: c, reason: collision with root package name */
    @kh.b("m")
    private final String f25855c;

    /* renamed from: d, reason: collision with root package name */
    @kh.b("a")
    private final String f25856d;

    /* renamed from: e, reason: collision with root package name */
    @kh.b("push_id")
    private final String f25857e;

    /* renamed from: f, reason: collision with root package name */
    @kh.b("transition")
    private final String f25858f;

    /* renamed from: g, reason: collision with root package name */
    @kh.b("url")
    private final String f25859g;

    @kh.b("delivery_id_type")
    private final String h;

    /* renamed from: i, reason: collision with root package name */
    @kh.b("template_name")
    private final String f25860i;

    /* renamed from: j, reason: collision with root package name */
    @kh.b("title")
    private final String f25861j;

    /* renamed from: k, reason: collision with root package name */
    @kh.b("body")
    private final String f25862k;

    /* renamed from: l, reason: collision with root package name */
    @kh.b("image_url")
    private final String f25863l;

    public final String a() {
        return this.f25862k;
    }

    public final String b() {
        return this.f25857e;
    }

    public final String c() {
        return this.h;
    }

    public final String d() {
        return this.f25863l;
    }

    public final String e() {
        return this.f25853a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f25853a, aVar.f25853a) && Intrinsics.a(this.f25854b, aVar.f25854b) && Intrinsics.a(this.f25855c, aVar.f25855c) && Intrinsics.a(this.f25856d, aVar.f25856d) && Intrinsics.a(this.f25857e, aVar.f25857e) && Intrinsics.a(this.f25858f, aVar.f25858f) && Intrinsics.a(this.f25859g, aVar.f25859g) && Intrinsics.a(this.h, aVar.h) && Intrinsics.a(this.f25860i, aVar.f25860i) && Intrinsics.a(this.f25861j, aVar.f25861j) && Intrinsics.a(this.f25862k, aVar.f25862k) && Intrinsics.a(this.f25863l, aVar.f25863l)) {
            return true;
        }
        return false;
    }

    public final String f() {
        return this.f25855c;
    }

    public final String g() {
        return this.f25860i;
    }

    public final String h() {
        return this.f25861j;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int hashCode10;
        int hashCode11;
        String str = this.f25853a;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f25854b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f25855c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f25856d;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.f25857e;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str6 = this.f25858f;
        if (str6 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str6.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str7 = this.f25859g;
        if (str7 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str7.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str8 = this.h;
        if (str8 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str8.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        String str9 = this.f25860i;
        if (str9 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str9.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        String str10 = this.f25861j;
        if (str10 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str10.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        String str11 = this.f25862k;
        if (str11 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str11.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        String str12 = this.f25863l;
        if (str12 != null) {
            i10 = str12.hashCode();
        }
        return i21 + i10;
    }

    public final String i() {
        return this.f25859g;
    }

    @NotNull
    public final String toString() {
        String str = this.f25853a;
        String str2 = this.f25854b;
        String str3 = this.f25855c;
        String str4 = this.f25856d;
        String str5 = this.f25857e;
        String str6 = this.f25858f;
        String str7 = this.f25859g;
        String str8 = this.h;
        String str9 = this.f25860i;
        String str10 = this.f25861j;
        String str11 = this.f25862k;
        String str12 = this.f25863l;
        StringBuilder n10 = p.n("FcmPayloadModel(message=", str, ", sound=", str2, ", messageId=");
        x.m(n10, str3, ", memberId=", str4, ", deliveryId=");
        x.m(n10, str5, ", existTransition=", str6, ", transitionUrl=");
        x.m(n10, str7, ", deliveryIdType=", str8, ", templateName=");
        x.m(n10, str9, ", title=", str10, ", body=");
        n10.append(str11);
        n10.append(", imageUrl=");
        n10.append(str12);
        n10.append(")");
        return n10.toString();
    }
}
