package po;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import em.e;
import ij.mo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;

/* compiled from: SearchSuggestionFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class u extends Fragment implements ie0 {

    /* renamed from: l0, reason: collision with root package name */
    public static final /* synthetic */ int f27888l0 = 0;

    /* renamed from: f0, reason: collision with root package name */
    public t f27889f0;

    @NotNull
    public final xq.a g0 = new xq.a();

    /* renamed from: h0, reason: collision with root package name */
    @NotNull
    public final gp.l f27890h0 = new gp.l();

    /* renamed from: i0, reason: collision with root package name */
    public r0.b f27891i0;

    /* renamed from: j0, reason: collision with root package name */
    public dm.q f27892j0;

    /* renamed from: k0, reason: collision with root package name */
    public mo f27893k0;

    /* compiled from: SearchSuggestionFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function1<Pair<? extends Boolean, ? extends em.e>, Unit> {

        /* compiled from: SearchSuggestionFragment.kt */
        /* renamed from: po.u$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public /* synthetic */ class C0376a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f27895a;

            static {
                int[] iArr = new int[t.values().length];
                try {
                    iArr[t.KEYWORDS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[t.CATEGORY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[t.FEATURES.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f27895a = iArr;
            }
        }

        public a() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends Boolean, ? extends em.e> pair) {
            Pair<? extends Boolean, ? extends em.e> data = pair;
            Intrinsics.checkNotNullParameter(data, "data");
            ArrayList arrayList = new ArrayList();
            em.e eVar = (em.e) data.f21785b;
            u uVar = u.this;
            t tVar = uVar.f27889f0;
            b0 b0Var = null;
            if (tVar != null) {
                int i10 = C0376a.f27895a[tVar.ordinal()];
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 == 3) {
                            u.t0(uVar, arrayList, eVar.f13292c);
                        }
                    } else {
                        u.s0(uVar, arrayList, eVar.f13293d);
                    }
                } else {
                    List<e.d> list = eVar.f13291b;
                    if (lj.h.c(list)) {
                        arrayList.add(new e());
                    } else {
                        if (list != null) {
                            List<e.d> list2 = list;
                            ArrayList arrayList2 = new ArrayList(zr.q.i(list2));
                            for (e.d dVar : list2) {
                                dm.q qVar = uVar.f27892j0;
                                if (qVar != null) {
                                    arrayList2.add(new d(qVar, dVar));
                                } else {
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                            }
                            b0Var = arrayList2;
                        }
                        if (b0Var == null) {
                            b0Var = b0.f39229a;
                        }
                        arrayList.addAll(b0Var);
                    }
                    arrayList.add(new v(t.CATEGORY));
                    u.s0(uVar, arrayList, eVar.f13293d);
                    arrayList.add(new v(t.FEATURES));
                    u.t0(uVar, arrayList, eVar.f13292c);
                }
                gp.l lVar = uVar.f27890h0;
                lVar.s();
                lVar.D(arrayList, true);
                return Unit.f21786a;
            }
            Intrinsics.k("searchType");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void s0(u uVar, ArrayList arrayList, List list) {
        uVar.getClass();
        if (lj.h.c(list)) {
            arrayList.add(new e());
            return;
        }
        b0 b0Var = null;
        if (list != null) {
            List<e.a> list2 = list;
            ArrayList arrayList2 = new ArrayList(zr.q.i(list2));
            for (e.a aVar : list2) {
                dm.q qVar = uVar.f27892j0;
                if (qVar != null) {
                    arrayList2.add(new po.a(qVar, aVar));
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            }
            b0Var = arrayList2;
        }
        if (b0Var == null) {
            b0Var = b0.f39229a;
        }
        arrayList.addAll(b0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void t0(u uVar, ArrayList arrayList, List list) {
        uVar.getClass();
        if (lj.h.c(list)) {
            arrayList.add(new e());
            return;
        }
        b0 b0Var = null;
        if (list != null) {
            List<e.b> list2 = list;
            ArrayList arrayList2 = new ArrayList(zr.q.i(list2));
            for (e.b bVar : list2) {
                dm.q qVar = uVar.f27892j0;
                if (qVar != null) {
                    arrayList2.add(new b(qVar, bVar));
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            }
            b0Var = arrayList2;
        }
        if (b0Var == null) {
            b0Var = b0.f39229a;
        }
        arrayList.addAll(b0Var);
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f27891i0;
        if (bVar != null) {
            Intrinsics.checkNotNullParameter(this, "<this>");
            Fragment h02 = h0().h0();
            Intrinsics.checkNotNullExpressionValue(h02, "requireParentFragment(...)");
            this.f27892j0 = (dm.q) new r0(h02, bVar).a(dm.q.class);
            return;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        Serializable serializable;
        super.K(bundle);
        Bundle bundle2 = this.f3302i;
        if (bundle2 != null) {
            serializable = bundle2.getSerializable("search_suggestion_items");
        } else {
            serializable = null;
        }
        Intrinsics.d(serializable, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.productsearch.contents.SearchSuggestionFragment.Companion.SuggestionList");
        this.f27889f0 = (t) serializable;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LayoutInflater from = LayoutInflater.from(u());
        int i10 = mo.D;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        mo moVar = (mo) h1.v.Y(from, R.layout.fragment_search_suggestion, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(moVar, "inflate(...)");
        this.f27893k0 = moVar;
        if (moVar != null) {
            View view = moVar.f15082e;
            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
            return view;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.g0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        dm.q qVar = this.f27892j0;
        if (qVar != null) {
            or.a.a(or.c.h(a2.p.h(qVar.f12073p.r2(), "observeOn(...)"), null, null, new a(), 3), this.g0);
            gp.e eVar = new gp.e();
            eVar.D(this.f27890h0);
            mo moVar = this.f27893k0;
            if (moVar != null) {
                moVar.C.setAdapter(eVar);
                return;
            } else {
                Intrinsics.k("binding");
                throw null;
            }
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
