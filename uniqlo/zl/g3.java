package zl;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductTabList.kt */
/* loaded from: classes2.dex */
public final class g3 implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final String f38633a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f38634b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<a> f38635c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f38636d;

    /* compiled from: ProductTabList.kt */
    /* loaded from: classes2.dex */
    public static final class a implements Serializable {

        /* renamed from: a, reason: collision with root package name */
        public final int f38637a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f38638b;

        /* renamed from: c, reason: collision with root package name */
        public final Integer f38639c;

        /* renamed from: d, reason: collision with root package name */
        public final Integer f38640d;

        /* renamed from: e, reason: collision with root package name */
        public final Integer f38641e;

        /* renamed from: f, reason: collision with root package name */
        public final String f38642f;

        /* renamed from: i, reason: collision with root package name */
        public final String f38643i;

        /* renamed from: p, reason: collision with root package name */
        public final String f38644p;

        /* renamed from: q, reason: collision with root package name */
        public final String f38645q;

        /* renamed from: r, reason: collision with root package name */
        public final String f38646r;

        /* renamed from: s, reason: collision with root package name */
        public final String f38647s;

        /* renamed from: t, reason: collision with root package name */
        public final String f38648t;
        public final String u;

        /* renamed from: v, reason: collision with root package name */
        public final String f38649v;

        /* renamed from: w, reason: collision with root package name */
        public final String f38650w;

        public a(int i10, String tabName, Integer num, Integer num2, Integer num3, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i11) {
            Integer num4;
            Integer num5;
            Integer num6;
            String str11;
            String str12;
            String str13;
            String str14;
            String str15;
            String str16;
            String str17;
            String str18;
            String str19;
            if ((i11 & 4) != 0) {
                num4 = null;
            } else {
                num4 = num;
            }
            if ((i11 & 8) != 0) {
                num5 = null;
            } else {
                num5 = num2;
            }
            if ((i11 & 16) != 0) {
                num6 = null;
            } else {
                num6 = num3;
            }
            if ((i11 & 32) != 0) {
                str11 = null;
            } else {
                str11 = str;
            }
            if ((i11 & 64) != 0) {
                str12 = null;
            } else {
                str12 = str2;
            }
            if ((i11 & 128) != 0) {
                str13 = null;
            } else {
                str13 = str3;
            }
            if ((i11 & 256) != 0) {
                str14 = null;
            } else {
                str14 = str4;
            }
            if ((i11 & 512) != 0) {
                str15 = null;
            } else {
                str15 = str5;
            }
            if ((i11 & 1024) != 0) {
                str16 = null;
            } else {
                str16 = str6;
            }
            if ((i11 & 2048) != 0) {
                str17 = null;
            } else {
                str17 = str7;
            }
            if ((i11 & 4096) != 0) {
                str18 = null;
            } else {
                str18 = str8;
            }
            if ((i11 & 8192) != 0) {
                str19 = null;
            } else {
                str19 = str9;
            }
            String str20 = (i11 & 16384) == 0 ? str10 : null;
            Intrinsics.checkNotNullParameter(tabName, "tabName");
            this.f38637a = i10;
            this.f38638b = tabName;
            this.f38639c = num4;
            this.f38640d = num5;
            this.f38641e = num6;
            this.f38642f = str11;
            this.f38643i = str12;
            this.f38644p = str13;
            this.f38645q = str14;
            this.f38646r = str15;
            this.f38647s = str16;
            this.f38648t = str17;
            this.u = str18;
            this.f38649v = str19;
            this.f38650w = str20;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f38637a == aVar.f38637a && Intrinsics.a(this.f38638b, aVar.f38638b) && Intrinsics.a(this.f38639c, aVar.f38639c) && Intrinsics.a(this.f38640d, aVar.f38640d) && Intrinsics.a(this.f38641e, aVar.f38641e) && Intrinsics.a(this.f38642f, aVar.f38642f) && Intrinsics.a(this.f38643i, aVar.f38643i) && Intrinsics.a(this.f38644p, aVar.f38644p) && Intrinsics.a(this.f38645q, aVar.f38645q) && Intrinsics.a(this.f38646r, aVar.f38646r) && Intrinsics.a(this.f38647s, aVar.f38647s) && Intrinsics.a(this.f38648t, aVar.f38648t) && Intrinsics.a(this.u, aVar.u) && Intrinsics.a(this.f38649v, aVar.f38649v) && Intrinsics.a(this.f38650w, aVar.f38650w)) {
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
            int d5 = a0.a.d(this.f38638b, Integer.hashCode(this.f38637a) * 31, 31);
            int i10 = 0;
            Integer num = this.f38639c;
            if (num == null) {
                hashCode = 0;
            } else {
                hashCode = num.hashCode();
            }
            int i11 = (d5 + hashCode) * 31;
            Integer num2 = this.f38640d;
            if (num2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = num2.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            Integer num3 = this.f38641e;
            if (num3 == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = num3.hashCode();
            }
            int i13 = (i12 + hashCode3) * 31;
            String str = this.f38642f;
            if (str == null) {
                hashCode4 = 0;
            } else {
                hashCode4 = str.hashCode();
            }
            int i14 = (i13 + hashCode4) * 31;
            String str2 = this.f38643i;
            if (str2 == null) {
                hashCode5 = 0;
            } else {
                hashCode5 = str2.hashCode();
            }
            int i15 = (i14 + hashCode5) * 31;
            String str3 = this.f38644p;
            if (str3 == null) {
                hashCode6 = 0;
            } else {
                hashCode6 = str3.hashCode();
            }
            int i16 = (i15 + hashCode6) * 31;
            String str4 = this.f38645q;
            if (str4 == null) {
                hashCode7 = 0;
            } else {
                hashCode7 = str4.hashCode();
            }
            int i17 = (i16 + hashCode7) * 31;
            String str5 = this.f38646r;
            if (str5 == null) {
                hashCode8 = 0;
            } else {
                hashCode8 = str5.hashCode();
            }
            int i18 = (i17 + hashCode8) * 31;
            String str6 = this.f38647s;
            if (str6 == null) {
                hashCode9 = 0;
            } else {
                hashCode9 = str6.hashCode();
            }
            int i19 = (i18 + hashCode9) * 31;
            String str7 = this.f38648t;
            if (str7 == null) {
                hashCode10 = 0;
            } else {
                hashCode10 = str7.hashCode();
            }
            int i20 = (i19 + hashCode10) * 31;
            String str8 = this.u;
            if (str8 == null) {
                hashCode11 = 0;
            } else {
                hashCode11 = str8.hashCode();
            }
            int i21 = (i20 + hashCode11) * 31;
            String str9 = this.f38649v;
            if (str9 == null) {
                hashCode12 = 0;
            } else {
                hashCode12 = str9.hashCode();
            }
            int i22 = (i21 + hashCode12) * 31;
            String str10 = this.f38650w;
            if (str10 != null) {
                i10 = str10.hashCode();
            }
            return i22 + i10;
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Item(id=");
            sb2.append(this.f38637a);
            sb2.append(", tabName=");
            sb2.append(this.f38638b);
            sb2.append(", genderId=");
            sb2.append(this.f38639c);
            sb2.append(", classId=");
            sb2.append(this.f38640d);
            sb2.append(", categoryId=");
            sb2.append(this.f38641e);
            sb2.append(", targetKey=");
            sb2.append(this.f38642f);
            sb2.append(", category=");
            sb2.append(this.f38643i);
            sb2.append(", genderKey=");
            sb2.append(this.f38644p);
            sb2.append(", classKey=");
            sb2.append(this.f38645q);
            sb2.append(", categoryKey=");
            sb2.append(this.f38646r);
            sb2.append(", colorFilter=");
            sb2.append(this.f38647s);
            sb2.append(", flagFilter=");
            sb2.append(this.f38648t);
            sb2.append(", sizeFilter=");
            sb2.append(this.u);
            sb2.append(", sortFilter=");
            sb2.append(this.f38649v);
            sb2.append(", priceFilter=");
            return a0.a.n(sb2, this.f38650w, ")");
        }
    }

    public g3(String str, Integer num, @NotNull ArrayList items, Integer num2) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.f38633a = str;
        this.f38634b = num;
        this.f38635c = items;
        this.f38636d = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g3)) {
            return false;
        }
        g3 g3Var = (g3) obj;
        if (Intrinsics.a(this.f38633a, g3Var.f38633a) && Intrinsics.a(this.f38634b, g3Var.f38634b) && Intrinsics.a(this.f38635c, g3Var.f38635c) && Intrinsics.a(this.f38636d, g3Var.f38636d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int i10 = 0;
        String str = this.f38633a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        Integer num = this.f38634b;
        if (num == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num.hashCode();
        }
        int c10 = a2.p.c(this.f38635c, (i11 + hashCode2) * 31, 31);
        Integer num2 = this.f38636d;
        if (num2 != null) {
            i10 = num2.hashCode();
        }
        return c10 + i10;
    }

    @NotNull
    public final String toString() {
        return "ProductTabList(title=" + this.f38633a + ", titleRes=" + this.f38634b + ", items=" + this.f38635c + ", selectedId=" + this.f38636d + ")";
    }

    public /* synthetic */ g3(String str, ArrayList arrayList, Integer num, int i10) {
        this((i10 & 1) != 0 ? null : str, (Integer) null, arrayList, (i10 & 8) != 0 ? null : num);
    }
}
