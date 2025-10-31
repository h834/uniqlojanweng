package co;

import ag.x;
import an.o1;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.appcompat.app.b;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.nk;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wj.y;

/* compiled from: StoreCheckinDialogFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class d extends androidx.fragment.app.n implements ie0 {
    public static final /* synthetic */ int A0 = 0;

    /* renamed from: v0, reason: collision with root package name */
    public r0.b f7580v0;

    /* renamed from: w0, reason: collision with root package name */
    public an.r f7581w0;

    /* renamed from: x0, reason: collision with root package name */
    public y f7582x0;

    /* renamed from: y0, reason: collision with root package name */
    public nk f7583y0;

    /* renamed from: z0, reason: collision with root package name */
    @NotNull
    public final xq.a f7584z0 = new xq.a();

    /* compiled from: StoreCheckinDialogFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function1<o1, Unit> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            d.this.u0(false, false);
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreCheckinDialogFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<Pair<? extends String, ? extends String>, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends String, ? extends String> pair) {
            d.this.u0(false, false);
            return Unit.f21786a;
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f7580v0;
        if (bVar != null) {
            Fragment h02 = h0();
            this.f7582x0 = (y) a2.p.d(h02, "requireParentFragment(...)", h02, bVar, y.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void N() {
        this.f7584z0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.n, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        y yVar = this.f7582x0;
        if (yVar != null) {
            yVar.M.c(o1.f1589a);
            super.onDismiss(dialog);
        } else {
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        String str;
        String str2;
        hr.l a10;
        hr.l a11;
        LayoutInflater from = LayoutInflater.from(g0());
        int i10 = nk.J;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        nk nkVar = (nk) v.Y(from, R.layout.dialog_store_checkin, null, false, null);
        Intrinsics.checkNotNullExpressionValue(nkVar, "inflate(...)");
        this.f7583y0 = nkVar;
        if (nkVar != null) {
            y yVar = this.f7582x0;
            if (yVar != null) {
                nkVar.p0(yVar);
                nk nkVar2 = this.f7583y0;
                if (nkVar2 != null) {
                    Bundle bundle2 = this.f3302i;
                    if (bundle2 != null) {
                        str = bundle2.getString("ARG_STORE_ID");
                    } else {
                        str = null;
                    }
                    String str3 = "";
                    if (str == null) {
                        str = "";
                    }
                    nkVar2.n0(str);
                    nk nkVar3 = this.f7583y0;
                    if (nkVar3 != null) {
                        Bundle bundle3 = this.f3302i;
                        if (bundle3 != null) {
                            str2 = bundle3.getString("ARG_STORE_NAME");
                        } else {
                            str2 = null;
                        }
                        if (str2 != null) {
                            str3 = str2;
                        }
                        nkVar3.o0(str3);
                        an.r rVar = this.f7581w0;
                        if (rVar != null) {
                            cr.k a12 = rVar.a();
                            xq.a aVar = this.f7584z0;
                            or.a.a(a12, aVar);
                            y yVar2 = this.f7582x0;
                            if (yVar2 != null) {
                                an.r rVar2 = this.f7581w0;
                                if (rVar2 != null) {
                                    a10 = an.p.a(yVar2.I, rVar2, an.s.f1595a);
                                    or.a.a(or.c.h(x.e(a10, "observeOn(...)"), null, null, new a(), 3), aVar);
                                    y yVar3 = this.f7582x0;
                                    if (yVar3 != null) {
                                        an.r rVar3 = this.f7581w0;
                                        if (rVar3 != null) {
                                            a11 = an.p.a(yVar3.H, rVar3, an.s.f1595a);
                                            or.a.a(or.c.h(x.e(a11, "observeOn(...)"), null, null, new b(), 3), aVar);
                                            b.a aVar2 = new b.a(g0());
                                            nk nkVar4 = this.f7583y0;
                                            if (nkVar4 != null) {
                                                androidx.appcompat.app.b create = aVar2.setView(nkVar4.f15082e).create();
                                                Intrinsics.checkNotNullExpressionValue(create, "create(...)");
                                                return create;
                                            }
                                            Intrinsics.k("binding");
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
                    Intrinsics.k("binding");
                    throw null;
                }
                Intrinsics.k("binding");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }
}
