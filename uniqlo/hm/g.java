package hm;

import android.content.Context;
import com.uniqlo.sg.catalogue.R;
import hm.a;
import hm.f;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import lj.o0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewBusinessModel.kt */
/* loaded from: classes2.dex */
public final class g implements Serializable {
    public final boolean A;
    public final boolean B;
    public final boolean C;

    /* renamed from: a, reason: collision with root package name */
    public final Integer f16003a;

    /* renamed from: b, reason: collision with root package name */
    public final String f16004b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f16005c;

    /* renamed from: d, reason: collision with root package name */
    public final String f16006d;

    /* renamed from: e, reason: collision with root package name */
    public final String f16007e;

    /* renamed from: f, reason: collision with root package name */
    public final String f16008f;

    /* renamed from: i, reason: collision with root package name */
    public final Integer f16009i;

    /* renamed from: p, reason: collision with root package name */
    public final String f16010p;

    /* renamed from: q, reason: collision with root package name */
    public final Long f16011q;

    /* renamed from: r, reason: collision with root package name */
    public final Integer f16012r;

    /* renamed from: s, reason: collision with root package name */
    public final Integer f16013s;

    /* renamed from: t, reason: collision with root package name */
    public final Integer f16014t;
    public final String u;

    /* renamed from: v, reason: collision with root package name */
    public final String f16015v;

    /* renamed from: w, reason: collision with root package name */
    public final String f16016w;

    /* renamed from: x, reason: collision with root package name */
    public final String f16017x;

    /* renamed from: y, reason: collision with root package name */
    public final String f16018y;

    /* renamed from: z, reason: collision with root package name */
    public final Integer f16019z;

    public g(Integer num, String str, Integer num2, String str2, String str3, String str4, Integer num3, String str5, Long l10, Integer num4, Integer num5, Integer num6, String str6, String str7, String str8, String str9, String str10, Integer num7, boolean z10, boolean z11, boolean z12) {
        this.f16003a = num;
        this.f16004b = str;
        this.f16005c = num2;
        this.f16006d = str2;
        this.f16007e = str3;
        this.f16008f = str4;
        this.f16009i = num3;
        this.f16010p = str5;
        this.f16011q = l10;
        this.f16012r = num4;
        this.f16013s = num5;
        this.f16014t = num6;
        this.u = str6;
        this.f16015v = str7;
        this.f16016w = str8;
        this.f16017x = str9;
        this.f16018y = str10;
        this.f16019z = num7;
        this.A = z10;
        this.B = z11;
        this.C = z12;
    }

    public static g a(g gVar, Integer num, int i10) {
        Integer num2;
        String str;
        Integer num3;
        String str2;
        String str3;
        String str4;
        Integer num4;
        String str5;
        Long l10;
        Integer num5;
        Integer num6;
        Integer num7;
        String str6;
        String str7;
        String str8;
        String str9;
        Integer num8;
        boolean z10;
        boolean z11;
        boolean z12;
        String str10 = null;
        if ((i10 & 1) != 0) {
            num2 = gVar.f16003a;
        } else {
            num2 = null;
        }
        if ((i10 & 2) != 0) {
            str = gVar.f16004b;
        } else {
            str = null;
        }
        if ((i10 & 4) != 0) {
            num3 = gVar.f16005c;
        } else {
            num3 = null;
        }
        if ((i10 & 8) != 0) {
            str2 = gVar.f16006d;
        } else {
            str2 = null;
        }
        if ((i10 & 16) != 0) {
            str3 = gVar.f16007e;
        } else {
            str3 = null;
        }
        if ((i10 & 32) != 0) {
            str4 = gVar.f16008f;
        } else {
            str4 = null;
        }
        if ((i10 & 64) != 0) {
            num4 = gVar.f16009i;
        } else {
            num4 = null;
        }
        if ((i10 & 128) != 0) {
            str5 = gVar.f16010p;
        } else {
            str5 = null;
        }
        if ((i10 & 256) != 0) {
            l10 = gVar.f16011q;
        } else {
            l10 = null;
        }
        if ((i10 & 512) != 0) {
            num5 = gVar.f16012r;
        } else {
            num5 = null;
        }
        if ((i10 & 1024) != 0) {
            num6 = gVar.f16013s;
        } else {
            num6 = null;
        }
        if ((i10 & 2048) != 0) {
            num7 = gVar.f16014t;
        } else {
            num7 = null;
        }
        if ((i10 & 4096) != 0) {
            str6 = gVar.u;
        } else {
            str6 = null;
        }
        if ((i10 & 8192) != 0) {
            str7 = gVar.f16015v;
        } else {
            str7 = null;
        }
        if ((i10 & 16384) != 0) {
            str8 = gVar.f16016w;
        } else {
            str8 = null;
        }
        if ((32768 & i10) != 0) {
            str9 = gVar.f16017x;
        } else {
            str9 = null;
        }
        if ((65536 & i10) != 0) {
            str10 = gVar.f16018y;
        }
        String str11 = str10;
        if ((131072 & i10) != 0) {
            num8 = gVar.f16019z;
        } else {
            num8 = num;
        }
        if ((262144 & i10) != 0) {
            z10 = gVar.A;
        } else {
            z10 = false;
        }
        if ((524288 & i10) != 0) {
            z11 = gVar.B;
        } else {
            z11 = false;
        }
        if ((i10 & 1048576) != 0) {
            z12 = gVar.C;
        } else {
            z12 = false;
        }
        gVar.getClass();
        return new g(num2, str, num3, str2, str3, str4, num4, str5, l10, num5, num6, num7, str6, str7, str8, str9, str11, num8, z10, z11, z12);
    }

    public static String d(int i10, Context context, String str) {
        if (o0.f(str)) {
            return a0.f.h(context.getString(R.string.text_with_colon_and_space, context.getString(i10)), str);
        }
        return "";
    }

    public final String b(@NotNull Context context) {
        Integer num;
        Intrinsics.checkNotNullParameter(context, "context");
        String str = this.f16015v;
        if (str == null) {
            Integer num2 = this.f16003a;
            if (num2 == null) {
                return null;
            }
            int intValue = num2.intValue();
            a.C0214a c0214a = a.Companion;
            Integer valueOf = Integer.valueOf(intValue);
            c0214a.getClass();
            int ordinal = a.AGE_0_TO_6_MONTHS.ordinal();
            if (valueOf != null && valueOf.intValue() == ordinal) {
                num = Integer.valueOf(R.string.text_agerange_typeb_range0);
            } else {
                int ordinal2 = a.AGE_7_TO_12_MONTHS.ordinal();
                if (valueOf != null && valueOf.intValue() == ordinal2) {
                    num = Integer.valueOf(R.string.text_agerange_typeb_range1);
                } else {
                    int ordinal3 = a.AGE_1_TO_2.ordinal();
                    if (valueOf != null && valueOf.intValue() == ordinal3) {
                        num = Integer.valueOf(R.string.text_agerange_typeb_range2);
                    } else {
                        int ordinal4 = a.AGE_2_TO_3.ordinal();
                        if (valueOf != null && valueOf.intValue() == ordinal4) {
                            num = Integer.valueOf(R.string.text_agerange_typeb_range3);
                        } else {
                            int ordinal5 = a.AGE_4_TO_6.ordinal();
                            if (valueOf != null && valueOf.intValue() == ordinal5) {
                                num = Integer.valueOf(R.string.text_agerange_typeb_range4);
                            } else {
                                int ordinal6 = a.AGE_7_TO_9.ordinal();
                                if (valueOf != null && valueOf.intValue() == ordinal6) {
                                    num = Integer.valueOf(R.string.text_agerange_typeb_range5);
                                } else {
                                    int ordinal7 = a.AGE_10_TO_14.ordinal();
                                    if (valueOf != null && valueOf.intValue() == ordinal7) {
                                        num = Integer.valueOf(R.string.text_agerange_typeb_range6);
                                    } else {
                                        int ordinal8 = a.AGE_15_TO_19.ordinal();
                                        if (valueOf != null && valueOf.intValue() == ordinal8) {
                                            num = Integer.valueOf(R.string.text_agerange_typeb_range7);
                                        } else {
                                            int ordinal9 = a.AGE_20_TO_24.ordinal();
                                            if (valueOf != null && valueOf.intValue() == ordinal9) {
                                                num = Integer.valueOf(R.string.text_agerange_typeb_range8);
                                            } else {
                                                int ordinal10 = a.AGE_25_TO_34.ordinal();
                                                if (valueOf != null && valueOf.intValue() == ordinal10) {
                                                    num = Integer.valueOf(R.string.text_agerange_typeb_range9);
                                                } else {
                                                    int ordinal11 = a.AGE_35_TO_44.ordinal();
                                                    if (valueOf != null && valueOf.intValue() == ordinal11) {
                                                        num = Integer.valueOf(R.string.text_agerange_typeb_range10);
                                                    } else {
                                                        int ordinal12 = a.AGE_45_TO_54.ordinal();
                                                        if (valueOf != null && valueOf.intValue() == ordinal12) {
                                                            num = Integer.valueOf(R.string.text_agerange_typeb_range11);
                                                        } else {
                                                            int ordinal13 = a.AGE_55_TO_64.ordinal();
                                                            if (valueOf != null && valueOf.intValue() == ordinal13) {
                                                                num = Integer.valueOf(R.string.text_agerange_typeb_range12);
                                                            } else {
                                                                int ordinal14 = a.AGE_65_OR_OVER.ordinal();
                                                                if (valueOf != null && valueOf.intValue() == ordinal14) {
                                                                    num = Integer.valueOf(R.string.text_agerange_typeb_range13);
                                                                } else {
                                                                    num = null;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (num == null) {
                return null;
            }
            return context.getString(num.intValue());
        }
        return str;
    }

    public final String c(@NotNull Context context) {
        f fVar;
        Integer num;
        boolean z10;
        Intrinsics.checkNotNullParameter(context, "context");
        Integer num2 = this.f16014t;
        if (num2 == null) {
            return null;
        }
        int intValue = num2.intValue();
        f.a aVar = f.Companion;
        Integer valueOf = Integer.valueOf(intValue);
        aVar.getClass();
        f[] values = f.values();
        int length = values.length;
        int i10 = 0;
        while (true) {
            if (i10 < length) {
                fVar = values[i10];
                int rating = fVar.getRating();
                if (valueOf != null && rating == valueOf.intValue()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    break;
                }
                i10++;
            } else {
                fVar = null;
                break;
            }
        }
        if (fVar != null) {
            num = Integer.valueOf(fVar.getRes());
        } else {
            num = null;
        }
        if (num == null) {
            return null;
        }
        return context.getString(num.intValue());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (Intrinsics.a(this.f16003a, gVar.f16003a) && Intrinsics.a(this.f16004b, gVar.f16004b) && Intrinsics.a(this.f16005c, gVar.f16005c) && Intrinsics.a(this.f16006d, gVar.f16006d) && Intrinsics.a(this.f16007e, gVar.f16007e) && Intrinsics.a(this.f16008f, gVar.f16008f) && Intrinsics.a(this.f16009i, gVar.f16009i) && Intrinsics.a(this.f16010p, gVar.f16010p) && Intrinsics.a(this.f16011q, gVar.f16011q) && Intrinsics.a(this.f16012r, gVar.f16012r) && Intrinsics.a(this.f16013s, gVar.f16013s) && Intrinsics.a(this.f16014t, gVar.f16014t) && Intrinsics.a(this.u, gVar.u) && Intrinsics.a(this.f16015v, gVar.f16015v) && Intrinsics.a(this.f16016w, gVar.f16016w) && Intrinsics.a(this.f16017x, gVar.f16017x) && Intrinsics.a(this.f16018y, gVar.f16018y) && Intrinsics.a(this.f16019z, gVar.f16019z) && this.A == gVar.A && this.B == gVar.B && this.C == gVar.C) {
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
        int hashCode13;
        int hashCode14;
        int hashCode15;
        int hashCode16;
        int hashCode17;
        int i10 = 0;
        Integer num = this.f16003a;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.f16004b;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Integer num2 = this.f16005c;
        if (num2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = num2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str2 = this.f16006d;
        if (str2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str2.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str3 = this.f16007e;
        if (str3 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str3.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str4 = this.f16008f;
        if (str4 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str4.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        Integer num3 = this.f16009i;
        if (num3 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = num3.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str5 = this.f16010p;
        if (str5 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str5.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        Long l10 = this.f16011q;
        if (l10 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = l10.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        Integer num4 = this.f16012r;
        if (num4 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = num4.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        Integer num5 = this.f16013s;
        if (num5 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = num5.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        Integer num6 = this.f16014t;
        if (num6 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = num6.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        String str6 = this.u;
        if (str6 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = str6.hashCode();
        }
        int i23 = (i22 + hashCode13) * 31;
        String str7 = this.f16015v;
        if (str7 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = str7.hashCode();
        }
        int i24 = (i23 + hashCode14) * 31;
        String str8 = this.f16016w;
        if (str8 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = str8.hashCode();
        }
        int i25 = (i24 + hashCode15) * 31;
        String str9 = this.f16017x;
        if (str9 == null) {
            hashCode16 = 0;
        } else {
            hashCode16 = str9.hashCode();
        }
        int i26 = (i25 + hashCode16) * 31;
        String str10 = this.f16018y;
        if (str10 == null) {
            hashCode17 = 0;
        } else {
            hashCode17 = str10.hashCode();
        }
        int i27 = (i26 + hashCode17) * 31;
        Integer num7 = this.f16019z;
        if (num7 != null) {
            i10 = num7.hashCode();
        }
        return Boolean.hashCode(this.C) + a0.f.d(this.B, a0.f.d(this.A, (i27 + i10) * 31, 31), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ReviewItem(ageRange=");
        sb2.append(this.f16003a);
        sb2.append(", comment=");
        sb2.append(this.f16004b);
        sb2.append(", fit=");
        sb2.append(this.f16005c);
        sb2.append(", gender=");
        sb2.append(this.f16006d);
        sb2.append(", location=");
        sb2.append(this.f16007e);
        sb2.append(", name=");
        sb2.append(this.f16008f);
        sb2.append(", rate=");
        sb2.append(this.f16009i);
        sb2.append(", title=");
        sb2.append(this.f16010p);
        sb2.append(", createDate=");
        sb2.append(this.f16011q);
        sb2.append(", id=");
        sb2.append(this.f16012r);
        sb2.append(", bvId=");
        sb2.append(this.f16013s);
        sb2.append(", fitRating=");
        sb2.append(this.f16014t);
        sb2.append(", purchasedSize=");
        sb2.append(this.u);
        sb2.append(", ageGroup=");
        sb2.append(this.f16015v);
        sb2.append(", heightRange=");
        sb2.append(this.f16016w);
        sb2.append(", weightRange=");
        sb2.append(this.f16017x);
        sb2.append(", footSize=");
        sb2.append(this.f16018y);
        sb2.append(", helpfulCount=");
        sb2.append(this.f16019z);
        sb2.append(", userCanLike=");
        sb2.append(this.A);
        sb2.append(", userCanReport=");
        sb2.append(this.B);
        sb2.append(", isIncentivized=");
        return a0.f.m(sb2, this.C, ")");
    }
}
