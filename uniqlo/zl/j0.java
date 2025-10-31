package zl;

import com.fastretailing.data.preferences.entity.VideoSetting;
import gk.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v8.a;

/* compiled from: ProductListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public class j0 extends gk.a implements i0 {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final v8.a<am.f, jm.c, jm.b, qm.f> f38683g;

    @NotNull
    public final d8.a<em.h> h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final c8.i<nk.e, nk.a> f38684i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, xl.q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> f38685j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final j8.b<fl.a> f38686k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final s8.a<zm.a> f38687l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final s7.e<am.b> f38688m;

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public final hj.b f38689n;

    /* renamed from: o, reason: collision with root package name */
    @NotNull
    public final s7.a<sk.w, hl.h, bk.a, hl.a, hl.d> f38690o;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final l8.a<ek.l> f38691p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final q8.w f38692q;

    /* renamed from: r, reason: collision with root package name */
    public am.f f38693r;

    /* renamed from: s, reason: collision with root package name */
    public a f38694s;

    /* renamed from: t, reason: collision with root package name */
    public Integer f38695t;

    /* compiled from: ProductListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f38696a;

        /* renamed from: b, reason: collision with root package name */
        public final String f38697b;

        /* renamed from: c, reason: collision with root package name */
        public final Boolean f38698c;

        /* renamed from: d, reason: collision with root package name */
        public Integer f38699d;

        /* renamed from: e, reason: collision with root package name */
        public final String f38700e;

        /* renamed from: f, reason: collision with root package name */
        public final Integer f38701f;

        /* renamed from: g, reason: collision with root package name */
        public final List<String> f38702g;
        public final List<String> h;

        /* renamed from: i, reason: collision with root package name */
        public final List<String> f38703i;

        /* renamed from: j, reason: collision with root package name */
        public final String f38704j;

        /* renamed from: k, reason: collision with root package name */
        public final List<String> f38705k;

        /* renamed from: l, reason: collision with root package name */
        public final String f38706l;

        /* renamed from: m, reason: collision with root package name */
        public final Integer f38707m;

        /* renamed from: n, reason: collision with root package name */
        public final Integer f38708n;

        /* renamed from: o, reason: collision with root package name */
        public final Integer f38709o;

        /* renamed from: p, reason: collision with root package name */
        public final Integer f38710p;

        public a() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.a(this.f38696a, aVar.f38696a) && Intrinsics.a(this.f38697b, aVar.f38697b) && Intrinsics.a(this.f38698c, aVar.f38698c) && Intrinsics.a(this.f38699d, aVar.f38699d) && Intrinsics.a(this.f38700e, aVar.f38700e) && Intrinsics.a(this.f38701f, aVar.f38701f) && Intrinsics.a(this.f38702g, aVar.f38702g) && Intrinsics.a(this.h, aVar.h) && Intrinsics.a(this.f38703i, aVar.f38703i) && Intrinsics.a(this.f38704j, aVar.f38704j) && Intrinsics.a(this.f38705k, aVar.f38705k) && Intrinsics.a(this.f38706l, aVar.f38706l) && Intrinsics.a(this.f38707m, aVar.f38707m) && Intrinsics.a(this.f38708n, aVar.f38708n) && Intrinsics.a(this.f38709o, aVar.f38709o) && Intrinsics.a(this.f38710p, aVar.f38710p)) {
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
            int i10 = 0;
            String str = this.f38696a;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            String str2 = this.f38697b;
            if (str2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str2.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            Boolean bool = this.f38698c;
            if (bool == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = bool.hashCode();
            }
            int i13 = (i12 + hashCode3) * 31;
            Integer num = this.f38699d;
            if (num == null) {
                hashCode4 = 0;
            } else {
                hashCode4 = num.hashCode();
            }
            int i14 = (i13 + hashCode4) * 31;
            String str3 = this.f38700e;
            if (str3 == null) {
                hashCode5 = 0;
            } else {
                hashCode5 = str3.hashCode();
            }
            int i15 = (i14 + hashCode5) * 31;
            Integer num2 = this.f38701f;
            if (num2 == null) {
                hashCode6 = 0;
            } else {
                hashCode6 = num2.hashCode();
            }
            int i16 = (i15 + hashCode6) * 31;
            List<String> list = this.f38702g;
            if (list == null) {
                hashCode7 = 0;
            } else {
                hashCode7 = list.hashCode();
            }
            int i17 = (i16 + hashCode7) * 31;
            List<String> list2 = this.h;
            if (list2 == null) {
                hashCode8 = 0;
            } else {
                hashCode8 = list2.hashCode();
            }
            int i18 = (i17 + hashCode8) * 31;
            List<String> list3 = this.f38703i;
            if (list3 == null) {
                hashCode9 = 0;
            } else {
                hashCode9 = list3.hashCode();
            }
            int i19 = (i18 + hashCode9) * 31;
            String str4 = this.f38704j;
            if (str4 == null) {
                hashCode10 = 0;
            } else {
                hashCode10 = str4.hashCode();
            }
            int i20 = (i19 + hashCode10) * 31;
            List<String> list4 = this.f38705k;
            if (list4 == null) {
                hashCode11 = 0;
            } else {
                hashCode11 = list4.hashCode();
            }
            int i21 = (i20 + hashCode11) * 31;
            String str5 = this.f38706l;
            if (str5 == null) {
                hashCode12 = 0;
            } else {
                hashCode12 = str5.hashCode();
            }
            int i22 = (i21 + hashCode12) * 31;
            Integer num3 = this.f38707m;
            if (num3 == null) {
                hashCode13 = 0;
            } else {
                hashCode13 = num3.hashCode();
            }
            int i23 = (i22 + hashCode13) * 31;
            Integer num4 = this.f38708n;
            if (num4 == null) {
                hashCode14 = 0;
            } else {
                hashCode14 = num4.hashCode();
            }
            int i24 = (i23 + hashCode14) * 31;
            Integer num5 = this.f38709o;
            if (num5 == null) {
                hashCode15 = 0;
            } else {
                hashCode15 = num5.hashCode();
            }
            int i25 = (i24 + hashCode15) * 31;
            Integer num6 = this.f38710p;
            if (num6 != null) {
                i10 = num6.hashCode();
            }
            return i25 + i10;
        }

        @NotNull
        public final String toString() {
            return "RequestParams(query=" + this.f38696a + ", relaxationQueries=" + this.f38697b + ", queryRelaxationFlag=" + this.f38698c + ", sortOrder=" + this.f38699d + ", storeId=" + this.f38700e + ", inventoryCondition=" + this.f38701f + ", colorCodes=" + this.f38702g + ", colorNames=" + this.h + ", sizeCodes=" + this.f38703i + ", priceRange=" + this.f38704j + ", flagCode=" + this.f38705k + ", targetKey=" + this.f38706l + ", genderId=" + this.f38707m + ", classId=" + this.f38708n + ", categoryId=" + this.f38709o + ", subcategoryId=" + this.f38710p + ")";
        }

        public a(String str, String str2, Boolean bool, Integer num, String str3, Integer num2, List<String> list, List<String> list2, List<String> list3, String str4, List<String> list4, String str5, Integer num3, Integer num4, Integer num5, Integer num6) {
            this.f38696a = str;
            this.f38697b = str2;
            this.f38698c = bool;
            this.f38699d = num;
            this.f38700e = str3;
            this.f38701f = num2;
            this.f38702g = list;
            this.h = list2;
            this.f38703i = list3;
            this.f38704j = str4;
            this.f38705k = list4;
            this.f38706l = str5;
            this.f38707m = num3;
            this.f38708n = num4;
            this.f38709o = num5;
            this.f38710p = num6;
        }
    }

    /* compiled from: ProductListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class b<T> implements yq.e {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f38712b;

        public b(String str) {
            this.f38712b = str;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            o.c cVar = o.c.RETRY;
            o.a aVar = o.a.OFFLINE;
            String str = this.f38712b;
            j0 j0Var = j0.this;
            j0Var.C5(new gk.o(it, null, aVar, new n0(j0Var, str), cVar, 2));
            j0Var.E5();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(@NotNull s7.a cmsDataManager, @NotNull s7.e cmsInfoDataManager, @NotNull c8.i favoriteDataManager, @NotNull d8.a queryHistoryDataManager, @NotNull j8.b mappingDataManager, @NotNull l8.a cmsERDataManager, @NotNull q8.w commonPreferencesDataManager, @NotNull r8.a productDataManager, @NotNull s8.a remoteConfigDataManager, @NotNull v8.a searchDataManager, @NotNull hj.b appsFlyerManager, @NotNull an.i1 networkStateObserver, @NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(searchDataManager, "searchDataManager");
        Intrinsics.checkNotNullParameter(queryHistoryDataManager, "queryHistoryDataManager");
        Intrinsics.checkNotNullParameter(favoriteDataManager, "favoriteDataManager");
        Intrinsics.checkNotNullParameter(productDataManager, "productDataManager");
        Intrinsics.checkNotNullParameter(mappingDataManager, "mappingDataManager");
        Intrinsics.checkNotNullParameter(remoteConfigDataManager, "remoteConfigDataManager");
        Intrinsics.checkNotNullParameter(cmsInfoDataManager, "cmsInfoDataManager");
        Intrinsics.checkNotNullParameter(appsFlyerManager, "appsFlyerManager");
        Intrinsics.checkNotNullParameter(cmsDataManager, "cmsDataManager");
        Intrinsics.checkNotNullParameter(cmsERDataManager, "cmsERDataManager");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        this.f38683g = searchDataManager;
        this.h = queryHistoryDataManager;
        this.f38684i = favoriteDataManager;
        this.f38685j = productDataManager;
        this.f38686k = mappingDataManager;
        this.f38687l = remoteConfigDataManager;
        this.f38688m = cmsInfoDataManager;
        this.f38689n = appsFlyerManager;
        this.f38690o = cmsDataManager;
        this.f38691p = cmsERDataManager;
        this.f38692q = commonPreferencesDataManager;
    }

    public static String I5(Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        if (num4 != null) {
            return num + "," + num2 + "," + num3 + "," + num4 + "," + num5;
        }
        return num + "," + num2 + "," + num3 + "," + num5;
    }

    public static String J5(Integer num, String str) {
        if (num != null) {
            String str2 = str + "," + num.intValue();
            if (str2 != null) {
                return str2;
            }
            return str;
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x015f, code lost:
    
        if ((r3.length() == 0) == true) goto L129;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void L5(j0 j0Var, String str, int i10, String str2, String str3, Boolean bool, Integer num, List list, List list2, List list3, String str4, List list4, String str5, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, boolean z10, boolean z11, boolean z12, boolean z13, Integer num7, Function0 function0, int i11) {
        boolean z14;
        int i12 = (i11 & 2) != 0 ? 20 : i10;
        String str6 = (i11 & 4) != 0 ? null : str2;
        String str7 = (i11 & 8) != 0 ? null : str3;
        Boolean bool2 = (i11 & 16) != 0 ? null : bool;
        Integer num8 = (i11 & 32) != 0 ? null : num;
        List list5 = (i11 & 64) != 0 ? null : list;
        List list6 = (i11 & 128) != 0 ? null : list2;
        List list7 = (i11 & 256) != 0 ? null : list3;
        String str8 = (i11 & 512) != 0 ? null : str4;
        List list8 = (i11 & 1024) != 0 ? null : list4;
        String str9 = (i11 & 2048) != 0 ? null : str5;
        Integer num9 = (i11 & 4096) != 0 ? null : num2;
        Integer num10 = (i11 & 8192) != 0 ? null : num3;
        Integer num11 = (i11 & 16384) != 0 ? null : num4;
        Integer num12 = (32768 & i11) != 0 ? null : num5;
        Integer num13 = (65536 & i11) != 0 ? null : num6;
        boolean z15 = (131072 & i11) != 0 ? false : z10;
        boolean z16 = (262144 & i11) != 0 ? false : z11;
        boolean z17 = (524288 & i11) != 0 ? false : z12;
        boolean z18 = (1048576 & i11) != 0 ? false : z13;
        Integer num14 = (2097152 & i11) != 0 ? 0 : num7;
        Function0 function02 = (i11 & 4194304) != 0 ? null : function0;
        v8.a<am.f, jm.c, jm.b, qm.f> aVar = j0Var.f38683g;
        Integer num15 = 0;
        if (!z15) {
            a aVar2 = new a(str6, str7, bool2, num8, aVar.P().f36720a, num13, list5, list6, list7, str8, list8, str9, num9, num10, num11, num12);
            boolean z19 = true;
            boolean z20 = (Intrinsics.a(aVar2, j0Var.f38694s) || z17) ? false : true;
            if (z16 || z20) {
                j0Var.f38693r = null;
            }
            j0Var.f38694s = aVar2;
            am.f fVar = j0Var.f38693r;
            if (fVar != null) {
                Integer num16 = fVar.f1259b;
                if ((num16 != null ? num16.intValue() : 0) == fVar.f1258a.size()) {
                    z14 = true;
                    if (!z14) {
                        return;
                    }
                    Boolean F = j0Var.f14803d.F();
                    if ((F == null ? false : F.booleanValue()) && !z20) {
                        return;
                    }
                    if (!z18) {
                        if (str6 != null) {
                        }
                        z19 = false;
                        if (z19) {
                            return;
                        }
                    }
                }
            }
            z14 = false;
            if (!z14) {
            }
        }
        j0Var.f38695t = num13;
        if (!z15 && !z16) {
            if (z17) {
                am.f fVar2 = j0Var.f38693r;
                num15 = Integer.valueOf(fVar2 != null ? fVar2.f1258a.size() : 0);
            } else if (j0Var.f38693r != null && (num14 == null || num14.intValue() != 0)) {
                num15 = null;
            }
        }
        if (num15 != null) {
            Integer num17 = num13;
            wq.b a10 = a.C0472a.a(j0Var.f38683g, str, Integer.valueOf(i12), Integer.valueOf(num15.intValue()), str6, str7, bool2, num8, aVar.P().f36720a, num13, list5 != null ? zr.z.R(list5) : null, list6 != null ? zr.z.R(list6) : null, list7 != null ? zr.z.R(list7) : null, list8 != null ? zr.z.R(list8) : null, str9, num9, num10, (num11 != null && num11.intValue() == 0) ? null : num11, num12, str8, z15, null, null, j0Var.f38692q.e(), 29360128);
            if (function02 != null) {
                a10 = a10.c((wq.d) function02.invoke());
            }
            Intrinsics.checkNotNullExpressionValue(a10, "let(...)");
            j0Var.F5(a10, o.c.RETRY, new p0(j0Var, str, i12, str6, str7, bool2, num8, list5, list6, list7, str8, list8, str9, num9, num10, num11, num12, num17, z15, z16, z17, function02));
        }
    }

    @Override // zl.i0
    public final void C3(Integer num, @NotNull String targetKey, List<String> list, List<String> list2, List<String> list3, List<String> list4, String str, Integer num2, Integer num3, Integer num4, Integer num5, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(targetKey, "targetKey");
        L5(this, J5(num2, targetKey), 0, null, null, null, num, list2, list3, list4, str, list, targetKey, num2, num3, num4, null, num5, false, z10, z11, false, null, null, 7503902);
    }

    @Override // zl.i0
    @NotNull
    public final hr.f0 D1(int i10, int i11, Integer num, Integer num2, Integer num3) {
        return M5(I5(Integer.valueOf(i10), Integer.valueOf(i11), num, num2, num3));
    }

    @Override // zl.i0
    public final void D2(@NotNull String plpPath) {
        Intrinsics.checkNotNullParameter(plpPath, "plpPath");
        dr.p l10 = this.f38691p.a(plpPath).g(new b(plpPath)).l();
        Intrinsics.checkNotNullExpressionValue(l10, "onErrorComplete(...)");
        gk.a.G5(this, l10, null, 3);
    }

    @Override // zl.i0
    @NotNull
    public final hr.f0 D3(List list) {
        hr.f0 source1 = this.f38683g.B0(String.valueOf(list));
        c8.i<nk.e, nk.a> iVar = this.f38684i;
        wq.j<nk.a> source2 = iVar.e0();
        hr.f0 source3 = new hr.f0(iVar.f0().t(K5()).j(), l0.f38732a);
        Intrinsics.checkNotNullExpressionValue(source3, "map(...)");
        Intrinsics.checkNotNullParameter(source1, "source1");
        Intrinsics.checkNotNullParameter(source2, "source2");
        Intrinsics.checkNotNullParameter(source3, "source3");
        wq.j e10 = wq.j.e(source1, source2, source3, mp.t.f23569n0);
        Intrinsics.checkNotNullExpressionValue(e10, "Observable.combineLatest… -> Triple(t1, t2, t3) })");
        yq.j jVar = m0.f38748a;
        e10.getClass();
        hr.f0 f0Var = new hr.f0(e10, jVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // zl.i0
    @NotNull
    public final wq.b F(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, String str5, String str6, String str7) {
        a0.a.t(str, "productId", str2, "productName", str3, "l1Id", str4, "colorCode");
        dr.o k10 = this.f38684i.c0(str3, str4, str5, str6, str7, Boolean.TRUE).f(new y7.c(this, str, str2)).o(this.f14800a).k(this.f14801b);
        Intrinsics.checkNotNullExpressionValue(k10, "observeOn(...)");
        return k10;
    }

    @Override // zl.i0
    @NotNull
    public final wq.j<ek.l> F2(@NotNull String plpPath) {
        Intrinsics.checkNotNullParameter(plpPath, "plpPath");
        return this.f38691p.b(plpPath);
    }

    @Override // zl.i0
    @NotNull
    public final wq.b G(@NotNull String l1Id, @NotNull String colorCode, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(l1Id, "l1Id");
        Intrinsics.checkNotNullParameter(colorCode, "colorCode");
        dr.o k10 = this.f38684i.g0(l1Id, colorCode, null, null, str3).o(this.f14800a).k(this.f14801b);
        Intrinsics.checkNotNullExpressionValue(k10, "observeOn(...)");
        return k10;
    }

    @Override // zl.i0
    public final void I(Integer num, List list) {
        boolean z10;
        boolean z11;
        Iterable iterable;
        List L;
        boolean z12;
        if (list != null && list.isEmpty()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return;
        }
        D5();
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            iterable = zr.b0.f39229a;
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String str2 = null;
                if (str != null && (L = kotlin.text.r.L(str, new String[]{"-"})) != null) {
                    if (L.size() >= 2) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (!z12) {
                        L = null;
                    }
                    if (L != null) {
                        str2 = L.get(0) + "-" + L.get(1);
                    }
                }
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
            iterable = arrayList;
        }
        xq.b m4 = a.C0472a.a(this.f38683g, String.valueOf(list), null, num, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, zr.z.z(iterable, ",", null, null, null, 62), null, null, 54525944).o(this.f14800a).f(new l7.b(this, 16)).g(new o0(this)).l().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }

    @NotNull
    public final nk.e K5() {
        return new nk.e(0, 0, zr.b0.f39229a);
    }

    public final hr.f0 M5(String str) {
        hr.f0 B0 = this.f38683g.B0(str);
        g1 g1Var = new g1(this);
        B0.getClass();
        hr.l source1 = new hr.l(new hr.f0(new hr.f0(B0, g1Var), new h1(this)), new i1(this), ar.a.f6229d, ar.a.f6228c);
        Intrinsics.checkNotNullExpressionValue(source1, "doOnNext(...)");
        hr.f0 source2 = new hr.f0(this.f38684i.f0().t(K5()), j1.f38713a);
        Intrinsics.checkNotNullExpressionValue(source2, "map(...)");
        Intrinsics.checkNotNullParameter(source1, "source1");
        Intrinsics.checkNotNullParameter(source2, "source2");
        wq.j f10 = wq.j.f(source1, source2, or.b.f26907a);
        Intrinsics.checkNotNullExpressionValue(f10, "Observable.combineLatest…> { t1, t2 -> t1 to t2 })");
        yq.j jVar = k1.f38717a;
        f10.getClass();
        hr.f0 f0Var = new hr.f0(f10, jVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // zl.i0
    @NotNull
    public final hr.f0 O2(Integer num, Integer num2, Integer num3, Integer num4, boolean z10) {
        String I5;
        if (z10) {
            I5 = "key_aggregations_search";
        } else {
            I5 = I5(num, num2, num3, null, num4);
        }
        hr.f0 B0 = this.f38683g.B0(I5);
        k0 k0Var = new k0(this);
        B0.getClass();
        hr.f0 f0Var = new hr.f0(B0, k0Var);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // zl.i0
    @NotNull
    public final hr.f0 P3(Integer num, @NotNull String targetKey) {
        Intrinsics.checkNotNullParameter(targetKey, "targetKey");
        return M5(J5(num, targetKey));
    }

    @Override // zl.i0
    public final void R2() {
        a aVar = this.f38694s;
        if (aVar != null) {
            aVar.f38699d = 0;
        }
    }

    @Override // zl.i0
    @NotNull
    public final hr.f0 c2(@NotNull String gender) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        s7.a<sk.w, hl.h, bk.a, hl.a, hl.d> aVar = this.f38690o;
        gk.a.G5(this, aVar.D0(gender), null, 3);
        wq.j<Pair<String, bk.a>> q02 = aVar.q0(gender);
        w0 w0Var = new w0(gender);
        q02.getClass();
        hr.f0 f0Var = new hr.f0(new hr.s(q02, w0Var), x0.f39000a);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // zl.i0
    public final void e2(Integer num, int i10, int i11, Integer num2, Integer num3, List<String> list, List<String> list2, List<String> list3, List<String> list4, String str, Integer num4, boolean z10, boolean z11, Integer num5, Integer num6, boolean z12) {
        L5(this, I5(Integer.valueOf(i10), Integer.valueOf(i11), num2, num3, num6), 0, null, null, null, num, list2, list3, list4, str, list, null, Integer.valueOf(i10), Integer.valueOf(i11), num2, num3, num4, z12, z10, z11, false, num5, null, 5244958);
    }

    @Override // zl.i0
    @NotNull
    public final ir.n f2() {
        ir.n x10 = this.f38687l.x();
        zm.a aVar = new zm.a(null, null, null, null, 0, null, -1);
        x10.getClass();
        ir.n nVar = new ir.n(new ir.r(x10, null, aVar), y0.f39026a);
        Intrinsics.checkNotNullExpressionValue(nVar, "map(...)");
        return nVar;
    }

    @Override // zl.i0
    @NotNull
    public final wq.j<VideoSetting> i() {
        return this.f38692q.i();
    }

    @Override // zl.i0
    public final void i2(@NotNull String key, Integer num, String str, String str2, Boolean bool, List list, List list2, List list3, List list4, String str3, Integer num2, Integer num3, Integer num4, Integer num5, boolean z10, boolean z11, boolean z12) {
        boolean z13;
        Intrinsics.checkNotNullParameter(key, "key");
        if (!z12) {
            if (str != null && str.length() != 0) {
                z13 = false;
            } else {
                z13 = true;
            }
            if (z13) {
                return;
            }
        }
        L5(this, key.concat(",key_text_search"), 0, str, str2, bool, num, list2, list3, list4, str3, list, null, num2, num3, num4, null, num5, false, z10, z11, z12, null, new q0(this, str), 2263042);
    }

    @Override // zl.i0
    @NotNull
    public final wq.p<List<fl.a>> i3() {
        return this.f38686k.a();
    }

    @Override // zl.i0
    @NotNull
    public final wq.j<am.b> i5() {
        return this.f38688m.a();
    }

    @Override // zl.i0
    public final void j1(@NotNull String genderKey, @NotNull String classKey, @NotNull String categoryKey) {
        Intrinsics.checkNotNullParameter(genderKey, "genderKey");
        Intrinsics.checkNotNullParameter(classKey, "classKey");
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        xq.b m4 = this.f38688m.b("/" + genderKey + "/" + classKey + "/" + categoryKey, true).k(this.f14801b).o(this.f14800a).l().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }

    @Override // zl.i0
    @NotNull
    public final wq.p<em.f> m2(Integer num, Integer num2, Integer num3) {
        return this.f38685j.w(num, num2, num3);
    }

    @Override // zl.i0
    public final void o0(String str, String str2, @NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        F5(this.f38683g.o0(str, str2, key), o.c.RETRY, new r0(this, str, str2, key));
    }

    @Override // zl.i0
    @NotNull
    public final hr.f0 o1(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return M5(key.concat(",key_text_search"));
    }

    @Override // zl.i0
    @NotNull
    public final hr.x q1(boolean z10) {
        hr.x xVar = new hr.x(new hr.s(new hr.l(this.f38685j.G().x(this.f14800a).r(this.f14801b), new e1(this), ar.a.f6229d, ar.a.f6228c), dm.c.f12018b), new f1(this, z10));
        Intrinsics.checkNotNullExpressionValue(xVar, "flatMapSingle(...)");
        return xVar;
    }

    @Override // zl.i0
    @NotNull
    public final ir.n q3() {
        ir.n x10 = this.f38687l.x();
        zm.a aVar = new zm.a(null, null, null, null, 0, null, -1);
        x10.getClass();
        ir.n nVar = new ir.n(new ir.r(x10, null, aVar), v0.f38969a);
        Intrinsics.checkNotNullExpressionValue(nVar, "map(...)");
        return nVar;
    }

    @Override // zl.i0
    @NotNull
    public final hr.f0 t3(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        wq.j<am.f> F0 = this.f38683g.F0(key);
        a1 a1Var = new a1(this);
        F0.getClass();
        hr.l source1 = new hr.l(new hr.f0(F0, a1Var), new b1(this), ar.a.f6229d, ar.a.f6228c);
        Intrinsics.checkNotNullExpressionValue(source1, "doOnNext(...)");
        c8.i<nk.e, nk.a> iVar = this.f38684i;
        wq.j<nk.a> source2 = iVar.e0();
        hr.f0 source3 = new hr.f0(iVar.f0().t(K5()), c1.f38549a);
        Intrinsics.checkNotNullExpressionValue(source3, "map(...)");
        Intrinsics.checkNotNullParameter(source1, "source1");
        Intrinsics.checkNotNullParameter(source2, "source2");
        Intrinsics.checkNotNullParameter(source3, "source3");
        wq.j e10 = wq.j.e(source1, source2, source3, mp.t.f23569n0);
        Intrinsics.checkNotNullExpressionValue(e10, "Observable.combineLatest… -> Triple(t1, t2, t3) })");
        yq.j jVar = d1.f38554a;
        e10.getClass();
        hr.f0 f0Var = new hr.f0(e10, jVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // zl.i0
    @NotNull
    public final hr.f0 x1() {
        hr.a0 G0 = this.f38683g.G0();
        yq.j jVar = z0.f39044a;
        G0.getClass();
        hr.f0 f0Var = new hr.f0(G0, jVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // zl.i0
    public final void y4(String str, String str2, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str3, ArrayList arrayList4, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, boolean z10) {
        String I5;
        if (z10) {
            I5 = "key_aggregations_search";
        } else {
            I5 = I5(num, num2, num3, null, num5);
        }
        L5(this, I5, 0, str2, null, null, null, arrayList, arrayList2, arrayList3, str3, arrayList4, str, num, num2, num3, null, num4, true, false, false, false, null, null, 8159290);
    }
}
