package qo;

import am.e;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import ij.oo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import jj.ie0;
import jj.je0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SingleFilterFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class h1 extends Fragment implements ie0, je0 {

    /* renamed from: n0, reason: collision with root package name */
    public static final /* synthetic */ int f28684n0 = 0;

    /* renamed from: f0, reason: collision with root package name */
    public fn.a f28685f0;
    public r0.b g0;

    /* renamed from: h0, reason: collision with root package name */
    public q8.a1 f28686h0;

    /* renamed from: i0, reason: collision with root package name */
    public dm.y f28687i0;

    /* renamed from: j0, reason: collision with root package name */
    public an.s1 f28688j0;

    /* renamed from: k0, reason: collision with root package name */
    public oo f28689k0;

    /* renamed from: l0, reason: collision with root package name */
    @NotNull
    public final gp.e<gp.h> f28690l0 = new gp.e<>();

    /* renamed from: m0, reason: collision with root package name */
    @NotNull
    public final xq.a f28691m0 = new xq.a();

    /* compiled from: SingleFilterFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        @NotNull
        public static h1 a(@NotNull em.b filterSectionType, boolean z10, boolean z11) {
            Intrinsics.checkNotNullParameter(filterSectionType, "filterSectionType");
            h1 h1Var = new h1();
            Bundle bundle = new Bundle();
            bundle.putSerializable("filter_section_type", filterSectionType);
            bundle.putBoolean("from_text_search", z10);
            bundle.putBoolean("from_target_key_search", z11);
            h1Var.k0(bundle);
            return h1Var;
        }
    }

    /* compiled from: SingleFilterFragment.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28692a;

        static {
            int[] iArr = new int[em.b.values().length];
            try {
                iArr[em.b.STORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[em.b.SIZE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[em.b.COLOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[em.b.TAXONOMY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[em.b.PRICE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[em.b.OTHER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f28692a = iArr;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.g0;
        if (bVar != null) {
            this.f28687i0 = (dm.y) new androidx.lifecycle.r0(this, bVar).a(dm.y.class);
            q8.a1 a1Var = this.f28686h0;
            if (a1Var != null) {
                this.f28688j0 = lj.l0.a(a1Var);
                return;
            } else {
                Intrinsics.k("regionPreferences");
                throw null;
            }
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Collection collection;
        Collection collection2;
        Collection collection3;
        Collection collection4;
        androidx.lifecycle.p0 b9;
        c0 x0Var;
        List list;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = oo.L;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        oo ooVar = (oo) h1.v.Y(inflater, R.layout.fragment_single_filter, null, false, null);
        Intrinsics.checkNotNullExpressionValue(ooVar, "inflate(...)");
        this.f28689k0 = ooVar;
        if (ooVar != null) {
            dm.y yVar = this.f28687i0;
            if (yVar != null) {
                ooVar.p0(yVar);
                oo ooVar2 = this.f28689k0;
                if (ooVar2 != null) {
                    ooVar2.o0(s0());
                    oo ooVar3 = this.f28689k0;
                    if (ooVar3 != null) {
                        ooVar3.n0(v0());
                        dm.y yVar2 = this.f28687i0;
                        if (yVar2 != null) {
                            yVar2.S = v0().f38793z.f15070b;
                            dm.y yVar3 = this.f28687i0;
                            if (yVar3 != null) {
                                yVar3.T = v0().A.f15070b;
                                dm.y yVar4 = this.f28687i0;
                                if (yVar4 != null) {
                                    ArrayList arrayList = yVar4.U;
                                    Collection collection5 = (List) v0().C.f15070b;
                                    if (collection5 == null) {
                                        collection = zr.b0.f39229a;
                                    } else {
                                        collection = collection5;
                                    }
                                    arrayList.addAll(collection);
                                    dm.y yVar5 = this.f28687i0;
                                    if (yVar5 != null) {
                                        ArrayList arrayList2 = yVar5.V;
                                        Collection collection6 = (List) v0().B.f15070b;
                                        if (collection6 == null) {
                                            collection2 = zr.b0.f39229a;
                                        } else {
                                            collection2 = collection6;
                                        }
                                        arrayList2.addAll(collection2);
                                        dm.y yVar6 = this.f28687i0;
                                        if (yVar6 != null) {
                                            yVar6.B(v0().E.f15070b);
                                            dm.y yVar7 = this.f28687i0;
                                            if (yVar7 != null) {
                                                yVar7.A(v0().F.f15070b);
                                                dm.y yVar8 = this.f28687i0;
                                                if (yVar8 != null) {
                                                    yVar8.f12112h0 = v0().G.f15070b;
                                                    dm.y yVar9 = this.f28687i0;
                                                    if (yVar9 != null) {
                                                        ArrayList arrayList3 = yVar9.X;
                                                        Collection collection7 = (List) v0().D.f15070b;
                                                        if (collection7 == null) {
                                                            collection3 = zr.b0.f39229a;
                                                        } else {
                                                            collection3 = collection7;
                                                        }
                                                        arrayList3.addAll(collection3);
                                                        dm.y yVar10 = this.f28687i0;
                                                        if (yVar10 != null) {
                                                            ArrayList arrayList4 = yVar10.W;
                                                            Collection collection8 = (List) v0().H.f15070b;
                                                            if (collection8 == null) {
                                                                collection4 = zr.b0.f39229a;
                                                            } else {
                                                                collection4 = collection8;
                                                            }
                                                            arrayList4.addAll(collection4);
                                                            oo ooVar4 = this.f28689k0;
                                                            if (ooVar4 != null) {
                                                                ooVar4.H();
                                                                em.b s02 = s0();
                                                                r0.b bVar = this.g0;
                                                                if (bVar != null) {
                                                                    String name = s02.name();
                                                                    if (name == null) {
                                                                        b9 = new androidx.lifecycle.r0(this, bVar).a(dm.w.class);
                                                                    } else {
                                                                        b9 = new androidx.lifecycle.r0(this, bVar).b(dm.w.class, name);
                                                                    }
                                                                    dm.w wVar = (dm.w) b9;
                                                                    lj.g.d(wVar.f12101q, y(s02.getTitle()));
                                                                    dm.y yVar11 = this.f28687i0;
                                                                    if (yVar11 != null) {
                                                                        yVar11.y(s02, wVar);
                                                                        em.b s03 = s0();
                                                                        int[] iArr = b.f28692a;
                                                                        switch (iArr[s03.ordinal()]) {
                                                                            case 1:
                                                                                dm.y yVar12 = this.f28687i0;
                                                                                if (yVar12 != null) {
                                                                                    x0Var = new x0(yVar12, wVar, false);
                                                                                    break;
                                                                                } else {
                                                                                    Intrinsics.k("searchFilterViewModel");
                                                                                    throw null;
                                                                                }
                                                                            case 2:
                                                                                x0Var = new w0(wVar, false);
                                                                                break;
                                                                            case 3:
                                                                                x0Var = new g0(wVar, false);
                                                                                break;
                                                                            case 4:
                                                                                dm.y yVar13 = this.f28687i0;
                                                                                if (yVar13 != null) {
                                                                                    x0Var = new g1(wVar, yVar13, em.c.GENDER, false);
                                                                                    break;
                                                                                } else {
                                                                                    Intrinsics.k("searchFilterViewModel");
                                                                                    throw null;
                                                                                }
                                                                            case 5:
                                                                                dm.y yVar14 = this.f28687i0;
                                                                                if (yVar14 != null) {
                                                                                    am.e eVar = v0().f38755d0;
                                                                                    if (eVar == null || (list = eVar.f1237e) == null) {
                                                                                        list = zr.b0.f39229a;
                                                                                    }
                                                                                    List list2 = list;
                                                                                    an.s1 s1Var = this.f28688j0;
                                                                                    if (s1Var != null) {
                                                                                        x0Var = new t0(wVar, yVar14, list2, s1Var, false);
                                                                                        break;
                                                                                    } else {
                                                                                        Intrinsics.k("region");
                                                                                        throw null;
                                                                                    }
                                                                                } else {
                                                                                    Intrinsics.k("searchFilterViewModel");
                                                                                    throw null;
                                                                                }
                                                                                break;
                                                                            case 6:
                                                                                x0Var = new j0(wVar, false);
                                                                                break;
                                                                            default:
                                                                                throw new NoWhenBranchMatchedException();
                                                                        }
                                                                        gp.e<gp.h> eVar2 = this.f28690l0;
                                                                        eVar2.D(x0Var);
                                                                        oo ooVar5 = this.f28689k0;
                                                                        if (ooVar5 != null) {
                                                                            ooVar5.G.setAdapter(eVar2);
                                                                            dm.y yVar15 = this.f28687i0;
                                                                            if (yVar15 != null) {
                                                                                yVar15.M = s0();
                                                                                if (v0() instanceof zl.n) {
                                                                                    zl.n nVar = (zl.n) v0();
                                                                                    dm.y yVar16 = this.f28687i0;
                                                                                    if (yVar16 != null) {
                                                                                        dm.y.C(yVar16, u0(), nVar.f38755d0, nVar.e0, nVar.t1, null, null, null, nVar, nVar.f38749a0, 112);
                                                                                    } else {
                                                                                        Intrinsics.k("searchFilterViewModel");
                                                                                        throw null;
                                                                                    }
                                                                                } else {
                                                                                    zl.c cVar = (zl.c) v0();
                                                                                    dm.y yVar17 = this.f28687i0;
                                                                                    if (yVar17 != null) {
                                                                                        dm.y.C(yVar17, u0(), cVar.f38755d0, cVar.e0, null, cVar.b0(), cVar.A1, null, cVar, cVar.f38749a0, 72);
                                                                                    } else {
                                                                                        Intrinsics.k("searchFilterViewModel");
                                                                                        throw null;
                                                                                    }
                                                                                }
                                                                                if (s0() == em.b.STORE) {
                                                                                    h1.o<e.g> oVar = v0().f38793z;
                                                                                    oVar.h(new y1(oVar, this));
                                                                                    h1.o<e.c> oVar2 = v0().A;
                                                                                    oVar2.h(new z1(oVar2, this));
                                                                                }
                                                                                int i11 = iArr[s0().ordinal()];
                                                                                xq.a aVar = this.f28691m0;
                                                                                switch (i11) {
                                                                                    case 1:
                                                                                        dm.y yVar18 = this.f28687i0;
                                                                                        if (yVar18 != null) {
                                                                                            or.a.a(or.c.h(a0.a.h(w0(yVar18.B, em.c.STORE), "observeOn(...)"), null, null, new p1(x0Var), 3), aVar);
                                                                                            dm.y yVar19 = this.f28687i0;
                                                                                            if (yVar19 != null) {
                                                                                                or.a.a(or.c.h(a0.a.h(w0(yVar19.C, em.c.INVENTORY_CONDITION), "observeOn(...)"), null, null, new q1(x0Var), 3), aVar);
                                                                                                dm.y yVar20 = this.f28687i0;
                                                                                                if (yVar20 != null) {
                                                                                                    or.a.a(or.c.h(yVar20.f12113i0, null, null, new r1(this), 3), aVar);
                                                                                                    break;
                                                                                                } else {
                                                                                                    Intrinsics.k("searchFilterViewModel");
                                                                                                    throw null;
                                                                                                }
                                                                                            } else {
                                                                                                Intrinsics.k("searchFilterViewModel");
                                                                                                throw null;
                                                                                            }
                                                                                        } else {
                                                                                            Intrinsics.k("searchFilterViewModel");
                                                                                            throw null;
                                                                                        }
                                                                                    case 2:
                                                                                        dm.y yVar21 = this.f28687i0;
                                                                                        if (yVar21 != null) {
                                                                                            or.a.a(or.c.h(a0.a.h(w0(yVar21.E, em.c.SIZE), "observeOn(...)"), null, null, new s1(x0Var, this), 3), aVar);
                                                                                            break;
                                                                                        } else {
                                                                                            Intrinsics.k("searchFilterViewModel");
                                                                                            throw null;
                                                                                        }
                                                                                    case 3:
                                                                                        dm.y yVar22 = this.f28687i0;
                                                                                        if (yVar22 != null) {
                                                                                            hr.f0 f0Var = new hr.f0(w0(yVar22.D, em.c.COLOR).r(vq.b.a()), new t1(this));
                                                                                            Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
                                                                                            or.a.a(or.c.h(f0Var, null, null, new u1(x0Var), 3), aVar);
                                                                                            break;
                                                                                        } else {
                                                                                            Intrinsics.k("searchFilterViewModel");
                                                                                            throw null;
                                                                                        }
                                                                                    case 4:
                                                                                        dm.y yVar23 = this.f28687i0;
                                                                                        if (yVar23 != null) {
                                                                                            or.a.a(or.c.h(a0.a.h(w0(yVar23.F, em.c.GENDER), "observeOn(...)"), null, null, new v1(x0Var, this), 3), aVar);
                                                                                            dm.y yVar24 = this.f28687i0;
                                                                                            if (yVar24 != null) {
                                                                                                or.a.a(or.c.h(a0.a.h(w0(yVar24.G, em.c.CATEGORY), "observeOn(...)"), null, null, new w1(x0Var, this), 3), aVar);
                                                                                                dm.y yVar25 = this.f28687i0;
                                                                                                if (yVar25 != null) {
                                                                                                    or.a.a(or.c.h(a0.a.h(w0(yVar25.H, em.c.SUBCATEGORY), "observeOn(...)"), null, null, new x1(x0Var, this), 3), aVar);
                                                                                                    break;
                                                                                                } else {
                                                                                                    Intrinsics.k("searchFilterViewModel");
                                                                                                    throw null;
                                                                                                }
                                                                                            } else {
                                                                                                Intrinsics.k("searchFilterViewModel");
                                                                                                throw null;
                                                                                            }
                                                                                        } else {
                                                                                            Intrinsics.k("searchFilterViewModel");
                                                                                            throw null;
                                                                                        }
                                                                                    case 5:
                                                                                        dm.y yVar26 = this.f28687i0;
                                                                                        if (yVar26 != null) {
                                                                                            or.a.a(or.c.h(a0.a.h(w0(yVar26.J, em.c.PRICE), "observeOn(...)"), null, null, new m1(x0Var), 3), aVar);
                                                                                            break;
                                                                                        } else {
                                                                                            Intrinsics.k("searchFilterViewModel");
                                                                                            throw null;
                                                                                        }
                                                                                    case 6:
                                                                                        dm.y yVar27 = this.f28687i0;
                                                                                        if (yVar27 != null) {
                                                                                            hr.f0 f0Var2 = new hr.f0(w0(yVar27.I, em.c.OTHER).r(vq.b.a()), new n1(this));
                                                                                            Intrinsics.checkNotNullExpressionValue(f0Var2, "map(...)");
                                                                                            or.a.a(or.c.h(f0Var2, null, null, new o1(x0Var), 3), aVar);
                                                                                            break;
                                                                                        } else {
                                                                                            Intrinsics.k("searchFilterViewModel");
                                                                                            throw null;
                                                                                        }
                                                                                }
                                                                                dm.y yVar28 = this.f28687i0;
                                                                                if (yVar28 != null) {
                                                                                    hr.h0 r10 = yVar28.f12120w.r(vq.b.a());
                                                                                    Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                                                                    or.a.a(or.c.h(r10, null, null, new j1(this), 3), aVar);
                                                                                    dm.y yVar29 = this.f28687i0;
                                                                                    if (yVar29 != null) {
                                                                                        or.a.a(or.c.h(yVar29.f12108b0, null, null, new k1(this), 3), aVar);
                                                                                        dm.y yVar30 = this.f28687i0;
                                                                                        if (yVar30 != null) {
                                                                                            hr.h0 r11 = yVar30.K.r(vq.b.a());
                                                                                            Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                                                                            or.a.a(or.c.h(r11, null, null, new l1(this), 3), aVar);
                                                                                            dm.y yVar31 = this.f28687i0;
                                                                                            if (yVar31 != null) {
                                                                                                or.a.a(or.c.h(a0.a.h(yVar31.s(), "observeOn(...)"), null, null, i1.f28696a, 3), aVar);
                                                                                                dm.y yVar32 = this.f28687i0;
                                                                                                if (yVar32 != null) {
                                                                                                    yVar32.J();
                                                                                                    oo ooVar6 = this.f28689k0;
                                                                                                    if (ooVar6 != null) {
                                                                                                        return ooVar6.f15082e;
                                                                                                    }
                                                                                                    Intrinsics.k("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                Intrinsics.k("searchFilterViewModel");
                                                                                                throw null;
                                                                                            }
                                                                                            Intrinsics.k("searchFilterViewModel");
                                                                                            throw null;
                                                                                        }
                                                                                        Intrinsics.k("searchFilterViewModel");
                                                                                        throw null;
                                                                                    }
                                                                                    Intrinsics.k("searchFilterViewModel");
                                                                                    throw null;
                                                                                }
                                                                                Intrinsics.k("searchFilterViewModel");
                                                                                throw null;
                                                                            }
                                                                            Intrinsics.k("searchFilterViewModel");
                                                                            throw null;
                                                                        }
                                                                        Intrinsics.k("binding");
                                                                        throw null;
                                                                    }
                                                                    Intrinsics.k("searchFilterViewModel");
                                                                    throw null;
                                                                }
                                                                Intrinsics.k("viewModelFactory");
                                                                throw null;
                                                            }
                                                            Intrinsics.k("binding");
                                                            throw null;
                                                        }
                                                        Intrinsics.k("searchFilterViewModel");
                                                        throw null;
                                                    }
                                                    Intrinsics.k("searchFilterViewModel");
                                                    throw null;
                                                }
                                                Intrinsics.k("searchFilterViewModel");
                                                throw null;
                                            }
                                            Intrinsics.k("searchFilterViewModel");
                                            throw null;
                                        }
                                        Intrinsics.k("searchFilterViewModel");
                                        throw null;
                                    }
                                    Intrinsics.k("searchFilterViewModel");
                                    throw null;
                                }
                                Intrinsics.k("searchFilterViewModel");
                                throw null;
                            }
                            Intrinsics.k("searchFilterViewModel");
                            throw null;
                        }
                        Intrinsics.k("searchFilterViewModel");
                        throw null;
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                Intrinsics.k("binding");
                throw null;
            }
            Intrinsics.k("searchFilterViewModel");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f28691m0.d();
        this.M = true;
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

    public final em.b s0() {
        Serializable serializable;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            serializable = bundle.getSerializable("filter_section_type");
        } else {
            serializable = null;
        }
        if (serializable != null) {
            return (em.b) serializable;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public final boolean t0() {
        Boolean bool;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            bool = Boolean.valueOf(bundle.getBoolean("from_target_key_search"));
        } else {
            bool = null;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public final boolean u0() {
        Boolean bool;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            bool = Boolean.valueOf(bundle.getBoolean("from_text_search"));
        } else {
            bool = null;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public final zl.m1 v0() {
        if (u0()) {
            r0.b bVar = this.g0;
            if (bVar != null) {
                Fragment h02 = h0();
                Intrinsics.checkNotNullExpressionValue(h02, "requireParentFragment(...)");
                androidx.lifecycle.p0 a10 = new androidx.lifecycle.r0(h02, bVar).a(zl.n.class);
                Intrinsics.d(a10, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.productlist.KeywordProductListViewModel");
                return (zl.n) a10;
            }
            Intrinsics.k("viewModelFactory");
            throw null;
        }
        r0.b bVar2 = this.g0;
        if (bVar2 != null) {
            Fragment h03 = h0();
            Intrinsics.checkNotNullExpressionValue(h03, "requireParentFragment(...)");
            androidx.lifecycle.p0 a11 = new androidx.lifecycle.r0(h03, bVar2).a(zl.c.class);
            Intrinsics.d(a11, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.productlist.CategoryProductListViewModel");
            return (zl.c) a11;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    public final hr.f0 w0(tr.a source1, em.c cVar) {
        dm.y yVar = this.f28687i0;
        if (yVar != null) {
            a2 a2Var = new a2(cVar);
            tr.b<em.b> bVar = yVar.L;
            bVar.getClass();
            hr.s source2 = new hr.s(bVar, a2Var);
            Intrinsics.checkNotNullExpressionValue(source2, "filter(...)");
            Intrinsics.checkNotNullParameter(source1, "source1");
            Intrinsics.checkNotNullParameter(source2, "source2");
            wq.j f10 = wq.j.f(source1, source2, or.b.f26907a);
            Intrinsics.checkNotNullExpressionValue(f10, "Observable.combineLatest…> { t1, t2 -> t1 to t2 })");
            yq.j jVar = b2.f28641a;
            f10.getClass();
            hr.f0 f0Var = new hr.f0(f10, jVar);
            Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
            return f0Var;
        }
        Intrinsics.k("searchFilterViewModel");
        throw null;
    }
}
