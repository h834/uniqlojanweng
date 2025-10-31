package yk;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.datastore.preferences.protobuf.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsRecommendationCertonaBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a extends f implements Parcelable {

    @NotNull
    public static final C0536a CREATOR = new C0536a();

    /* renamed from: b, reason: collision with root package name */
    public final String f37592b;

    /* renamed from: c, reason: collision with root package name */
    public final String f37593c;

    /* renamed from: d, reason: collision with root package name */
    public final String f37594d;

    /* renamed from: e, reason: collision with root package name */
    public final String f37595e;

    /* renamed from: f, reason: collision with root package name */
    public final String f37596f;

    /* renamed from: i, reason: collision with root package name */
    public final String f37597i;

    /* renamed from: p, reason: collision with root package name */
    public final String f37598p;

    /* renamed from: q, reason: collision with root package name */
    public final String f37599q;

    /* renamed from: r, reason: collision with root package name */
    public final Boolean f37600r;

    /* renamed from: s, reason: collision with root package name */
    public final String f37601s;

    /* renamed from: t, reason: collision with root package name */
    public final String f37602t;
    public final Boolean u;

    /* renamed from: v, reason: collision with root package name */
    public final Boolean f37603v;

    /* compiled from: CmsRecommendationCertonaBusinessModel.kt */
    /* renamed from: yk.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0536a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public final a createFromParcel(Parcel parcel) {
            Boolean bool;
            Boolean bool2;
            Boolean bool3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            String readString7 = parcel.readString();
            String readString8 = parcel.readString();
            Class cls = Boolean.TYPE;
            Object readValue = parcel.readValue(cls.getClassLoader());
            if (readValue instanceof Boolean) {
                bool = (Boolean) readValue;
            } else {
                bool = null;
            }
            String readString9 = parcel.readString();
            String readString10 = parcel.readString();
            Object readValue2 = parcel.readValue(cls.getClassLoader());
            if (readValue2 instanceof Boolean) {
                bool2 = (Boolean) readValue2;
            } else {
                bool2 = null;
            }
            Object readValue3 = parcel.readValue(cls.getClassLoader());
            if (readValue3 instanceof Boolean) {
                bool3 = (Boolean) readValue3;
            } else {
                bool3 = null;
            }
            return new a(readString, readString2, readString3, readString4, readString5, readString6, readString7, readString8, bool, readString9, readString10, bool2, bool3);
        }

        @Override // android.os.Parcelable.Creator
        public final a[] newArray(int i10) {
            return new a[i10];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a() {
        this("", "", "", "", "", "", "", "", r13, "", "", r13, r13);
        Boolean bool = Boolean.FALSE;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f37592b, aVar.f37592b) && Intrinsics.a(this.f37593c, aVar.f37593c) && Intrinsics.a(this.f37594d, aVar.f37594d) && Intrinsics.a(this.f37595e, aVar.f37595e) && Intrinsics.a(this.f37596f, aVar.f37596f) && Intrinsics.a(this.f37597i, aVar.f37597i) && Intrinsics.a(this.f37598p, aVar.f37598p) && Intrinsics.a(this.f37599q, aVar.f37599q) && Intrinsics.a(this.f37600r, aVar.f37600r) && Intrinsics.a(this.f37601s, aVar.f37601s) && Intrinsics.a(this.f37602t, aVar.f37602t) && Intrinsics.a(this.u, aVar.u) && Intrinsics.a(this.f37603v, aVar.f37603v)) {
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
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int hashCode10;
        int hashCode11;
        int hashCode12;
        int i10 = 0;
        String str = this.f37592b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f37593c;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f37594d;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f37595e;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.f37596f;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str6 = this.f37597i;
        if (str6 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str6.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str7 = this.f37598p;
        if (str7 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str7.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str8 = this.f37599q;
        if (str8 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str8.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        Boolean bool = this.f37600r;
        if (bool == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = bool.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        String str9 = this.f37601s;
        if (str9 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str9.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        String str10 = this.f37602t;
        if (str10 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str10.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        Boolean bool2 = this.u;
        if (bool2 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = bool2.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        Boolean bool3 = this.f37603v;
        if (bool3 != null) {
            i10 = bool3.hashCode();
        }
        return i22 + i10;
    }

    @NotNull
    public final String toString() {
        return "CertonaRecommendedData(heading=" + this.f37592b + ", headingType=" + this.f37593c + ", pageType=" + this.f37594d + ", gender=" + this.f37595e + ", contentsType=" + this.f37596f + ", schemeForRecoPF=" + this.f37597i + ", scheme=" + this.f37598p + ", platform=" + this.f37599q + ", isDiscountFilter=" + this.f37600r + ", categoryId=" + this.f37601s + ", isArea=" + this.f37602t + ", isLimitedOfferFilter=" + this.u + ", isNewFilter=" + this.f37603v + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.f37592b);
        dest.writeString(this.f37593c);
        dest.writeString(this.f37594d);
        dest.writeString(this.f37595e);
        dest.writeString(this.f37596f);
        dest.writeString(this.f37597i);
        dest.writeString(this.f37598p);
        dest.writeString(this.f37599q);
        dest.writeValue(this.f37600r);
        dest.writeString(this.f37601s);
        dest.writeString(this.f37602t);
        dest.writeValue(this.u);
        dest.writeValue(this.f37603v);
    }

    public a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool, String str9, String str10, Boolean bool2, Boolean bool3) {
        super(0);
        this.f37592b = str;
        this.f37593c = str2;
        this.f37594d = str3;
        this.f37595e = str4;
        this.f37596f = str5;
        this.f37597i = str6;
        this.f37598p = str7;
        this.f37599q = str8;
        this.f37600r = bool;
        this.f37601s = str9;
        this.f37602t = str10;
        this.u = bool2;
        this.f37603v = bool3;
    }
}
