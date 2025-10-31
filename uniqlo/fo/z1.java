package fo;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.media3.ui.PlayerView;
import com.github.chrisbanes.photoview.PhotoView;
import com.uniqlo.sg.catalogue.R;
import dn.g;
import ij.xd;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductZoomImagePagerAdapter.kt */
/* loaded from: classes2.dex */
public final class z1 extends c5.a {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final Context f14408c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final yl.a f14409d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14410e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final OkHttpClient f14411f;

    /* renamed from: g, reason: collision with root package name */
    public final float f14412g;
    public int h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final ArrayList f14413i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f14414j;

    /* renamed from: k, reason: collision with root package name */
    public dn.b f14415k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f14416l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f14417m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f14418n;

    public z1(@NotNull Context context, @NotNull yl.a viewModel, @NotNull wl.i1 productViewModel, @NotNull OkHttpClient videoOkHttpClient, float f10, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(productViewModel, "productViewModel");
        Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
        this.f14408c = context;
        this.f14409d = viewModel;
        this.f14410e = productViewModel;
        this.f14411f = videoOkHttpClient;
        this.f14412g = f10;
        this.h = i10;
        this.f14413i = new ArrayList();
        this.f14414j = new LinkedHashMap();
        dn.g gVar = dn.g.f12149c;
        this.f14417m = g.a.a();
    }

    @Override // c5.a
    public final void a(@NotNull ViewGroup container, int i10, @NotNull Object obj) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
        container.removeView((View) obj);
    }

    @Override // c5.a
    public final int c() {
        return this.f14413i.size();
    }

    @Override // c5.a
    public final int d(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        return -2;
    }

    @Override // c5.a
    @NotNull
    public final Object f(@NotNull ViewGroup container, int i10) {
        Intrinsics.checkNotNullParameter(container, "container");
        LayoutInflater from = LayoutInflater.from(this.f14408c);
        int i11 = xd.F;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        xd xdVar = (xd) h1.v.Y(from, R.layout.cell_product_zoom_image, container, true, null);
        Intrinsics.checkNotNullExpressionValue(xdVar, "inflate(...)");
        this.f14414j.put(Integer.valueOf(i10), xdVar);
        n(i10);
        ArrayList arrayList = this.f14413i;
        if (((xl.l0) arrayList.get(i10)).a()) {
            PhotoView photoView = xdVar.C;
            String str = ((xl.l0) arrayList.get(i10)).f35966a;
            Intrinsics.c(photoView);
            lj.z.d(photoView, str, str, null, Integer.valueOf(R.drawable.ic_noimage_gray), Integer.valueOf(R.drawable.ic_noimage_gray), false, false, false, new w1(this, i10), 1740);
            photoView.setMaximumScale(4.0f);
            photoView.getAttacher().f38203z = new i2.c(8, photoView, this);
            photoView.setOnDoubleTapListener(new x1(photoView, this));
        }
        if (i10 == this.h) {
            m(i10);
        }
        View view = xdVar.f15082e;
        Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
        return view;
    }

    @Override // c5.a
    public final boolean g(@NotNull View view, @NotNull Object obj) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(obj, "obj");
        return Intrinsics.a(view, obj);
    }

    public final void m(int i10) {
        LinkedHashMap linkedHashMap = this.f14414j;
        if (linkedHashMap.get(Integer.valueOf(i10)) == null) {
            return;
        }
        ArrayList arrayList = this.f14413i;
        if (((xl.l0) arrayList.get(i10)).b()) {
            LinkedHashMap linkedHashMap2 = u2.f14356a;
            if (!u2.b(((xl.l0) arrayList.get(i10)).f35967b).f12155c) {
                xl.l0 l0Var = (xl.l0) arrayList.get(i10);
                if (l0Var.a()) {
                    p(i10);
                } else {
                    n(i10);
                }
                if (this.f14415k == null) {
                    this.f14415k = new dn.b(this.f14408c, this.f14411f);
                    vt.a.f33658a.a("create VideoPlayer", new Object[0]);
                }
                dn.b bVar = this.f14415k;
                if (bVar != null) {
                    Object obj = linkedHashMap.get(Integer.valueOf(i10));
                    Intrinsics.d(obj, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.databinding.CellProductZoomImageBinding");
                    PlayerView productVideo = ((xd) obj).D;
                    Intrinsics.checkNotNullExpressionValue(productVideo, "productVideo");
                    String str = l0Var.f35967b;
                    dn.b.a(bVar, productVideo, str, u2.b(str), true, true, new y1(this, i10), null, false, 192);
                    return;
                }
                return;
            }
        }
        p(i10);
    }

    public final void n(int i10) {
        xd xdVar = (xd) this.f14414j.get(Integer.valueOf(i10));
        if (xdVar != null) {
            PhotoView productImage = xdVar.C;
            Intrinsics.checkNotNullExpressionValue(productImage, "productImage");
            lj.s0.h(productImage);
            PlayerView productVideo = xdVar.D;
            Intrinsics.checkNotNullExpressionValue(productVideo, "productVideo");
            lj.s0.h(productVideo);
            ConstraintLayout videoLoadFailed = xdVar.E;
            Intrinsics.checkNotNullExpressionValue(videoLoadFailed, "videoLoadFailed");
            lj.s0.h(videoLoadFailed);
        }
    }

    public final void o() {
        ArrayList arrayList = this.f14413i;
        if (!((xl.l0) arrayList.get(this.h)).b()) {
            p(this.h);
            return;
        }
        int i10 = this.h;
        LinkedHashMap linkedHashMap = u2.f14356a;
        if (u2.b(((xl.l0) arrayList.get(i10)).f35967b).f12155c) {
            q(this.h);
            return;
        }
        if (this.f14416l) {
            dn.b bVar = this.f14415k;
            if (bVar != null) {
                bVar.d();
                return;
            }
            return;
        }
        m(this.h);
    }

    public final void p(int i10) {
        xd xdVar = (xd) this.f14414j.get(Integer.valueOf(i10));
        if (xdVar != null) {
            PlayerView productVideo = xdVar.D;
            Intrinsics.checkNotNullExpressionValue(productVideo, "productVideo");
            PhotoView productImage = xdVar.C;
            Intrinsics.checkNotNullExpressionValue(productImage, "productImage");
            an.h2.b(productVideo, productImage);
            ConstraintLayout videoLoadFailed = xdVar.E;
            Intrinsics.checkNotNullExpressionValue(videoLoadFailed, "videoLoadFailed");
            lj.s0.h(videoLoadFailed);
        }
    }

    public final void q(int i10) {
        dn.b bVar = this.f14415k;
        if (bVar != null) {
            bVar.e();
        }
        if (((xl.l0) this.f14413i.get(i10)).a()) {
            p(i10);
        } else {
            n(i10);
        }
        this.f14416l = false;
    }
}
