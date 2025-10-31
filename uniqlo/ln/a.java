package ln;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.h0;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.ol;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ms.z;
import org.jetbrains.annotations.NotNull;

/* compiled from: CategoryFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends wn.a {

    /* renamed from: u0, reason: collision with root package name */
    @NotNull
    public static final C0297a f22578u0;

    /* renamed from: v0, reason: collision with root package name */
    public static final /* synthetic */ ts.h<Object>[] f22579v0;

    /* renamed from: s0, reason: collision with root package name */
    @NotNull
    public final an.i f22580s0 = an.j.a(this);

    /* renamed from: t0, reason: collision with root package name */
    @NotNull
    public final yr.d f22581t0 = yr.e.a(new b());

    /* compiled from: CategoryFragment.kt */
    /* renamed from: ln.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0297a {
    }

    /* compiled from: CategoryFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function0<String> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Bundle bundle = a.this.f3302i;
            if (bundle != null) {
                return bundle.getString("arg_gender_key");
            }
            return null;
        }
    }

    static {
        ms.l lVar = new ms.l(a.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentCategoryBinding;");
        z.f23717a.getClass();
        f22579v0 = new ts.h[]{lVar};
        f22578u0 = new C0297a();
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        l0();
    }

    @Override // androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        super.K(bundle);
        if (bundle == null) {
            h0 t7 = t();
            androidx.fragment.app.a e10 = a0.a.e(t7, t7);
            String str = (String) this.f22581t0.getValue();
            Integer num = 0;
            c cVar = new c();
            Bundle bundle2 = new Bundle();
            bundle2.putString("arg_gender_key", str);
            bundle2.putBoolean("arg_should_send_event", false);
            if (num != null) {
                bundle2.putInt("arg_gender_position", num.intValue());
            }
            cVar.k0(bundle2);
            e10.e(R.id.container, cVar, null);
            e10.c(null);
            e10.g();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LayoutInflater from = LayoutInflater.from(u());
        int i10 = ol.D;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        ol olVar = (ol) v.Y(from, R.layout.fragment_category, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(olVar, "inflate(...)");
        ts.h<?>[] hVarArr = f22579v0;
        ts.h<?> hVar = hVarArr[0];
        an.i iVar = this.f22580s0;
        iVar.b(this, hVar, olVar);
        return ((ol) iVar.a(this, hVarArr[0])).f15082e;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean S(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            f0().onBackPressed();
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        i.c f10 = lj.o.f(this);
        f10.setSupportActionBar(((ol) this.f22580s0.a(this, f22579v0[0])).C);
        i.a supportActionBar = f10.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.m(true);
            supportActionBar.n();
        }
    }

    @Override // wn.a
    @NotNull
    public final String v0() {
        return "";
    }

    @Override // wn.a
    public final void y0() {
    }
}
