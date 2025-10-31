package cp;

import android.graphics.Typeface;
import com.uniqlo.sg.catalogue.R;
import ij.ph;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StyleHintAllFilterHeaderItem.kt */
/* loaded from: classes2.dex */
public final class b extends hp.a<ph> implements gp.c {
    public static final /* synthetic */ int h = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final vm.d f11188d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final wm.f f11189e;

    /* renamed from: f, reason: collision with root package name */
    public gp.b f11190f;

    /* renamed from: g, reason: collision with root package name */
    public ph f11191g;

    public b(@NotNull vm.d viewModel, @NotNull wm.f filterType) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        this.f11188d = viewModel;
        this.f11189e = filterType;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_style_hint_all_filter_header;
    }

    @Override // gp.c
    public final void j(@NotNull gp.b onToggleListener) {
        Intrinsics.checkNotNullParameter(onToggleListener, "onToggleListener");
        this.f11190f = onToggleListener;
    }

    @Override // hp.a
    public final void w(ph phVar, int i10) {
        ph viewBinding = phVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.f11191g = viewBinding;
        viewBinding.n0(this.f11189e);
        viewBinding.f15082e.setOnClickListener(new f4.d(this, 16));
        y();
        z();
    }

    public final void y() {
        gp.b bVar = this.f11190f;
        if (bVar != null) {
            if (bVar.f14952b) {
                ph phVar = this.f11191g;
                if (phVar != null) {
                    phVar.C.setImageResource(R.drawable.ic_accordion_collapse_24);
                    return;
                } else {
                    Intrinsics.k("viewBinding");
                    throw null;
                }
            }
            ph phVar2 = this.f11191g;
            if (phVar2 != null) {
                phVar2.C.setImageResource(R.drawable.ic_accordion_expand_24);
                return;
            } else {
                Intrinsics.k("viewBinding");
                throw null;
            }
        }
        Intrinsics.k("expandableGroup");
        throw null;
    }

    public final void z() {
        gp.b bVar = this.f11190f;
        if (bVar != null) {
            if (bVar.f14952b) {
                ph phVar = this.f11191g;
                if (phVar != null) {
                    phVar.E.setTypeface(Typeface.DEFAULT_BOLD);
                    return;
                } else {
                    Intrinsics.k("viewBinding");
                    throw null;
                }
            }
            ph phVar2 = this.f11191g;
            if (phVar2 != null) {
                phVar2.E.setTypeface(Typeface.DEFAULT);
                return;
            } else {
                Intrinsics.k("viewBinding");
                throw null;
            }
        }
        Intrinsics.k("expandableGroup");
        throw null;
    }
}
