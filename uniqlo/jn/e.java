package jn;

import an.i1;
import an.o1;
import an.r;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.appcompat.app.b;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.a1;
import androidx.fragment.app.h0;
import androidx.lifecycle.k;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.RecyclerView;
import ar.a;
import co.b;
import com.fastretailing.design.paging.PagingAdapter;
import com.uniqlo.sg.catalogue.R;
import gk.o;
import hr.a0;
import hr.f0;
import ij.kl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jn.g;
import kn.a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.k0;
import lj.m0;
import lj.t;
import org.jetbrains.annotations.NotNull;
import w7.v;
import wj.p;
import wj.s;
import wj.u;
import wj.v;
import wj.w;
import wj.y;
import xl.s0;
import xl.w0;
import zr.b0;
import zr.q;
import zr.z;

/* compiled from: BarcodeReaderFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class e extends wn.a implements DialogInterface.OnDismissListener {
    public static final /* synthetic */ ts.h<Object>[] A0;

    /* renamed from: s0, reason: collision with root package name */
    public i1 f20465s0;

    /* renamed from: t0, reason: collision with root package name */
    public r f20466t0;

    /* renamed from: u0, reason: collision with root package name */
    public y f20467u0;

    /* renamed from: v0, reason: collision with root package name */
    @NotNull
    public final an.i f20468v0 = an.j.a(this);

    /* renamed from: w0, reason: collision with root package name */
    @NotNull
    public final xq.a f20469w0 = new xq.a();

    /* renamed from: x0, reason: collision with root package name */
    public androidx.appcompat.app.b f20470x0;

    /* renamed from: y0, reason: collision with root package name */
    public androidx.appcompat.app.b f20471y0;

    /* renamed from: z0, reason: collision with root package name */
    public rk.d f20472z0;

    /* compiled from: BarcodeReaderFragment.kt */
    /* loaded from: classes2.dex */
    public final class a extends RecyclerView.m {

        /* renamed from: a, reason: collision with root package name */
        public final int f20473a;

        /* renamed from: b, reason: collision with root package name */
        public final int f20474b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final PagingAdapter<wj.a> f20475c;

        public a(int i10, int i11, @NotNull PagingAdapter pagingAdapter) {
            Intrinsics.checkNotNullParameter(pagingAdapter, "pagingAdapter");
            this.f20473a = i10;
            this.f20474b = i11;
            this.f20475c = pagingAdapter;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m
        public final void d(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.a0 state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            if (this.f20475c.M()) {
                return;
            }
            parent.getClass();
            int K = RecyclerView.K(view);
            int i10 = this.f20474b;
            int i11 = K / i10;
            int i12 = this.f20473a;
            if (i11 < 1) {
                outRect.top = i12;
            }
            if (RecyclerView.K(view) % i10 != i10 - 1) {
                outRect.right = i12;
            }
            outRect.bottom = i12;
        }
    }

    /* compiled from: BarcodeReaderFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<Pair<? extends String, ? extends String>, Unit> {
        public b() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends String, ? extends String> pair) {
            Pair<? extends String, ? extends String> pair2 = pair;
            fn.a w02 = e.this.w0();
            String storeId = (String) pair2.f21784a;
            String storeName = (String) pair2.f21785b;
            Intrinsics.checkNotNullParameter(storeId, "storeId");
            Intrinsics.checkNotNullParameter(storeName, "storeName");
            wi.a a10 = w02.a();
            if (a10 != null) {
                co.n.f7598u0.getClass();
                Intrinsics.checkNotNullParameter(storeId, "storeId");
                Intrinsics.checkNotNullParameter(storeName, "storeName");
                co.n nVar = new co.n();
                Bundle bundle = new Bundle();
                bundle.putString("ARG_STORE_ID", storeId);
                bundle.putString("ARG_STORE_NAME", storeName);
                nVar.k0(bundle);
                a10.n(nVar, a10.f34271d);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: BarcodeReaderFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<o.a, Unit> {

        /* compiled from: BarcodeReaderFragment.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f20478a;

            static {
                int[] iArr = new int[o.a.values().length];
                try {
                    iArr[o.a.OFFLINE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f20478a = iArr;
            }
        }

        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o.a aVar) {
            int i10;
            b.a errorType;
            o.a aVar2 = aVar;
            if (aVar2 == null) {
                i10 = -1;
            } else {
                i10 = a.f20478a[aVar2.ordinal()];
            }
            if (i10 == 1) {
                errorType = b.a.OFFLINE;
            } else {
                errorType = b.a.DEFAULT;
            }
            int i11 = co.b.f7573x0;
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            co.b bVar = new co.b();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_ERROR_TYPE", errorType.name());
            bVar.k0(bundle);
            bVar.z0(e.this.t(), null);
            return Unit.f21786a;
        }
    }

    /* compiled from: BarcodeReaderFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<o1, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            ts.h<Object>[] hVarArr = e.A0;
            e.this.A0();
            return Unit.f21786a;
        }
    }

    /* compiled from: BarcodeReaderFragment.kt */
    /* renamed from: jn.e$e, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0262e extends ms.j implements Function1<Pair<? extends String, ? extends String>, Unit> {
        public C0262e() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends String, ? extends String> pair) {
            Pair<? extends String, ? extends String> pair2 = pair;
            final e eVar = e.this;
            androidx.appcompat.app.b bVar = eVar.f20471y0;
            if (bVar == null) {
                String str = (String) pair2.f21784a;
                Spanned a10 = t0.b.a((String) pair2.f21785b, 63);
                Intrinsics.checkNotNullExpressionValue(a10, "fromHtml(...)");
                if (kotlin.text.n.k(a10)) {
                    a10 = t0.b.a(eVar.x().getString(R.string.text_maintenance_description), 63);
                    Intrinsics.checkNotNullExpressionValue(a10, "fromHtml(...)");
                }
                b.a title = new b.a(eVar.g0(), R.style.CustomDialog).setTitle(str);
                title.f2134a.f2115f = a10;
                b.a positiveButton = title.setPositiveButton(R.string.text_ok, new jn.c(0));
                positiveButton.f2134a.f2122n = new DialogInterface.OnDismissListener() { // from class: jn.d
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        ts.h<Object>[] hVarArr = e.A0;
                        e this$0 = e.this;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.A0();
                    }
                };
                bVar = positiveButton.create();
                Intrinsics.checkNotNullExpressionValue(bVar, "create(...)");
                eVar.f20471y0 = bVar;
            }
            bVar.show();
            TextView textView = (TextView) bVar.findViewById(android.R.id.message);
            if (textView != null) {
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: BarcodeReaderFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function1<String, Unit> {
        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            fn.a w02 = e.this.w0();
            Uri parse = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
            w02.U(parse, "");
            return Unit.f21786a;
        }
    }

    /* compiled from: BarcodeReaderFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g extends ms.j implements Function1<d9.h, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<wj.a> f20482a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(PagingAdapter<? super wj.a> pagingAdapter) {
            super(1);
            this.f20482a = pagingAdapter;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(d9.h hVar) {
            d9.h hVar2 = hVar;
            Intrinsics.c(hVar2);
            this.f20482a.N(hVar2, false);
            return Unit.f21786a;
        }
    }

    /* compiled from: BarcodeReaderFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h extends ms.j implements Function1<List<? extends wj.a>, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<wj.a> f20483a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(PagingAdapter<? super wj.a> pagingAdapter) {
            super(1);
            this.f20483a = pagingAdapter;
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.a(r2, r6) == false) goto L19;
         */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Unit invoke(List<? extends wj.a> list) {
            List<? extends wj.a> list2 = list;
            boolean isEmpty = list2.isEmpty();
            PagingAdapter<wj.a> pagingAdapter = this.f20483a;
            if (!isEmpty) {
                int m4 = pagingAdapter.m();
                ArrayList arrayList = new ArrayList(m4);
                for (int i10 = 0; i10 < m4; i10++) {
                    arrayList.add(pagingAdapter.I(i10));
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof g.a) {
                        arrayList2.add(next);
                    }
                }
                ArrayList arrayList3 = new ArrayList(q.i(arrayList2));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((g.a) it2.next()).f20497d);
                }
            }
            pagingAdapter.S(list2, true);
            pagingAdapter.p();
            return Unit.f21786a;
        }
    }

    /* compiled from: BarcodeReaderFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i extends ms.j implements Function1<o1, Unit> {
        public i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            ts.h<Object>[] hVarArr = e.A0;
            RecyclerView barcodeHistoryRecyclerView = e.this.z0().D;
            Intrinsics.checkNotNullExpressionValue(barcodeHistoryRecyclerView, "barcodeHistoryRecyclerView");
            barcodeHistoryRecyclerView.setVisibility(0);
            return Unit.f21786a;
        }
    }

    /* compiled from: BarcodeReaderFragment.kt */
    /* loaded from: classes2.dex */
    public static final class j extends ms.j implements Function1<Pair<? extends Integer, ? extends wj.a>, Unit> {
        public j() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends Integer, ? extends wj.a> pair) {
            String str;
            String str2;
            Pair<? extends Integer, ? extends wj.a> pair2 = pair;
            int intValue = ((Number) pair2.f21784a).intValue();
            wj.a aVar = (wj.a) pair2.f21785b;
            ts.h<Object>[] hVarArr = e.A0;
            e eVar = e.this;
            eVar.z0().D.getLayoutManager();
            if (intValue == -99) {
                str = "ProductScan";
            } else {
                str = "ScanHistory";
            }
            hj.a s02 = eVar.s0();
            String str3 = aVar.f34290b;
            String str4 = aVar.f34291c;
            if (str4 == null) {
                str4 = "";
            }
            hj.a.b(s02, str, "click_product", str3, 0L, str4, null, null, null, null, null, null, null, null, null, 131000);
            hj.j.t(eVar.u0(), "scan_product", "click_product", aVar.f34290b, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
            fn.a w02 = eVar.w0();
            String str5 = aVar.f34289a;
            String str6 = aVar.f34294f;
            w0 w0Var = (w0) z.v(aVar.f34297j);
            String str7 = null;
            if (w0Var != null) {
                str2 = w0Var.f36161b;
            } else {
                str2 = null;
            }
            s0 s0Var = (s0) z.v(aVar.f34298k);
            if (s0Var != null) {
                str7 = s0Var.f36072b;
            }
            fn.a.z(w02, str5, str6, str2, str7, null, str, m0.THUMBNAIL_SMALL, aVar.f34299l, null, null, false, null, 15920);
            return Unit.f21786a;
        }
    }

    /* compiled from: BarcodeReaderFragment.kt */
    /* loaded from: classes2.dex */
    public static final class k extends ms.j implements Function1<o1, Unit> {
        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            e.this.w0().c();
            return Unit.f21786a;
        }
    }

    /* compiled from: BarcodeReaderFragment.kt */
    /* loaded from: classes2.dex */
    public static final class l<T> implements yq.e {
        public l() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            e eVar = e.this;
            androidx.appcompat.app.b bVar = eVar.f20470x0;
            if (bVar == null) {
                b.a aVar = new b.a(eVar.g0(), R.style.CustomDialog);
                aVar.b(R.string.text_clear);
                aVar.a(R.string.text_scanned_history_remove_confirmation);
                b.a negativeButton = aVar.setPositiveButton(R.string.text_ok, new o9.c(eVar, 2)).setNegativeButton(R.string.text_cancel, new jn.b(0));
                negativeButton.f2134a.f2122n = new co.h(2, eVar);
                bVar = negativeButton.create();
                Intrinsics.checkNotNullExpressionValue(bVar, "create(...)");
                eVar.f20470x0 = bVar;
            }
            bVar.show();
            eVar.z0().E.f10509a.c();
        }
    }

    /* compiled from: BarcodeReaderFragment.kt */
    /* loaded from: classes2.dex */
    public static final class m<T> implements yq.e {

        /* compiled from: BarcodeReaderFragment.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f20489a;

            static {
                int[] iArr = new int[o.a.values().length];
                try {
                    iArr[o.a.ACCESS_RESTRICTION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f20489a = iArr;
            }
        }

        public m() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            int i10;
            gk.n errorData = (gk.n) obj;
            Intrinsics.checkNotNullParameter(errorData, "it");
            o.a aVar = errorData.h;
            if (aVar == null) {
                i10 = -1;
            } else {
                i10 = a.f20489a[aVar.ordinal()];
            }
            Object obj2 = null;
            e fragment = e.this;
            boolean z10 = true;
            if (i10 == 1) {
                ts.h<Object>[] hVarArr = e.A0;
                fragment.getClass();
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Bundle bundle = new Bundle();
                h0 t7 = fragment.t();
                if (t7 == null) {
                    t7 = null;
                }
                if (t7 != null) {
                    a1 A = fragment.A();
                    bundle.putInt("title", R.string.text_app_error_excessive_access_dialog_title);
                    y yVar = fragment.f20467u0;
                    if (yVar != null) {
                        String message = yVar.f34350p.a();
                        if (message.length() != 0) {
                            z10 = false;
                        }
                        if (z10) {
                            message = fragment.g0().getString(R.string.text_app_error_excessive_access_dialog_description);
                            Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                        }
                        Intrinsics.checkNotNullParameter(message, "message");
                        bundle.putString("message_string", message);
                        t7.c0("positive_listener", A, new a1.d(obj2, 7));
                        bundle.putInt("positive_label", R.string.text_ok);
                        e9.a aVar2 = new e9.a();
                        aVar2.k0(bundle);
                        aVar2.z0(fragment.t(), "");
                        return;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                throw new IllegalStateException("Required value was null.");
            }
            ts.h<Object>[] hVarArr2 = e.A0;
            View view = fragment.z0().f15082e;
            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
            y viewModel = fragment.f20467u0;
            if (viewModel != null) {
                i1 observer = fragment.f20465s0;
                if (observer != null) {
                    jn.f dismissAction = new jn.f(fragment);
                    Intrinsics.checkNotNullParameter(fragment, "<this>");
                    Intrinsics.checkNotNullParameter(errorData, "errorData");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                    Intrinsics.checkNotNullParameter(observer, "observer");
                    Intrinsics.checkNotNullParameter(dismissAction, "dismissAction");
                    lj.o.h(fragment, errorData, view, observer, new t(viewModel), dismissAction, 0, 224);
                    return;
                }
                Intrinsics.k("networkStateObserver");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: BarcodeReaderFragment.kt */
    /* loaded from: classes2.dex */
    public static final class n extends ms.j implements Function1<xl.b, Unit> {
        public n() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(xl.b bVar) {
            xl.b bVar2 = bVar;
            a.C0276a c0276a = kn.a.F0;
            float f10 = bVar2.f35809d;
            String str = bVar2.f35808c;
            int i10 = bVar2.f35807b;
            boolean z10 = bVar2.f35811f;
            float f11 = bVar2.f35810e;
            float f12 = bVar2.f35812g;
            c0276a.getClass();
            kn.a a10 = a.C0276a.a(f10, str, i10, z10, f11, f12, false, null, "");
            e eVar = e.this;
            h0 t7 = eVar.t();
            Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
            a10.z0(t7, null);
            eVar.t0().s(true);
            return Unit.f21786a;
        }
    }

    /* compiled from: BarcodeReaderFragment.kt */
    /* loaded from: classes2.dex */
    public static final class o extends ms.j implements Function1<Pair<? extends String, ? extends String>, Unit> {
        public o() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends String, ? extends String> pair) {
            Pair<? extends String, ? extends String> pair2 = pair;
            int i10 = co.d.A0;
            String storeId = (String) pair2.f21784a;
            String storeName = (String) pair2.f21785b;
            Intrinsics.checkNotNullParameter(storeId, "storeId");
            Intrinsics.checkNotNullParameter(storeName, "storeName");
            co.d dVar = new co.d();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_STORE_ID", storeId);
            bundle.putString("ARG_STORE_NAME", storeName);
            dVar.k0(bundle);
            dVar.z0(e.this.t(), null);
            return Unit.f21786a;
        }
    }

    static {
        ms.l lVar = new ms.l(e.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentBarcodereaderBinding;");
        ms.z.f23717a.getClass();
        A0 = new ts.h[]{lVar};
    }

    public final void A0() {
        if (!this.W.f3764d.isAtLeast(k.b.STARTED)) {
            return;
        }
        z0().E.f10509a.e();
        kl z02 = z0();
        y yVar = this.f20467u0;
        if (yVar != null) {
            z02.E.a(new wj.j(yVar));
        } else {
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        y yVar = (y) new r0(this, x0()).a(y.class);
        this.f20467u0 = yVar;
        if (yVar != null) {
            hr.g source1 = yVar.f34350p.S2().t(new nk.e(0, 0, b0.f39229a));
            Intrinsics.checkNotNullExpressionValue(source1, "startWithItem(...)");
            wj.f fVar = yVar.f34351q;
            a0 source2 = fVar.v1();
            Intrinsics.checkNotNullParameter(source1, "source1");
            Intrinsics.checkNotNullParameter(source2, "source2");
            wq.j f10 = wq.j.f(source1, source2, or.b.f26907a);
            Intrinsics.checkNotNullExpressionValue(f10, "Observable.combineLatest…> { t1, t2 -> t1 to t2 })");
            wq.o oVar = yVar.f34358y;
            hr.h0 r10 = f10.r(oVar);
            wq.o oVar2 = yVar.f34359z;
            f0 f0Var = new f0(r10.x(oVar2), new wj.o(yVar));
            Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
            cr.k h10 = or.c.h(f0Var, new p(yVar), null, new wj.q(yVar), 2);
            xq.a aVar = yVar.f29715i;
            or.a.a(h10, aVar);
            wq.j<xj.a> m32 = fVar.m3();
            wj.r rVar = new wj.r(yVar);
            m32.getClass();
            hr.h0 r11 = new f0(m32, rVar).x(oVar2).r(oVar);
            Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
            or.a.a(or.c.h(r11, null, null, new s(yVar), 3), aVar);
            hr.i h11 = yVar.O.h(100L, TimeUnit.MILLISECONDS);
            Intrinsics.checkNotNullExpressionValue(h11, "debounce(...)");
            or.a.a(or.c.h(h11, null, null, new wj.t(yVar), 3), aVar);
            hr.h0 r12 = fVar.j4().r(oVar);
            Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
            or.a.a(or.c.h(r12, null, null, new u(yVar), 3), aVar);
            yq.j jVar = v.f34348a;
            tr.a<List<wj.a>> aVar2 = yVar.A;
            aVar2.getClass();
            xq.b v4 = new f0(aVar2, jVar).v(new w(yVar), ar.a.f6230e, ar.a.f6228c);
            Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
            or.a.a(v4, aVar);
            a0 v10 = fVar.v();
            wj.k kVar = new wj.k(yVar);
            v10.getClass();
            hr.w wVar = new hr.w(v10, kVar);
            Intrinsics.checkNotNullExpressionValue(wVar, "flatMapMaybe(...)");
            or.a.a(or.c.h(wVar, null, null, new wj.l(yVar), 3), aVar);
            hr.h0 r13 = yVar.f34352r.J4().r(vq.b.a());
            kr.f fVar2 = sr.a.f31337c;
            hr.s0 x10 = r13.x(fVar2);
            Intrinsics.checkNotNullExpressionValue(x10, "subscribeOn(...)");
            or.a.a(or.c.h(x10, null, null, new wj.m(yVar), 3), aVar);
            ir.t k10 = yVar.f34353s.m0().g(vq.b.a()).k(fVar2);
            Intrinsics.checkNotNullExpressionValue(k10, "subscribeOn(...)");
            or.a.a(or.c.d(k10, or.c.f26909b, new wj.n(yVar)), aVar);
            r0.b x02 = x0();
            androidx.fragment.app.v f02 = f0();
            this.f20472z0 = (rk.d) a2.p.e(f02, "requireActivity(...)", f02, x02, rk.d.class);
            return;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = kl.K;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        kl klVar = (kl) h1.v.Y(inflater, R.layout.fragment_barcodereader, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(klVar, "inflate(...)");
        this.f20468v0.b(this, A0[0], klVar);
        lj.o.f(this).setSupportActionBar(z0().C);
        z0().C.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
        kl z02 = z0();
        y yVar = this.f20467u0;
        if (yVar != null) {
            z02.n0(yVar);
            View view = z0().f15082e;
            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
            return view;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void O() {
        this.f20469w0.d();
        super.O();
    }

    @Override // androidx.fragment.app.Fragment
    public final void R(boolean z10) {
        if (!z10) {
            lj.o.f(this).setSupportActionBar(z0().C);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean S(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int itemId = item.getItemId();
        if (itemId != 16908332) {
            if (itemId != R.id.tutorial) {
                return false;
            }
            wi.a a10 = w0().a();
            if (a10 != null) {
                a10.n(new jn.h(), a10.f34271d);
            }
        } else {
            lj.o.f(this).onBackPressed();
        }
        return true;
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        rk.d dVar = this.f20472z0;
        if (dVar != null) {
            dVar.t(-1);
            z0().E.f10509a.c();
        } else {
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void V() {
        boolean z10;
        super.V();
        rk.d dVar = this.f20472z0;
        if (dVar != null) {
            boolean z11 = true;
            dVar.t(1);
            androidx.appcompat.app.b bVar = this.f20470x0;
            if (bVar != null) {
                if (bVar != null && !bVar.isShowing()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    return;
                }
            }
            androidx.appcompat.app.b bVar2 = this.f20471y0;
            if (bVar2 != null) {
                if (bVar2 == null || bVar2.isShowing()) {
                    z11 = false;
                }
                if (!z11) {
                    return;
                }
            }
            A0();
            return;
        }
        Intrinsics.k("bottomNavigationViewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        hr.l a10;
        hr.l a11;
        hr.l a12;
        Intrinsics.checkNotNullParameter(view, "view");
        long integer = x().getInteger(R.integer.delay_ripple);
        y yVar = this.f20467u0;
        if (yVar != null) {
            Resources x10 = x();
            Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
            v.a aVar = w7.v.Companion;
            y yVar2 = this.f20467u0;
            if (yVar2 != null) {
                String e10 = yVar2.f34350p.e();
                aVar.getClass();
                PagingAdapter pagingAdapter = new PagingAdapter(new jn.g(yVar, x10, v.a.a(e10)), false, 20);
                RecyclerView barcodeHistoryRecyclerView = z0().D;
                Intrinsics.checkNotNullExpressionValue(barcodeHistoryRecyclerView, "barcodeHistoryRecyclerView");
                pagingAdapter.P(barcodeHistoryRecyclerView);
                z0().D.h(new a(k0.a(1), x().getInteger(R.integer.barcode_history_list_column_num), pagingAdapter));
                r rVar = this.f20466t0;
                if (rVar != null) {
                    cr.k a13 = rVar.a();
                    xq.a aVar2 = this.f20469w0;
                    or.a.a(a13, aVar2);
                    y yVar3 = this.f20467u0;
                    if (yVar3 != null) {
                        hr.h0 r10 = yVar3.D.r(vq.b.a());
                        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                        or.a.a(or.c.h(r10, null, null, new g(pagingAdapter), 3), aVar2);
                        y yVar4 = this.f20467u0;
                        if (yVar4 != null) {
                            hr.h0 r11 = yVar4.A.r(vq.b.a());
                            Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                            or.a.a(or.c.h(r11, null, null, new h(pagingAdapter), 3), aVar2);
                            y yVar5 = this.f20467u0;
                            if (yVar5 != null) {
                                hr.h0 r12 = yVar5.C.r(vq.b.a());
                                Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                                or.a.a(or.c.h(r12, null, null, new i(), 3), aVar2);
                                y yVar6 = this.f20467u0;
                                if (yVar6 != null) {
                                    hr.h0 r13 = yVar6.B.r(vq.b.a());
                                    Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
                                    r rVar2 = this.f20466t0;
                                    if (rVar2 != null) {
                                        a10 = an.p.a(r13, rVar2, an.s.f1595a);
                                        or.a.a(or.c.h(a10, null, null, new j(), 3), aVar2);
                                        y yVar7 = this.f20467u0;
                                        if (yVar7 != null) {
                                            r rVar3 = this.f20466t0;
                                            if (rVar3 != null) {
                                                a11 = an.p.a(yVar7.E, rVar3, an.s.f1595a);
                                                or.a.a(or.c.h(a0.a.g(a11.i(integer, TimeUnit.MILLISECONDS), "observeOn(...)"), null, null, new k(), 3), aVar2);
                                                y yVar8 = this.f20467u0;
                                                if (yVar8 != null) {
                                                    r rVar4 = this.f20466t0;
                                                    if (rVar4 != null) {
                                                        a12 = an.p.a(yVar8.F, rVar4, an.s.f1595a);
                                                        l lVar = new l();
                                                        a.m mVar = ar.a.f6230e;
                                                        a.h hVar = ar.a.f6228c;
                                                        xq.b v4 = a12.v(lVar, mVar, hVar);
                                                        Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                                                        or.a.a(v4, aVar2);
                                                        y yVar9 = this.f20467u0;
                                                        if (yVar9 != null) {
                                                            xq.b v10 = yVar9.s().v(new m(), mVar, hVar);
                                                            Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
                                                            or.a.a(v10, aVar2);
                                                            y yVar10 = this.f20467u0;
                                                            if (yVar10 != null) {
                                                                hr.h0 r14 = yVar10.G.r(vq.b.a());
                                                                Intrinsics.checkNotNullExpressionValue(r14, "observeOn(...)");
                                                                or.a.a(or.c.h(r14, null, null, new n(), 3), aVar2);
                                                                y yVar11 = this.f20467u0;
                                                                if (yVar11 != null) {
                                                                    yVar11.f34351q.B3();
                                                                    yVar11.f34350p.a5(b0.f39229a, true);
                                                                    y yVar12 = this.f20467u0;
                                                                    if (yVar12 != null) {
                                                                        hr.h0 r15 = yVar12.K.r(vq.b.a());
                                                                        Intrinsics.checkNotNullExpressionValue(r15, "observeOn(...)");
                                                                        or.a.a(or.c.h(r15, null, null, new o(), 3), aVar2);
                                                                        y yVar13 = this.f20467u0;
                                                                        if (yVar13 != null) {
                                                                            hr.h0 r16 = yVar13.H.r(vq.b.a());
                                                                            Intrinsics.checkNotNullExpressionValue(r16, "observeOn(...)");
                                                                            or.a.a(or.c.h(r16, null, null, new b(), 3), aVar2);
                                                                            y yVar14 = this.f20467u0;
                                                                            if (yVar14 != null) {
                                                                                hr.h0 r17 = yVar14.J.r(vq.b.a());
                                                                                Intrinsics.checkNotNullExpressionValue(r17, "observeOn(...)");
                                                                                or.a.a(or.c.h(r17, null, null, new c(), 3), aVar2);
                                                                                y yVar15 = this.f20467u0;
                                                                                if (yVar15 != null) {
                                                                                    hr.h0 r18 = yVar15.M.r(vq.b.a());
                                                                                    Intrinsics.checkNotNullExpressionValue(r18, "observeOn(...)");
                                                                                    or.a.a(or.c.h(r18, null, null, new d(), 3), aVar2);
                                                                                    y yVar16 = this.f20467u0;
                                                                                    if (yVar16 != null) {
                                                                                        hr.h0 r19 = yVar16.L.r(vq.b.a());
                                                                                        Intrinsics.checkNotNullExpressionValue(r19, "observeOn(...)");
                                                                                        or.a.a(or.c.h(r19, null, null, new C0262e(), 3), aVar2);
                                                                                        y yVar17 = this.f20467u0;
                                                                                        if (yVar17 != null) {
                                                                                            hr.h0 r20 = yVar17.N.r(vq.b.a());
                                                                                            Intrinsics.checkNotNullExpressionValue(r20, "observeOn(...)");
                                                                                            or.a.a(or.c.h(r20, null, null, new f(), 3), aVar2);
                                                                                            z0().H.startAnimation(AnimationUtils.loadAnimation(g0(), R.anim.scan_grid));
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
                                            Intrinsics.k("doubleClickPreventer");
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

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        kl z02 = z0();
        y yVar = this.f20467u0;
        if (yVar != null) {
            z02.E.a(new wj.j(yVar));
        } else {
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    @Override // wn.a
    @NotNull
    public final String v0() {
        return "ProductScan";
    }

    @Override // wn.a
    public final void y0() {
        hj.j.t(u0(), "header_menu", "click_cart", "scan", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
    }

    public final kl z0() {
        return (kl) this.f20468v0.a(this, A0[0]);
    }
}
