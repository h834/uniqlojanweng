package nn;

import an.i1;
import an.j;
import an.o1;
import an.r;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.n;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.snackbar.Snackbar;
import com.uniqlo.sg.catalogue.R;
import cr.k;
import d9.m;
import gp.l;
import hr.f0;
import hr.h0;
import hr.s0;
import hr.x;
import ij.ul;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jj.ie0;
import jj.je0;
import jk.c;
import jk.s;
import jk.t;
import jk.u;
import jk.w;
import jk.y;
import kk.a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.o;
import nn.a;
import nn.h;
import org.jetbrains.annotations.NotNull;
import rj.a;
import y4.a0;
import zr.b0;
import zr.p;
import zr.q;
import zr.z;

/* compiled from: CouponListFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class f extends Fragment implements ie0, je0 {

    /* renamed from: p0, reason: collision with root package name */
    @NotNull
    public static final a f24549p0;

    /* renamed from: q0, reason: collision with root package name */
    public static final /* synthetic */ ts.h<Object>[] f24550q0;

    /* renamed from: f0, reason: collision with root package name */
    public i1 f24551f0;
    public r g0;

    /* renamed from: h0, reason: collision with root package name */
    public r0.b f24552h0;

    /* renamed from: i0, reason: collision with root package name */
    public fn.a f24553i0;

    /* renamed from: j0, reason: collision with root package name */
    public w f24554j0;

    /* renamed from: k0, reason: collision with root package name */
    public rk.d f24555k0;

    /* renamed from: l0, reason: collision with root package name */
    @NotNull
    public final an.i f24556l0 = j.a(this);

    /* renamed from: m0, reason: collision with root package name */
    @NotNull
    public final androidx.constraintlayout.widget.c f24557m0 = new androidx.constraintlayout.widget.c();

    /* renamed from: n0, reason: collision with root package name */
    public boolean f24558n0 = true;

    /* renamed from: o0, reason: collision with root package name */
    @NotNull
    public final xq.a f24559o0 = new xq.a();

    /* compiled from: CouponListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    /* compiled from: CouponListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<Pair<? extends String, ? extends a.b>, Unit> {
        public b() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends String, ? extends a.b> pair) {
            Pair<? extends String, ? extends a.b> pair2 = pair;
            a.C0330a c0330a = nn.a.E0;
            String memberId = (String) pair2.f21784a;
            a.b bVar = (a.b) pair2.f21785b;
            ArrayList<String> couponName = p.c(bVar.f21420c);
            ArrayList<String> couponIds = p.c(bVar.f21418a);
            ArrayList<String> couponMemberIds = p.c(bVar.f21419b);
            c0330a.getClass();
            Intrinsics.checkNotNullParameter(memberId, "memberId");
            Intrinsics.checkNotNullParameter(couponName, "couponName");
            Intrinsics.checkNotNullParameter(couponIds, "couponIds");
            Intrinsics.checkNotNullParameter(couponMemberIds, "couponMemberIds");
            nn.a aVar = new nn.a();
            Bundle bundle = new Bundle(3);
            bundle.putString("member_id", memberId);
            bundle.putStringArrayList("coupon_name", couponName);
            bundle.putStringArrayList("coupon_ids", couponIds);
            bundle.putStringArrayList("coupon_member_ids", couponMemberIds);
            aVar.k0(bundle);
            aVar.z0(f.this.t(), "barcode_dialog");
            return Unit.f21786a;
        }
    }

    /* compiled from: CouponListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<jk.c, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ nn.h f24561a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ f f24562b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(nn.h hVar, f fVar) {
            super(1);
            this.f24561a = hVar;
            this.f24562b = fVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:46:0x02e8, code lost:
        
            if (((jk.y) r0) == jk.y.EC) goto L151;
         */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Unit invoke(jk.c cVar) {
            int i10;
            String str;
            String str2;
            String str3;
            String str4;
            String n10;
            int i11;
            String string;
            int i12;
            String string2;
            boolean z10;
            String str5;
            Serializable serializable;
            Serializable serializable2;
            int i13;
            int size;
            int size2;
            int i14;
            int i15;
            int a10;
            int i16;
            Serializable serializable3;
            Object obj;
            String str6;
            jk.c couponList = cVar;
            Intrinsics.c(couponList);
            f fVar = this.f24562b;
            w viewModel = fVar.f24554j0;
            if (viewModel != null) {
                nn.h hVar = this.f24561a;
                hVar.getClass();
                Intrinsics.checkNotNullParameter(couponList, "couponList");
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                jk.c cVar2 = hVar.f24578i;
                boolean z11 = false;
                List<a.b> list = couponList.f20338c;
                List<a.b> list2 = couponList.f20337b;
                List<a.b> list3 = couponList.f20336a;
                if (cVar2 != null && Intrinsics.a(cVar2, couponList)) {
                    vt.a.f33658a.a("CouponListHelper :: update :: false", new Object[0]);
                } else {
                    vt.a.f33658a.a("CouponListHelper :: update :: true", new Object[0]);
                    hVar.f24578i = couponList;
                    l lVar = hVar.f24576f;
                    if (lVar != null) {
                        lVar.A();
                        l lVar2 = hVar.f24577g;
                        if (lVar2 != null) {
                            lVar2.A();
                            boolean isEmpty = list3.isEmpty();
                            androidx.constraintlayout.widget.c cVar3 = hVar.f24580k;
                            androidx.constraintlayout.widget.c cVar4 = hVar.f24579j;
                            if (isEmpty) {
                                l lVar3 = hVar.f24574d;
                                if (lVar3 != null) {
                                    nn.h.b(lVar3);
                                } else {
                                    Intrinsics.k("storeAndOnlineSection");
                                    throw null;
                                }
                            } else {
                                List<a.b> list4 = list3;
                                ArrayList arrayList = new ArrayList(q.i(list4));
                                Iterator<T> it = list4.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(new nn.c((a.b) it.next(), viewModel, cVar4, cVar3));
                                }
                                l lVar4 = hVar.f24574d;
                                if (lVar4 != null) {
                                    lVar4.D(arrayList, true);
                                } else {
                                    Intrinsics.k("storeAndOnlineSection");
                                    throw null;
                                }
                            }
                            if (list2.isEmpty()) {
                                l lVar5 = hVar.f24573c;
                                if (lVar5 != null) {
                                    nn.h.b(lVar5);
                                } else {
                                    Intrinsics.k("storeSection");
                                    throw null;
                                }
                            } else {
                                List<a.b> list5 = list2;
                                ArrayList arrayList2 = new ArrayList(q.i(list5));
                                Iterator<T> it2 = list5.iterator();
                                while (it2.hasNext()) {
                                    arrayList2.add(new nn.c((a.b) it2.next(), viewModel, cVar4, cVar3));
                                }
                                l lVar6 = hVar.f24573c;
                                if (lVar6 != null) {
                                    lVar6.D(arrayList2, true);
                                } else {
                                    Intrinsics.k("storeSection");
                                    throw null;
                                }
                            }
                            if (list.isEmpty()) {
                                l lVar7 = hVar.f24575e;
                                if (lVar7 != null) {
                                    nn.h.b(lVar7);
                                } else {
                                    Intrinsics.k("onlineSection");
                                    throw null;
                                }
                            } else {
                                List<a.b> list6 = list;
                                ArrayList arrayList3 = new ArrayList(q.i(list6));
                                Iterator<T> it3 = list6.iterator();
                                while (it3.hasNext()) {
                                    arrayList3.add(new nn.c((a.b) it3.next(), viewModel, cVar4, cVar3));
                                }
                                l lVar8 = hVar.f24575e;
                                if (lVar8 != null) {
                                    lVar8.D(arrayList3, true);
                                } else {
                                    Intrinsics.k("onlineSection");
                                    throw null;
                                }
                            }
                            l lVar9 = hVar.f24574d;
                            if (lVar9 != null) {
                                Resources resources = hVar.f24572b;
                                if (resources != null) {
                                    String string3 = resources.getString(R.string.text_retail_and_online_store_coupon);
                                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                    if (list3.isEmpty()) {
                                        i10 = 0;
                                    } else {
                                        l lVar10 = hVar.f24574d;
                                        if (lVar10 != null) {
                                            i10 = lVar10.i() - 1;
                                        } else {
                                            Intrinsics.k("storeAndOnlineSection");
                                            throw null;
                                        }
                                    }
                                    if (list3.isEmpty()) {
                                        str2 = "storeSection";
                                        str3 = "onlineSection";
                                        str4 = "resources";
                                        str = "";
                                        n10 = str;
                                    } else {
                                        Resources resources2 = hVar.f24572b;
                                        if (resources2 != null) {
                                            str = "";
                                            String string4 = resources2.getString(R.string.text_coupon_use_at_store_annotation1);
                                            Resources resources3 = hVar.f24572b;
                                            if (resources3 != null) {
                                                str2 = "storeSection";
                                                String string5 = resources3.getString(R.string.text_coupon_use_at_store_annotation2);
                                                Resources resources4 = hVar.f24572b;
                                                if (resources4 != null) {
                                                    str3 = "onlineSection";
                                                    String string6 = resources4.getString(R.string.text_coupon_use_online_store_annotation1);
                                                    Resources resources5 = hVar.f24572b;
                                                    if (resources5 != null) {
                                                        str4 = "resources";
                                                        String string7 = resources5.getString(R.string.text_coupon_use_online_store_annotation2);
                                                        StringBuilder sb2 = new StringBuilder();
                                                        sb2.append(string4);
                                                        sb2.append("\n");
                                                        sb2.append(string5);
                                                        sb2.append("\n\n");
                                                        sb2.append(string6);
                                                        n10 = a0.a.n(sb2, "\n", string7);
                                                    } else {
                                                        Intrinsics.k("resources");
                                                        throw null;
                                                    }
                                                } else {
                                                    Intrinsics.k("resources");
                                                    throw null;
                                                }
                                            } else {
                                                Intrinsics.k("resources");
                                                throw null;
                                            }
                                        } else {
                                            Intrinsics.k("resources");
                                            throw null;
                                        }
                                    }
                                    lVar9.C(new nn.e(string3, i10, n10));
                                    l lVar11 = hVar.f24573c;
                                    if (lVar11 != null) {
                                        Resources resources6 = hVar.f24572b;
                                        if (resources6 != null) {
                                            String string8 = resources6.getString(R.string.text_retailstore_coupon);
                                            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                                            if (list2.isEmpty()) {
                                                i11 = 0;
                                            } else {
                                                l lVar12 = hVar.f24573c;
                                                if (lVar12 != null) {
                                                    i11 = lVar12.i() - 1;
                                                } else {
                                                    Intrinsics.k(str2);
                                                    throw null;
                                                }
                                            }
                                            if (list2.isEmpty()) {
                                                string = str;
                                            } else {
                                                Resources resources7 = hVar.f24572b;
                                                if (resources7 != null) {
                                                    string = resources7.getString(R.string.text_coupon_use_at_store_annotation2);
                                                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                                } else {
                                                    Intrinsics.k(str4);
                                                    throw null;
                                                }
                                            }
                                            lVar11.C(new nn.e(string8, i11, string));
                                            l lVar13 = hVar.f24575e;
                                            if (lVar13 != null) {
                                                Resources resources8 = hVar.f24572b;
                                                if (resources8 != null) {
                                                    String string9 = resources8.getString(R.string.text_onlinestore_coupon);
                                                    Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                                                    if (list.isEmpty()) {
                                                        i12 = 0;
                                                    } else {
                                                        l lVar14 = hVar.f24575e;
                                                        if (lVar14 != null) {
                                                            i12 = lVar14.i() - 1;
                                                        } else {
                                                            Intrinsics.k(str3);
                                                            throw null;
                                                        }
                                                    }
                                                    if (list.isEmpty()) {
                                                        string2 = str;
                                                    } else {
                                                        Resources resources9 = hVar.f24572b;
                                                        if (resources9 != null) {
                                                            string2 = resources9.getString(R.string.text_coupon_use_online_store_annotation2);
                                                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                                        } else {
                                                            Intrinsics.k(str4);
                                                            throw null;
                                                        }
                                                    }
                                                    lVar13.C(new nn.e(string9, i12, string2));
                                                    z11 = true;
                                                } else {
                                                    Intrinsics.k(str4);
                                                    throw null;
                                                }
                                            } else {
                                                Intrinsics.k(str3);
                                                throw null;
                                            }
                                        } else {
                                            Intrinsics.k(str4);
                                            throw null;
                                        }
                                    } else {
                                        Intrinsics.k(str2);
                                        throw null;
                                    }
                                } else {
                                    Intrinsics.k("resources");
                                    throw null;
                                }
                            } else {
                                Intrinsics.k("storeAndOnlineSection");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("placeholderSection");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("errorSection");
                        throw null;
                    }
                }
                if (z11 && couponList.f20339d) {
                    Snackbar.i(fVar.s0().f15082e, fVar.y(R.string.text_coupon_expire_soon), 0).l();
                }
                if (fVar.f24558n0) {
                    Bundle bundle = fVar.f3302i;
                    if (bundle != null) {
                        str5 = bundle.getString("couponId");
                    } else {
                        str5 = null;
                    }
                    if (str5 != null) {
                        Iterator it4 = z.D(list, z.D(list2, list3)).iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                obj = it4.next();
                                String str7 = ((a.b) obj).f21418a;
                                Bundle bundle2 = fVar.f3302i;
                                if (bundle2 != null) {
                                    str6 = bundle2.getString("couponId");
                                } else {
                                    str6 = null;
                                }
                                if (Intrinsics.a(str7, str6)) {
                                    break;
                                }
                            } else {
                                obj = null;
                                break;
                            }
                        }
                        a.b bVar = (a.b) obj;
                        if (bVar != null) {
                            fVar.s0().D.e0(couponList.a(bVar));
                            ul s02 = fVar.s0();
                            nn.g gVar = new nn.g(fVar, bVar);
                            RecyclerView recyclerView = s02.D;
                            if (recyclerView.K == null) {
                                recyclerView.K = new ArrayList();
                            }
                            recyclerView.K.add(gVar);
                        }
                    } else {
                        Bundle bundle3 = fVar.f3302i;
                        if (bundle3 != null) {
                            serializable = bundle3.getSerializable("section");
                        } else {
                            serializable = null;
                        }
                        if (((y) serializable) != y.STORE) {
                            Bundle bundle4 = fVar.f3302i;
                            if (bundle4 != null) {
                                serializable3 = bundle4.getSerializable("section");
                            } else {
                                serializable3 = null;
                            }
                        }
                        RecyclerView.n layoutManager = fVar.s0().D.getLayoutManager();
                        Intrinsics.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                        GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                        Bundle bundle5 = fVar.f3302i;
                        if (bundle5 != null) {
                            serializable2 = bundle5.getSerializable("section");
                        } else {
                            serializable2 = null;
                        }
                        y yVar = (y) serializable2;
                        if (list3.isEmpty()) {
                            i13 = 1;
                            size = 2;
                        } else {
                            i13 = 1;
                            size = list3.size() + 1;
                        }
                        if (list2.isEmpty()) {
                            size2 = size + 1;
                        } else {
                            i13 = size + 1;
                            size2 = list2.size();
                        }
                        int i17 = size2 + i13;
                        if (yVar == null) {
                            i15 = 1;
                            i14 = -1;
                        } else {
                            i14 = c.b.f20340a[yVar.ordinal()];
                            i15 = 1;
                        }
                        if (i14 != i15) {
                            if (i14 != 2) {
                                z10 = false;
                                i16 = 0;
                                gridLayoutManager.p1(i16, z10 ? 1 : 0);
                                fVar.f24558n0 = z10;
                                return Unit.f21786a;
                            }
                            if (list.isEmpty()) {
                                size = i17;
                                z10 = false;
                                i16 = size;
                                gridLayoutManager.p1(i16, z10 ? 1 : 0);
                                fVar.f24558n0 = z10;
                                return Unit.f21786a;
                            }
                            a10 = couponList.a((a.b) z.t(list));
                            size = a10 - 1;
                            z10 = false;
                            i16 = size;
                            gridLayoutManager.p1(i16, z10 ? 1 : 0);
                            fVar.f24558n0 = z10;
                            return Unit.f21786a;
                        }
                        if (!list2.isEmpty()) {
                            a10 = couponList.a((a.b) z.t(list2));
                            size = a10 - 1;
                        }
                        z10 = false;
                        i16 = size;
                        gridLayoutManager.p1(i16, z10 ? 1 : 0);
                        fVar.f24558n0 = z10;
                        return Unit.f21786a;
                    }
                }
                z10 = false;
                fVar.f24558n0 = z10;
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: CouponListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<o1, Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f24564b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(View view) {
            super(1);
            this.f24564b = view;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            f fVar = f.this;
            Fragment z10 = fVar.t().z("barcode_dialog");
            if (z10 != null) {
                ((n) z10).s0();
            }
            Snackbar i10 = Snackbar.i(this.f24564b, fVar.y(R.string.text_made_coupon_redeemed), 0);
            Intrinsics.checkNotNullExpressionValue(i10, "make(...)");
            Intrinsics.checkNotNullParameter(i10, "<this>");
            ((TextView) i10.f9442i.findViewById(R.id.snackbar_action)).setAllCaps(false);
            i10.j(R.string.text_ok, new f4.d(i10, 7));
            i10.l();
            return Unit.f21786a;
        }
    }

    /* compiled from: CouponListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<Pair<? extends Integer, ? extends a.b>, Unit> {
        public e() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0087  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00a9  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0089  */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Unit invoke(Pair<? extends Integer, ? extends a.b> pair) {
            View B;
            ConstraintLayout constraintLayout;
            float f10;
            int i10;
            boolean z10;
            int i11;
            Pair<? extends Integer, ? extends a.b> pair2 = pair;
            int intValue = ((Number) pair2.f21784a).intValue();
            a.b bVar = (a.b) pair2.f21785b;
            a aVar = f.f24549p0;
            f fVar = f.this;
            if (intValue == -1) {
                fVar.getClass();
            } else {
                RecyclerView.n layoutManager = fVar.s0().D.getLayoutManager();
                if (layoutManager != null && (B = layoutManager.B(intValue)) != null && (constraintLayout = (ConstraintLayout) B.findViewById(R.id.coupon_container)) != null) {
                    if (bVar.f21426j) {
                        f10 = 0.4f;
                    } else {
                        f10 = 1.0f;
                    }
                    androidx.constraintlayout.widget.c cVar = fVar.f24557m0;
                    cVar.g(R.id.coupon_image).f2878b.f2943c = f10;
                    boolean z11 = true;
                    int i12 = 8;
                    if (!(!bVar.f21425i.contains(a.EnumC0273a.STORE))) {
                        w wVar = fVar.f24554j0;
                        if (wVar != null) {
                            if (!lj.g.b(wVar.D)) {
                                i10 = 0;
                                cVar.g(R.id.coupon_use).f2878b.f2941a = i10;
                                if (bVar.f21422e.length() <= 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (!z10 && bVar.f21428l) {
                                    i11 = 0;
                                } else {
                                    i11 = 8;
                                }
                                cVar.g(R.id.comment_available_store_title).f2878b.f2941a = i11;
                                if (bVar.a().length() <= 0) {
                                    z11 = false;
                                }
                                if (z11 && bVar.f21428l) {
                                    i12 = 0;
                                }
                                cVar.g(R.id.comment_description_title).f2878b.f2941a = i12;
                                a0.a(constraintLayout, null);
                                cVar.a(constraintLayout);
                            }
                        } else {
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                    }
                    i10 = 8;
                    cVar.g(R.id.coupon_use).f2878b.f2941a = i10;
                    if (bVar.f21422e.length() <= 0) {
                    }
                    if (!z10) {
                    }
                    i11 = 8;
                    cVar.g(R.id.comment_available_store_title).f2878b.f2941a = i11;
                    if (bVar.a().length() <= 0) {
                    }
                    if (z11) {
                        i12 = 0;
                    }
                    cVar.g(R.id.comment_description_title).f2878b.f2941a = i12;
                    a0.a(constraintLayout, null);
                    cVar.a(constraintLayout);
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: CouponListFragment.kt */
    /* renamed from: nn.f$f, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0331f extends ms.j implements Function1<d9.h, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ nn.h f24566a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0331f(nn.h hVar) {
            super(1);
            this.f24566a = hVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(d9.h hVar) {
            if (hVar instanceof m) {
                nn.h hVar2 = this.f24566a;
                if (hVar2.f24578i == null) {
                    l lVar = hVar2.f24574d;
                    if (lVar != null) {
                        b0 b0Var = hVar2.h;
                        lVar.D(b0Var, true);
                        l lVar2 = hVar2.f24573c;
                        if (lVar2 != null) {
                            lVar2.D(b0Var, true);
                            l lVar3 = hVar2.f24575e;
                            if (lVar3 != null) {
                                lVar3.D(b0Var, true);
                                l lVar4 = hVar2.f24576f;
                                if (lVar4 != null) {
                                    lVar4.A();
                                    l lVar5 = hVar2.f24577g;
                                    if (lVar5 != null) {
                                        lVar5.C(new i());
                                    } else {
                                        Intrinsics.k("placeholderSection");
                                        throw null;
                                    }
                                } else {
                                    Intrinsics.k("errorSection");
                                    throw null;
                                }
                            } else {
                                Intrinsics.k("onlineSection");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("storeSection");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("storeAndOnlineSection");
                        throw null;
                    }
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: CouponListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g extends ms.j implements Function1<gk.n, Unit> {
        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(gk.n nVar) {
            gk.n it = nVar;
            Intrinsics.checkNotNullParameter(it, "it");
            a aVar = f.f24549p0;
            f fVar = f.this;
            View view = fVar.s0().f15082e;
            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
            w wVar = fVar.f24554j0;
            if (wVar != null) {
                i1 i1Var = fVar.f24551f0;
                if (i1Var != null) {
                    o.i(fVar, it, view, wVar, i1Var, 0, false, 48);
                    return Unit.f21786a;
                }
                Intrinsics.k("networkStateObserver");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: CouponListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h extends ms.j implements Function1<Boolean, Unit> {
        public h() {
            super(1);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
        
            if (lj.i.h(lj.i.a(r5)) == true) goto L15;
         */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Unit invoke(Boolean bool) {
            boolean z10;
            Boolean bool2 = bool;
            Intrinsics.c(bool2);
            boolean booleanValue = bool2.booleanValue();
            f fVar = f.this;
            if (booleanValue) {
                w wVar = fVar.f24554j0;
                if (wVar != null) {
                    wVar.f20382p.y2();
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            } else {
                Context u = fVar.u();
                if (u != null) {
                    z10 = true;
                }
                z10 = false;
                if (z10) {
                    fn.a aVar = fVar.f24553i0;
                    if (aVar != null) {
                        aVar.m(fVar, 42);
                    } else {
                        Intrinsics.k("navigator");
                        throw null;
                    }
                } else {
                    vt.a.f33658a.g("Login screen has not been opened because no network available.", new Object[0]);
                }
            }
            return Unit.f21786a;
        }
    }

    static {
        ms.l lVar = new ms.l(f.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentCouponListBinding;");
        ms.z.f23717a.getClass();
        f24550q0 = new ts.h[]{lVar};
        f24549p0 = new a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void I(int i10, int i11, Intent intent) {
        boolean l10;
        boolean z10 = false;
        if (i10 == 42 && i11 == -1) {
            View view = s0().f15082e;
            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
            String text = y(R.string.text_login_complete);
            Intrinsics.checkNotNullExpressionValue(text, "getString(...)");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(text, "text");
            Snackbar i12 = Snackbar.i(view, text, -1);
            Intrinsics.checkNotNullExpressionValue(i12, "make(...)");
            Intrinsics.checkNotNullParameter(i12, "<this>");
            ((TextView) i12.f9442i.findViewById(R.id.snackbar_action)).setAllCaps(false);
            i12.l();
            w wVar = this.f24554j0;
            if (wVar != null) {
                wVar.f20382p.M();
                return;
            } else {
                Intrinsics.k("viewModel");
                throw null;
            }
        }
        v f02 = f0();
        Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
        wi.a b9 = o.b(this);
        if (b9 != null) {
            Intrinsics.checkNotNullParameter(b9, "<this>");
            List<? extends Fragment> list = b9.f34270c;
            if (list != null) {
                if (list.size() == 1 && (list.get(0) instanceof ep.b)) {
                    l10 = true;
                } else {
                    l10 = false;
                }
            } else {
                l10 = b9.l();
            }
            if (l10) {
                z10 = true;
            }
        }
        if (z10) {
            f02.finish();
        } else if (b9 != null) {
            b9.f34280n.d(b9.f34271d);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        l0();
        r0.b bVar = this.f24552h0;
        if (bVar != null) {
            this.f24554j0 = (w) new r0(this, bVar).a(w.class);
            r0.b bVar2 = this.f24552h0;
            if (bVar2 != null) {
                v f02 = f0();
                this.f24555k0 = (rk.d) a2.p.e(f02, "requireActivity(...)", f02, bVar2, rk.d.class);
                return;
            } else {
                Intrinsics.k("viewModelFactory");
                throw null;
            }
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        super.K(bundle);
        Context u = u();
        androidx.constraintlayout.widget.c cVar = this.f24557m0;
        cVar.h(u, R.layout.cell_coupon_detail);
        cVar.g(R.id.coupon_expiration_hint_icon).f2880d.f2897b = 0;
        cVar.g(R.id.coupon_expiration_hint_icon).f2880d.f2899c = 0;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = ul.G;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        ul ulVar = (ul) h1.v.Y(inflater, R.layout.fragment_coupon_list, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(ulVar, "inflate(...)");
        this.f24556l0.b(this, f24550q0[0], ulVar);
        ul s02 = s0();
        w wVar = this.f24554j0;
        if (wVar != null) {
            s02.o0(wVar);
            ul s03 = s0();
            rk.d dVar = this.f24555k0;
            if (dVar != null) {
                s03.n0(dVar);
                o.f(this).setSupportActionBar(s0().E);
                s0().E.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
                View view = s0().f15082e;
                Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                return view;
            }
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f24559o0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean S(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            o.f(this).onBackPressed();
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void T() {
        this.M = true;
        rk.d dVar = this.f24555k0;
        if (dVar != null) {
            dVar.t(-1);
        } else {
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void V() {
        this.M = true;
        rk.d dVar = this.f24555k0;
        if (dVar != null) {
            dVar.t(1);
        } else {
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        hr.l a10;
        Intrinsics.checkNotNullParameter(view, "view");
        nn.h hVar = new nn.h();
        RecyclerView recyclerView = s0().D;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "couponList");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Resources resources = recyclerView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        hVar.f24572b = resources;
        if (resources != null) {
            recyclerView.h(new h.a((int) resources.getDimension(R.dimen.m_spacing)));
            gp.e<gp.h> eVar = hVar.f24571a;
            recyclerView.setAdapter(eVar);
            recyclerView.getContext();
            Resources resources2 = hVar.f24572b;
            if (resources2 != null) {
                GridLayoutManager gridLayoutManager = new GridLayoutManager(resources2.getInteger(R.integer.coupon_list_column_num));
                gridLayoutManager.S = eVar.f14959i;
                recyclerView.setLayoutManager(gridLayoutManager);
                Resources resources3 = hVar.f24572b;
                if (resources3 != null) {
                    String string = resources3.getString(R.string.text_retail_and_online_store_coupon);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    hVar.f24574d = nn.h.a(string);
                    Resources resources4 = hVar.f24572b;
                    if (resources4 != null) {
                        String string2 = resources4.getString(R.string.text_retailstore_coupon);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        hVar.f24573c = nn.h.a(string2);
                        Resources resources5 = hVar.f24572b;
                        if (resources5 != null) {
                            String string3 = resources5.getString(R.string.text_onlinestore_coupon);
                            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                            hVar.f24575e = nn.h.a(string3);
                            hVar.f24576f = new l();
                            l lVar = new l();
                            hVar.f24577g = lVar;
                            l[] lVarArr = new l[5];
                            l lVar2 = hVar.f24574d;
                            if (lVar2 != null) {
                                lVarArr[0] = lVar2;
                                l lVar3 = hVar.f24573c;
                                if (lVar3 != null) {
                                    lVarArr[1] = lVar3;
                                    l lVar4 = hVar.f24575e;
                                    if (lVar4 != null) {
                                        lVarArr[2] = lVar4;
                                        l lVar5 = hVar.f24576f;
                                        if (lVar5 != null) {
                                            lVarArr[3] = lVar5;
                                            lVarArr[4] = lVar;
                                            eVar.E(p.e(lVarArr));
                                            Context context = recyclerView.getContext();
                                            hVar.f24579j.h(context, R.layout.cell_coupon_detail);
                                            hVar.f24580k.h(context, R.layout.cell_coupon);
                                            r rVar = this.g0;
                                            if (rVar != null) {
                                                k a11 = rVar.a();
                                                xq.a aVar = this.f24559o0;
                                                or.a.a(a11, aVar);
                                                w wVar = this.f24554j0;
                                                if (wVar != null) {
                                                    a.b bVar = wVar.f29714f;
                                                    bVar.h(new jk.r(bVar, wVar));
                                                    jk.e eVar2 = wVar.f20382p;
                                                    wq.j<Boolean> R1 = eVar2.R1();
                                                    x s22 = eVar2.s2(false);
                                                    s sVar = new s(wVar);
                                                    s22.getClass();
                                                    wq.j f10 = wq.j.f(R1, new f0(s22, sVar), rg.b.f29682d);
                                                    wq.o oVar = wVar.f20386t;
                                                    s0 x10 = f10.x(oVar);
                                                    wq.o oVar2 = wVar.f20385s;
                                                    h0 r10 = x10.r(oVar2);
                                                    Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                                    k h10 = or.c.h(r10, null, null, new t(wVar), 3);
                                                    xq.a aVar2 = wVar.f29715i;
                                                    or.a.a(h10, aVar2);
                                                    xq.b m4 = eVar2.b3().m();
                                                    Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
                                                    or.a.a(m4, aVar2);
                                                    h0 r11 = wq.j.f(eVar2.j(), wVar.f20384r.I(), mp.t.f23558d0).x(oVar).r(oVar2);
                                                    Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                                    or.a.a(or.c.h(r11, u.f20380a, null, new jk.v(wVar), 2), aVar2);
                                                    w wVar2 = this.f24554j0;
                                                    if (wVar2 != null) {
                                                        r rVar2 = this.g0;
                                                        if (rVar2 != null) {
                                                            a10 = an.p.a(wVar2.f20389x, rVar2, an.s.f1595a);
                                                            h0 r12 = a10.h(200L, TimeUnit.MILLISECONDS).r(vq.b.a());
                                                            Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                                                            or.a.a(or.c.h(r12, null, null, new b(), 3), aVar);
                                                            w wVar3 = this.f24554j0;
                                                            if (wVar3 != null) {
                                                                h0 r13 = wVar3.f20388w.r(vq.b.a());
                                                                Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
                                                                or.a.a(or.c.h(r13, null, null, new c(hVar, this), 3), aVar);
                                                                w wVar4 = this.f24554j0;
                                                                if (wVar4 != null) {
                                                                    h0 r14 = wVar4.f20390y.r(vq.b.a());
                                                                    Intrinsics.checkNotNullExpressionValue(r14, "observeOn(...)");
                                                                    or.a.a(or.c.h(r14, null, null, new d(view), 3), aVar);
                                                                    w wVar5 = this.f24554j0;
                                                                    if (wVar5 != null) {
                                                                        h0 r15 = wVar5.f20391z.r(vq.b.a());
                                                                        Intrinsics.checkNotNullExpressionValue(r15, "observeOn(...)");
                                                                        or.a.a(or.c.h(r15, null, null, new e(), 3), aVar);
                                                                        w wVar6 = this.f24554j0;
                                                                        if (wVar6 != null) {
                                                                            or.a.a(or.c.h(wVar6.C, null, null, new C0331f(hVar), 3), aVar);
                                                                            w wVar7 = this.f24554j0;
                                                                            if (wVar7 != null) {
                                                                                or.a.a(or.c.h(a0.a.h(wVar7.s(), "observeOn(...)"), null, null, new g(), 3), aVar);
                                                                                w wVar8 = this.f24554j0;
                                                                                if (wVar8 != null) {
                                                                                    h0 r16 = wVar8.u.r(vq.b.a());
                                                                                    Intrinsics.checkNotNullExpressionValue(r16, "observeOn(...)");
                                                                                    or.a.a(or.c.h(r16, null, null, new h(), 3), aVar);
                                                                                    return;
                                                                                }
                                                                                Intrinsics.k("viewModel");
                                                                                throw null;
                                                                            }
                                                                            Intrinsics.k("viewModel");
                                                                            throw null;
                                                                        }
                                                                        Intrinsics.k("viewModel");
                                                                        throw null;
                                                                    }
                                                                    Intrinsics.k("viewModel");
                                                                    throw null;
                                                                }
                                                                Intrinsics.k("viewModel");
                                                                throw null;
                                                            }
                                                            Intrinsics.k("viewModel");
                                                            throw null;
                                                        }
                                                        Intrinsics.k("doubleClickPreventer");
                                                        throw null;
                                                    }
                                                    Intrinsics.k("viewModel");
                                                    throw null;
                                                }
                                                Intrinsics.k("viewModel");
                                                throw null;
                                            }
                                            Intrinsics.k("doubleClickPreventer");
                                            throw null;
                                        }
                                        Intrinsics.k("errorSection");
                                        throw null;
                                    }
                                    Intrinsics.k("onlineSection");
                                    throw null;
                                }
                                Intrinsics.k("storeSection");
                                throw null;
                            }
                            Intrinsics.k("storeAndOnlineSection");
                            throw null;
                        }
                        Intrinsics.k("resources");
                        throw null;
                    }
                    Intrinsics.k("resources");
                    throw null;
                }
                Intrinsics.k("resources");
                throw null;
            }
            Intrinsics.k("resources");
            throw null;
        }
        Intrinsics.k("resources");
        throw null;
    }

    @Override // jj.je0
    public final boolean b() {
        return true;
    }

    @Override // jj.je0
    public final boolean e() {
        return true;
    }

    @Override // jj.je0
    public final String m() {
        return null;
    }

    @Override // jj.je0
    public final String n() {
        return null;
    }

    public final ul s0() {
        return (ul) this.f24556l0.a(this, f24550q0[0]);
    }
}
