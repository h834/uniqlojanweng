package ek;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class f extends o {

    /* renamed from: a, reason: collision with root package name */
    public final String f13053a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13054b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13055c;

    /* renamed from: d, reason: collision with root package name */
    public final List<o> f13056d;

    /* renamed from: e, reason: collision with root package name */
    public final String f13057e;

    /* renamed from: f, reason: collision with root package name */
    public final String f13058f;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final r f13059i;

    /* JADX WARN: Multi-variable type inference failed */
    public f(String str, String str2, String str3, List<? extends o> list, String str4, String str5, @NotNull r contentCardER) {
        Intrinsics.checkNotNullParameter(contentCardER, "contentCardER");
        this.f13053a = str;
        this.f13054b = str2;
        this.f13055c = str3;
        this.f13056d = list;
        this.f13057e = str4;
        this.f13058f = str5;
        this.f13059i = contentCardER;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (Intrinsics.a(this.f13053a, fVar.f13053a) && Intrinsics.a(this.f13054b, fVar.f13054b) && Intrinsics.a(this.f13055c, fVar.f13055c) && Intrinsics.a(this.f13056d, fVar.f13056d) && Intrinsics.a(this.f13057e, fVar.f13057e) && Intrinsics.a(this.f13058f, fVar.f13058f) && Intrinsics.a(this.f13059i, fVar.f13059i)) {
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
        int i10 = 0;
        String str = this.f13053a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f13054b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f13055c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        List<o> list = this.f13056d;
        if (list == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = list.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str4 = this.f13057e;
        if (str4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str4.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str5 = this.f13058f;
        if (str5 != null) {
            i10 = str5.hashCode();
        }
        return this.f13059i.hashCode() + ((i15 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        return "ButtonWithModalLayoutData(type=" + this.f13053a + ", buttonLabel=" + this.f13054b + ", modalTitle=" + this.f13055c + ", modalContents=" + this.f13056d + ", gaCategory=" + this.f13057e + ", gaLabel=" + this.f13058f + ", contentCardER=" + this.f13059i + ")";
    }
}
