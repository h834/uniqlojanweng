package ek;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERDestinationBusinessModel.kt */
/* loaded from: classes2.dex */
public abstract class t implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f13204a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13205b;

    /* compiled from: CmsERDestinationBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a implements Serializable {

        /* renamed from: a, reason: collision with root package name */
        public final String f13206a;

        /* renamed from: b, reason: collision with root package name */
        public final String f13207b;

        /* renamed from: c, reason: collision with root package name */
        public final String f13208c;

        /* renamed from: d, reason: collision with root package name */
        public final String f13209d;

        /* renamed from: e, reason: collision with root package name */
        public final List<Object> f13210e;

        /* renamed from: f, reason: collision with root package name */
        public final String f13211f;

        /* renamed from: i, reason: collision with root package name */
        public final String f13212i;

        /* renamed from: p, reason: collision with root package name */
        public final String f13213p;

        /* renamed from: q, reason: collision with root package name */
        public final String f13214q;

        public a() {
            this(null, null, null, null, 511);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.a(this.f13206a, aVar.f13206a) && Intrinsics.a(this.f13207b, aVar.f13207b) && Intrinsics.a(this.f13208c, aVar.f13208c) && Intrinsics.a(this.f13209d, aVar.f13209d) && Intrinsics.a(this.f13210e, aVar.f13210e) && Intrinsics.a(this.f13211f, aVar.f13211f) && Intrinsics.a(this.f13212i, aVar.f13212i) && Intrinsics.a(this.f13213p, aVar.f13213p) && Intrinsics.a(this.f13214q, aVar.f13214q)) {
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
            int i10 = 0;
            String str = this.f13206a;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            String str2 = this.f13207b;
            if (str2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str2.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            String str3 = this.f13208c;
            if (str3 == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = str3.hashCode();
            }
            int i13 = (i12 + hashCode3) * 31;
            String str4 = this.f13209d;
            if (str4 == null) {
                hashCode4 = 0;
            } else {
                hashCode4 = str4.hashCode();
            }
            int i14 = (i13 + hashCode4) * 31;
            List<Object> list = this.f13210e;
            if (list == null) {
                hashCode5 = 0;
            } else {
                hashCode5 = list.hashCode();
            }
            int i15 = (i14 + hashCode5) * 31;
            String str5 = this.f13211f;
            if (str5 == null) {
                hashCode6 = 0;
            } else {
                hashCode6 = str5.hashCode();
            }
            int i16 = (i15 + hashCode6) * 31;
            String str6 = this.f13212i;
            if (str6 == null) {
                hashCode7 = 0;
            } else {
                hashCode7 = str6.hashCode();
            }
            int i17 = (i16 + hashCode7) * 31;
            String str7 = this.f13213p;
            if (str7 == null) {
                hashCode8 = 0;
            } else {
                hashCode8 = str7.hashCode();
            }
            int i18 = (i17 + hashCode8) * 31;
            String str8 = this.f13214q;
            if (str8 != null) {
                i10 = str8.hashCode();
            }
            return i18 + i10;
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Property(headerTitle=");
            sb2.append(this.f13206a);
            sb2.append(", headerImageUrl=");
            sb2.append(this.f13207b);
            sb2.append(", headerDescription=");
            sb2.append(this.f13208c);
            sb2.append(", targetKey=");
            sb2.append(this.f13209d);
            sb2.append(", productIds=");
            sb2.append(this.f13210e);
            sb2.append(", url=");
            sb2.append(this.f13211f);
            sb2.append(", productId=");
            sb2.append(this.f13212i);
            sb2.append(", eventCategory=");
            sb2.append(this.f13213p);
            sb2.append(", eventLabel=");
            return a0.a.n(sb2, this.f13214q, ")");
        }

        public a(String str, String str2, String str3, String str4, int i10) {
            str = (i10 & 1) != 0 ? null : str;
            str2 = (i10 & 32) != 0 ? null : str2;
            str3 = (i10 & 128) != 0 ? null : str3;
            str4 = (i10 & 256) != 0 ? null : str4;
            this.f13206a = str;
            this.f13207b = null;
            this.f13208c = null;
            this.f13209d = null;
            this.f13210e = null;
            this.f13211f = str2;
            this.f13212i = null;
            this.f13213p = str3;
            this.f13214q = str4;
        }
    }

    public t(a aVar) {
        String str;
        String str2;
        String str3 = "blank";
        this.f13204a = (aVar == null || (str2 = aVar.f13213p) == null) ? "blank" : str2;
        if (aVar != null && (str = aVar.f13214q) != null) {
            str3 = str;
        }
        this.f13205b = str3;
    }
}
