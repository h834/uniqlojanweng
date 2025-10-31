package jn;

import a2.p;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import ij.il;
import jj.ie0;
import jj.je0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lj.o;
import org.jetbrains.annotations.NotNull;

/* compiled from: BarcodeTutorialFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class h extends Fragment implements ie0, je0 {

    /* renamed from: f0, reason: collision with root package name */
    public rk.d f20504f0;
    public r0.b g0;

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        l0();
        r0.b bVar = this.g0;
        if (bVar != null) {
            v f02 = f0();
            this.f20504f0 = (rk.d) p.e(f02, "requireActivity(...)", f02, bVar, rk.d.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = il.D;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        il ilVar = (il) h1.v.Y(inflater, R.layout.fragment_barcode_tutorial, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(ilVar, "inflate(...)");
        o.f(this).setSupportActionBar(ilVar.C);
        ilVar.C.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
        return ilVar.f15082e;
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
        rk.d dVar = this.f20504f0;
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
        rk.d dVar = this.f20504f0;
        if (dVar != null) {
            dVar.t(1);
        } else {
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
    }

    @Override // jj.je0
    public final boolean b() {
        return true;
    }

    @Override // jj.je0
    public final boolean e() {
        return false;
    }

    @Override // jj.je0
    public final String m() {
        return null;
    }

    @Override // jj.je0
    public final String n() {
        return null;
    }
}
