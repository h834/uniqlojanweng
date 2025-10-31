package xk;

import android.os.Parcel;
import android.os.Parcelable;
import gk.d0;
import hr.f0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItemRecommendationUseCase.kt */
/* loaded from: classes2.dex */
public interface a extends d0 {

    /* compiled from: ItemRecommendationUseCase.kt */
    /* renamed from: xk.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0518a implements Parcelable {

        @NotNull
        public static final C0519a CREATOR = new C0519a();

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f35763a;

        /* renamed from: b, reason: collision with root package name */
        public final String f35764b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final String f35765c;

        /* renamed from: d, reason: collision with root package name */
        public final String f35766d;

        /* renamed from: e, reason: collision with root package name */
        public Integer f35767e;

        /* renamed from: f, reason: collision with root package name */
        public final Boolean f35768f;

        /* renamed from: i, reason: collision with root package name */
        @NotNull
        public final String f35769i;

        /* renamed from: p, reason: collision with root package name */
        @NotNull
        public final String f35770p;

        /* renamed from: q, reason: collision with root package name */
        public final String f35771q;

        /* renamed from: r, reason: collision with root package name */
        public final Boolean f35772r;

        /* renamed from: s, reason: collision with root package name */
        public final Boolean f35773s;

        /* compiled from: ItemRecommendationUseCase.kt */
        /* renamed from: xk.a$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0519a implements Parcelable.Creator<C0518a> {
            @Override // android.os.Parcelable.Creator
            public final C0518a createFromParcel(Parcel parcel) {
                Integer num;
                Boolean bool;
                Boolean bool2;
                Boolean bool3;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String valueOf = String.valueOf(parcel.readString());
                String valueOf2 = String.valueOf(parcel.readString());
                String valueOf3 = String.valueOf(parcel.readString());
                String readString = parcel.readString();
                Object readValue = parcel.readValue(Integer.TYPE.getClassLoader());
                if (readValue instanceof Integer) {
                    num = (Integer) readValue;
                } else {
                    num = null;
                }
                Class cls = Boolean.TYPE;
                Object readValue2 = parcel.readValue(cls.getClassLoader());
                if (readValue2 instanceof Boolean) {
                    bool = (Boolean) readValue2;
                } else {
                    bool = null;
                }
                String valueOf4 = String.valueOf(parcel.readString());
                String valueOf5 = String.valueOf(parcel.readString());
                String valueOf6 = String.valueOf(parcel.readString());
                Object readValue3 = parcel.readValue(cls.getClassLoader());
                if (readValue3 instanceof Boolean) {
                    bool2 = (Boolean) readValue3;
                } else {
                    bool2 = null;
                }
                Object readValue4 = parcel.readValue(cls.getClassLoader());
                if (readValue4 instanceof Boolean) {
                    bool3 = (Boolean) readValue4;
                } else {
                    bool3 = null;
                }
                return new C0518a(bool, bool2, bool3, num, valueOf, valueOf2, valueOf3, readString, valueOf4, valueOf5, valueOf6);
            }

            @Override // android.os.Parcelable.Creator
            public final C0518a[] newArray(int i10) {
                return new C0518a[i10];
            }
        }

        public C0518a(Boolean bool, Boolean bool2, Boolean bool3, Integer num, @NotNull String str, String str2, @NotNull String str3, String str4, @NotNull String str5, @NotNull String str6, String str7) {
            a0.a.t(str, "screen", str3, "scheme", str5, "screenType", str6, "gender");
            this.f35763a = str;
            this.f35764b = str2;
            this.f35765c = str3;
            this.f35766d = str4;
            this.f35767e = num;
            this.f35768f = bool;
            this.f35769i = str5;
            this.f35770p = str6;
            this.f35771q = str7;
            this.f35772r = bool2;
            this.f35773s = bool3;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0518a)) {
                return false;
            }
            C0518a c0518a = (C0518a) obj;
            if (Intrinsics.a(this.f35763a, c0518a.f35763a) && Intrinsics.a(this.f35764b, c0518a.f35764b) && Intrinsics.a(this.f35765c, c0518a.f35765c) && Intrinsics.a(this.f35766d, c0518a.f35766d) && Intrinsics.a(this.f35767e, c0518a.f35767e) && Intrinsics.a(this.f35768f, c0518a.f35768f) && Intrinsics.a(this.f35769i, c0518a.f35769i) && Intrinsics.a(this.f35770p, c0518a.f35770p) && Intrinsics.a(this.f35771q, c0518a.f35771q) && Intrinsics.a(this.f35772r, c0518a.f35772r) && Intrinsics.a(this.f35773s, c0518a.f35773s)) {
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
            int hashCode7 = this.f35763a.hashCode() * 31;
            int i10 = 0;
            String str = this.f35764b;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int d5 = a0.a.d(this.f35765c, (hashCode7 + hashCode) * 31, 31);
            String str2 = this.f35766d;
            if (str2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str2.hashCode();
            }
            int i11 = (d5 + hashCode2) * 31;
            Integer num = this.f35767e;
            if (num == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = num.hashCode();
            }
            int i12 = (i11 + hashCode3) * 31;
            Boolean bool = this.f35768f;
            if (bool == null) {
                hashCode4 = 0;
            } else {
                hashCode4 = bool.hashCode();
            }
            int d10 = a0.a.d(this.f35770p, a0.a.d(this.f35769i, (i12 + hashCode4) * 31, 31), 31);
            String str3 = this.f35771q;
            if (str3 == null) {
                hashCode5 = 0;
            } else {
                hashCode5 = str3.hashCode();
            }
            int i13 = (d10 + hashCode5) * 31;
            Boolean bool2 = this.f35772r;
            if (bool2 == null) {
                hashCode6 = 0;
            } else {
                hashCode6 = bool2.hashCode();
            }
            int i14 = (i13 + hashCode6) * 31;
            Boolean bool3 = this.f35773s;
            if (bool3 != null) {
                i10 = bool3.hashCode();
            }
            return i14 + i10;
        }

        @NotNull
        public final String toString() {
            return "RecommendationRequest(screen=" + this.f35763a + ", eventId=" + this.f35764b + ", scheme=" + this.f35765c + ", itemIds=" + this.f35766d + ", limit=" + this.f35767e + ", isDiscountFilter=" + this.f35768f + ", screenType=" + this.f35769i + ", gender=" + this.f35770p + ", cmsHeader=" + this.f35771q + ", isNewFilter=" + this.f35772r + ", isLimitedOffer=" + this.f35773s + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int i10) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.f35763a);
            dest.writeString(this.f35764b);
            dest.writeString(this.f35765c);
            dest.writeString(this.f35766d);
            dest.writeValue(this.f35767e);
            dest.writeValue(this.f35768f);
            dest.writeString(this.f35769i);
            dest.writeString(this.f35770p);
            dest.writeValue(this.f35771q);
            dest.writeValue(this.f35772r);
        }
    }

    @NotNull
    f0 D(String str);

    void k1(@NotNull C0518a c0518a);
}
