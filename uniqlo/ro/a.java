package ro;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.p0;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.GridLayoutManager;
import com.uniqlo.sg.catalogue.R;
import gk.w;
import h1.g;
import h1.v;
import ij.ut;
import ij.wt;
import java.io.Serializable;
import jj.ie0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import org.jetbrains.annotations.NotNull;
import zl.m1;
import zl.n;
import zr.m;

/* compiled from: SortDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends Fragment implements ie0 {

    /* renamed from: k0, reason: collision with root package name */
    public static final /* synthetic */ int f30016k0 = 0;

    /* renamed from: f0, reason: collision with root package name */
    public r0.b f30017f0;
    public m1 g0;

    /* renamed from: h0, reason: collision with root package name */
    public ut f30018h0;

    /* renamed from: i0, reason: collision with root package name */
    @NotNull
    public final yr.d f30019i0 = yr.e.a(new e());

    /* renamed from: j0, reason: collision with root package name */
    @NotNull
    public final xq.a f30020j0 = new xq.a();

    /* compiled from: SortDialog.kt */
    /* renamed from: ro.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0415a {
        @NotNull
        public static a a(@NotNull String string) {
            b bVar;
            Intrinsics.checkNotNullParameter(string, "type");
            a aVar = new a();
            Bundle bundle = new Bundle();
            b.Companion.getClass();
            Intrinsics.checkNotNullParameter(string, "string");
            if (Intrinsics.a(string, "category")) {
                bVar = b.CATEGORY;
            } else if (Intrinsics.a(string, "keyword")) {
                bVar = b.KEYWORD;
            } else {
                bVar = b.CATEGORY;
            }
            bundle.putSerializable("type", bVar);
            aVar.k0(bundle);
            return aVar;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SortDialog.kt */
    /* loaded from: classes2.dex */
    public static final class b {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;

        @NotNull
        public static final C0416a Companion;
        public static final b CATEGORY = new b("CATEGORY", 0);
        public static final b KEYWORD = new b("KEYWORD", 1);

        /* compiled from: SortDialog.kt */
        /* renamed from: ro.a$b$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0416a {
        }

        private static final /* synthetic */ b[] $values() {
            return new b[]{CATEGORY, KEYWORD};
        }

        static {
            b[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
            Companion = new C0416a();
        }

        private b(String str, int i10) {
        }

        @NotNull
        public static fs.a<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* compiled from: SortDialog.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ip.a<wt> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final w f30021d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f30022e;

        /* renamed from: f, reason: collision with root package name */
        public final boolean f30023f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final Context f30024g;

        @NotNull
        public final m1 h;

        public c(@NotNull w sortData, boolean z10, boolean z11, @NotNull Context context, @NotNull m1 parentViewModel) {
            Intrinsics.checkNotNullParameter(sortData, "sortData");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(parentViewModel, "parentViewModel");
            this.f30021d = sortData;
            this.f30022e = z10;
            this.f30023f = z11;
            this.f30024g = context;
            this.h = parentViewModel;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.sort_popup_item;
        }

        @Override // ip.a
        public final void w(wt wtVar, int i10) {
            wt viewBinding = wtVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            w wVar = this.f30021d;
            viewBinding.q0(this.f30024g.getString(wVar.getLabel()));
            viewBinding.o0(Boolean.valueOf(this.f30023f));
            viewBinding.p0(this.h);
            viewBinding.r0(wVar);
            viewBinding.n0(Boolean.valueOf(this.f30022e));
        }

        @Override // ip.a
        public final wt x(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            int i10 = wt.J;
            DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
            wt wtVar = (wt) v.s(R.layout.sort_popup_item, view, null);
            Intrinsics.checkNotNullExpressionValue(wtVar, "bind(...)");
            return wtVar;
        }
    }

    /* compiled from: SortDialog.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class d {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30025a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.CATEGORY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.KEYWORD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f30025a = iArr;
        }
    }

    /* compiled from: SortDialog.kt */
    /* loaded from: classes2.dex */
    public static final class e extends j implements Function0<Integer> {
        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            m1 m1Var = a.this.g0;
            if (m1Var != null) {
                w wVar = m1Var.G0.f15070b;
                if (wVar == null) {
                    return null;
                }
                return Integer.valueOf(m.i(wVar, w.values()));
            }
            Intrinsics.k("parentViewModel");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Serializable serializable;
        m1 m1Var;
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            serializable = bundle.getSerializable("type");
        } else {
            serializable = null;
        }
        if (serializable != null) {
            int i10 = d.f30025a[((b) serializable).ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    r0.b bVar = this.f30017f0;
                    if (bVar != null) {
                        Fragment h02 = h0();
                        Intrinsics.checkNotNullExpressionValue(h02, "requireParentFragment(...)");
                        p0 a10 = new r0(h02, bVar).a(n.class);
                        Intrinsics.d(a10, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.productlist.KeywordProductListViewModel");
                        m1Var = (n) a10;
                    } else {
                        Intrinsics.k("viewModelFactory");
                        throw null;
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                r0.b bVar2 = this.f30017f0;
                if (bVar2 != null) {
                    Fragment h03 = h0();
                    Intrinsics.checkNotNullExpressionValue(h03, "requireParentFragment(...)");
                    p0 a11 = new r0(h03, bVar2).a(zl.c.class);
                    Intrinsics.d(a11, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.productlist.CategoryProductListViewModel");
                    m1Var = (zl.c) a11;
                } else {
                    Intrinsics.k("viewModelFactory");
                    throw null;
                }
            }
            this.g0 = m1Var;
            return;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z10;
        boolean z11;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = ut.D;
        DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
        boolean z12 = false;
        ut utVar = (ut) v.Y(inflater, R.layout.sort_popup_dialog, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(utVar, "inflate(...)");
        this.f30018h0 = utVar;
        if (utVar != null) {
            utVar.H();
            ut utVar2 = this.f30018h0;
            if (utVar2 != null) {
                u();
                utVar2.C.setLayoutManager(new GridLayoutManager(g0().getResources().getInteger(R.integer.product_sort_column_num)));
                gp.e eVar = new gp.e();
                ut utVar3 = this.f30018h0;
                if (utVar3 != null) {
                    utVar3.C.setAdapter(eVar);
                    w[] values = w.values();
                    int length = values.length - 1;
                    int length2 = values.length;
                    int i11 = 0;
                    int i12 = 0;
                    while (i11 < length2) {
                        w wVar = values[i11];
                        int i13 = i12 + 1;
                        Integer num = (Integer) this.f30019i0.getValue();
                        if (num != null && num.intValue() == i12) {
                            z10 = true;
                        } else {
                            z10 = z12;
                        }
                        if (length == i12) {
                            z11 = true;
                        } else {
                            z11 = z12;
                        }
                        Context g0 = g0();
                        Intrinsics.checkNotNullExpressionValue(g0, "requireContext(...)");
                        m1 m1Var = this.g0;
                        if (m1Var != null) {
                            eVar.D(new c(wVar, z10, z11, g0, m1Var));
                            i11++;
                            i12 = i13;
                            z12 = false;
                        } else {
                            Intrinsics.k("parentViewModel");
                            throw null;
                        }
                    }
                    ut utVar4 = this.f30018h0;
                    if (utVar4 != null) {
                        return utVar4.f15082e;
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                Intrinsics.k("binding");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f30020j0.d();
        this.M = true;
    }
}
