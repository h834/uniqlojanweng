package sk;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public abstract class m implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public String f31004a;

    /* renamed from: b, reason: collision with root package name */
    public final String f31005b;

    /* compiled from: HomeBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a implements Serializable {

        /* renamed from: a, reason: collision with root package name */
        public final String f31006a;

        /* renamed from: b, reason: collision with root package name */
        public final String f31007b;

        /* renamed from: c, reason: collision with root package name */
        public final String f31008c;

        /* renamed from: d, reason: collision with root package name */
        public final String f31009d;

        /* renamed from: e, reason: collision with root package name */
        public final List<q1> f31010e;

        /* renamed from: f, reason: collision with root package name */
        public final String f31011f;

        /* renamed from: i, reason: collision with root package name */
        public final String f31012i;

        /* renamed from: p, reason: collision with root package name */
        public final String f31013p;

        /* renamed from: q, reason: collision with root package name */
        public final String f31014q;

        public a() {
            this(null, null, null, null, null, null, 511);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.a(this.f31006a, aVar.f31006a) && Intrinsics.a(this.f31007b, aVar.f31007b) && Intrinsics.a(this.f31008c, aVar.f31008c) && Intrinsics.a(this.f31009d, aVar.f31009d) && Intrinsics.a(this.f31010e, aVar.f31010e) && Intrinsics.a(this.f31011f, aVar.f31011f) && Intrinsics.a(this.f31012i, aVar.f31012i) && Intrinsics.a(this.f31013p, aVar.f31013p) && Intrinsics.a(this.f31014q, aVar.f31014q)) {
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
            String str = this.f31006a;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            String str2 = this.f31007b;
            if (str2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str2.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            String str3 = this.f31008c;
            if (str3 == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = str3.hashCode();
            }
            int i13 = (i12 + hashCode3) * 31;
            String str4 = this.f31009d;
            if (str4 == null) {
                hashCode4 = 0;
            } else {
                hashCode4 = str4.hashCode();
            }
            int i14 = (i13 + hashCode4) * 31;
            List<q1> list = this.f31010e;
            if (list == null) {
                hashCode5 = 0;
            } else {
                hashCode5 = list.hashCode();
            }
            int i15 = (i14 + hashCode5) * 31;
            String str5 = this.f31011f;
            if (str5 == null) {
                hashCode6 = 0;
            } else {
                hashCode6 = str5.hashCode();
            }
            int i16 = (i15 + hashCode6) * 31;
            String str6 = this.f31012i;
            if (str6 == null) {
                hashCode7 = 0;
            } else {
                hashCode7 = str6.hashCode();
            }
            int i17 = (i16 + hashCode7) * 31;
            String str7 = this.f31013p;
            if (str7 == null) {
                hashCode8 = 0;
            } else {
                hashCode8 = str7.hashCode();
            }
            int i18 = (i17 + hashCode8) * 31;
            String str8 = this.f31014q;
            if (str8 != null) {
                i10 = str8.hashCode();
            }
            return i18 + i10;
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Property(headerTitle=");
            sb2.append(this.f31006a);
            sb2.append(", headerImageUrl=");
            sb2.append(this.f31007b);
            sb2.append(", headerDescription=");
            sb2.append(this.f31008c);
            sb2.append(", targetKey=");
            sb2.append(this.f31009d);
            sb2.append(", productIds=");
            sb2.append(this.f31010e);
            sb2.append(", url=");
            sb2.append(this.f31011f);
            sb2.append(", productId=");
            sb2.append(this.f31012i);
            sb2.append(", eventCategory=");
            sb2.append(this.f31013p);
            sb2.append(", eventLabel=");
            return a0.a.n(sb2, this.f31014q, ")");
        }

        public a(String str, String str2, String str3, String str4, List<q1> list, String str5, String str6, String str7, String str8) {
            this.f31006a = str;
            this.f31007b = str2;
            this.f31008c = str3;
            this.f31009d = str4;
            this.f31010e = list;
            this.f31011f = str5;
            this.f31012i = str6;
            this.f31013p = str7;
            this.f31014q = str8;
        }

        public /* synthetic */ a(String str, String str2, ArrayList arrayList, String str3, String str4, String str5, int i10) {
            this((i10 & 1) != 0 ? null : str, null, null, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : arrayList, (i10 & 32) != 0 ? null : str3, null, (i10 & 128) != 0 ? null : str4, (i10 & 256) != 0 ? null : str5);
        }
    }

    public m(a aVar) {
        String str;
        String str2;
        String str3 = "blank";
        this.f31004a = (aVar == null || (str2 = aVar.f31013p) == null) ? "blank" : str2;
        if (aVar != null && (str = aVar.f31014q) != null) {
            str3 = str;
        }
        this.f31005b = str3;
    }
}
