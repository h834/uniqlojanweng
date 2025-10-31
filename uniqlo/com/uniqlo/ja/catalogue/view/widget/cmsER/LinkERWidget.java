package com.uniqlo.ja.catalogue.view.widget.cmsER;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import ek.j0;
import ek.n0;
import ek.o;
import ek.t0;
import ek.x0;
import ij.qs;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import mn.a;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import sn.p;
import yr.d;
import yr.e;
import zl.m1;
import zr.z;

/* compiled from: LinkERWidget.kt */
@Metadata
/* loaded from: classes2.dex */
public final class LinkERWidget extends ConstraintLayout {

    /* renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f11161z = 0;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final d f11162y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkERWidget(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11162y = e.a(new fp.d(context, this));
    }

    private final qs getLinkERBinding() {
        return (qs) this.f11162y.getValue();
    }

    public final void i(n0 n0Var, @NotNull m1 productListViewModel, @NotNull OkHttpClient videoOkHttpClient, boolean z10, boolean z11) {
        o oVar;
        Intrinsics.checkNotNullParameter(productListViewModel, "productListViewModel");
        Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
        if (n0Var != null) {
            getLinkERBinding().n0(n0Var);
            List<o> list = n0Var.f13139e;
            if (list != null) {
                oVar = (o) z.v(list);
            } else {
                oVar = null;
            }
            if (oVar != null) {
                if (oVar instanceof j0) {
                    qs linkERBinding = getLinkERBinding();
                    linkERBinding.C.i((j0) oVar, videoOkHttpClient, z10);
                    linkERBinding.C.setOnClickListener(new aj.e(7, productListViewModel, n0Var));
                    return;
                }
                if (oVar instanceof x0) {
                    getLinkERBinding().E.i((x0) oVar, productListViewModel, videoOkHttpClient, n0Var.f13141i, z11);
                    Unit unit = Unit.f21786a;
                } else {
                    if (oVar instanceof t0) {
                        qs linkERBinding2 = getLinkERBinding();
                        linkERBinding2.D.q((t0) oVar, videoOkHttpClient);
                        linkERBinding2.D.setOnClickListener(new p(3, productListViewModel, n0Var));
                        return;
                    }
                    new a();
                }
            }
        }
    }
}
