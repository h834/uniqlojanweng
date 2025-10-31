package qo;

import android.view.View;
import android.view.ViewStub;
import com.uniqlo.sg.catalogue.R;
import ij.y2;
import kotlin.jvm.internal.Intrinsics;
import net.cachapa.expandablelayout.ExpandableLayout;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExpandableFilterItem.kt */
/* loaded from: classes2.dex */
public abstract class c0 extends hp.a<y2> {

    /* renamed from: d, reason: collision with root package name */
    public final dm.w f28643d;

    /* renamed from: e, reason: collision with root package name */
    public final int f28644e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final em.b f28645f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f28646g;
    public y2 h;

    public c0(dm.w wVar, int i10, @NotNull em.b type, boolean z10) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.f28643d = wVar;
        this.f28644e = i10;
        this.f28645f = type;
        this.f28646g = z10;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_filter_expandable;
    }

    @Override // hp.a, gp.i
    @NotNull
    /* renamed from: x */
    public final hp.b<y2> n(@NotNull View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        hp.b<y2> n10 = super.n(itemView);
        n10.o(false);
        Intrinsics.checkNotNullExpressionValue(n10, "apply(...)");
        return n10;
    }

    @Override // hp.a
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void w(@NotNull y2 viewBinding, int i10) {
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        Intrinsics.checkNotNullParameter(viewBinding, "<set-?>");
        this.h = viewBinding;
        y2 z10 = z();
        dm.w wVar = this.f28643d;
        z10.n0(wVar);
        h1.x content = z().C;
        Intrinsics.checkNotNullExpressionValue(content, "content");
        Intrinsics.checkNotNullParameter(content, "<this>");
        ViewStub viewStub = content.f15100a;
        if (viewStub != null) {
            viewStub.setLayoutResource(this.f28644e);
            viewStub.inflate();
        }
        if (!this.f28646g && !z().D.a()) {
            ExpandableLayout expandableLayout = z().D;
            if (expandableLayout.a()) {
                expandableLayout.b(false);
            } else {
                expandableLayout.b(true);
            }
        }
        if (wVar != null) {
            wVar.f12096d.c(an.o1.f1589a);
        }
    }

    @NotNull
    public final y2 z() {
        y2 y2Var = this.h;
        if (y2Var != null) {
            return y2Var;
        }
        Intrinsics.k("binding");
        throw null;
    }
}
