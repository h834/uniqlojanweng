package fo;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.b;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import jj.ie0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoginConfirmationDialogFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class p extends androidx.fragment.app.n implements ie0 {
    public static final /* synthetic */ int A0 = 0;

    /* renamed from: v0, reason: collision with root package name */
    public r0.b f14197v0;

    /* renamed from: w0, reason: collision with root package name */
    public wl.i1 f14198w0;

    /* renamed from: x0, reason: collision with root package name */
    public mk.v f14199x0;

    /* renamed from: y0, reason: collision with root package name */
    public pm.l0 f14200y0;

    /* renamed from: z0, reason: collision with root package name */
    public tl.j f14201z0;

    /* compiled from: LoginConfirmationDialogFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        @NotNull
        public static p a(@NotNull String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            p pVar = new p();
            Bundle bundle = new Bundle(1);
            bundle.putString("title", title);
            pVar.k0(bundle);
            return pVar;
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f14197v0;
        if (bVar != null) {
            androidx.fragment.app.v f02 = f0();
            this.f14198w0 = (wl.i1) a2.p.e(f02, "requireActivity(...)", f02, bVar, wl.i1.class);
            r0.b bVar2 = this.f14197v0;
            if (bVar2 != null) {
                androidx.fragment.app.v f03 = f0();
                this.f14199x0 = (mk.v) a2.p.e(f03, "requireActivity(...)", f03, bVar2, mk.v.class);
                r0.b bVar3 = this.f14197v0;
                if (bVar3 != null) {
                    androidx.fragment.app.v f04 = f0();
                    this.f14200y0 = (pm.l0) a2.p.e(f04, "requireActivity(...)", f04, bVar3, pm.l0.class);
                    r0.b bVar4 = this.f14197v0;
                    if (bVar4 != null) {
                        androidx.fragment.app.v f05 = f0();
                        this.f14201z0 = (tl.j) a2.p.e(f05, "requireActivity(...)", f05, bVar4, tl.j.class);
                        return;
                    } else {
                        Intrinsics.k("viewModelFactory");
                        throw null;
                    }
                }
                Intrinsics.k("viewModelFactory");
                throw null;
            }
            Intrinsics.k("viewModelFactory");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        String str;
        b.a aVar = new b.a(g0(), R.style.CustomDialog);
        aVar.b(R.string.text_login);
        Bundle bundle2 = this.f3302i;
        if (bundle2 != null) {
            str = bundle2.getString("title");
        } else {
            str = null;
        }
        aVar.f2134a.f2115f = str;
        androidx.appcompat.app.b create = aVar.setPositiveButton(R.string.text_login, new u9.b1(this, 2)).setNegativeButton(R.string.text_cancel, null).create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        return create;
    }
}
