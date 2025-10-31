package fo;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.media3.ui.PlayerView;
import com.uniqlo.sg.catalogue.R;
import dn.g;
import ij.v9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductImagePagerAdapter.kt */
/* loaded from: classes2.dex */
public final class v1 extends c5.a {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final Context f14363c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14364d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final OkHttpClient f14365e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final Function0<Unit> f14366f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final ArrayList f14367g;
    public int h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f14368i;

    /* renamed from: j, reason: collision with root package name */
    public dn.b f14369j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f14370k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f14371l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f14372m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f14373n;

    public v1(@NotNull Context context, @NotNull wl.i1 viewModel, @NotNull OkHttpClient videoOkHttpClient, @NotNull d1 firstLoadCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
        Intrinsics.checkNotNullParameter(firstLoadCallback, "firstLoadCallback");
        this.f14363c = context;
        this.f14364d = viewModel;
        this.f14365e = videoOkHttpClient;
        this.f14366f = firstLoadCallback;
        this.f14367g = new ArrayList();
        this.f14368i = new LinkedHashMap();
        dn.g gVar = dn.g.f12149c;
        this.f14371l = g.a.a();
        this.f14373n = true;
    }

    @Override // c5.a
    public final void a(@NotNull ViewGroup container, int i10, @NotNull Object obj) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
        container.removeView((ConstraintLayout) obj);
    }

    @Override // c5.a
    public final int c() {
        return this.f14367g.size();
    }

    @Override // c5.a
    public final int d(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        return -2;
    }

    @Override // c5.a
    @NotNull
    public final Object f(@NotNull ViewGroup container, int i10) {
        boolean z10;
        boolean z11;
        Intrinsics.checkNotNullParameter(container, "container");
        LayoutInflater from = LayoutInflater.from(this.f14363c);
        int i11 = v9.H;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        String str = null;
        v9 v9Var = (v9) h1.v.Y(from, R.layout.cell_product_image, container, true, null);
        Intrinsics.checkNotNullExpressionValue(v9Var, "inflate(...)");
        v9Var.o0(this.f14364d);
        v9Var.n0(Integer.valueOf(i10));
        this.f14368i.put(Integer.valueOf(i10), v9Var);
        n(i10);
        ArrayList arrayList = this.f14367g;
        xl.l0 l0Var = (xl.l0) arrayList.get(i10);
        if (l0Var != null && l0Var.a()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (i10 != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            ImageView productImage = v9Var.C;
            Intrinsics.checkNotNullExpressionValue(productImage, "productImage");
            xl.l0 l0Var2 = (xl.l0) arrayList.get(i10);
            if (l0Var2 != null) {
                str = l0Var2.f35966a;
            }
            lj.z.d(productImage, str, null, lj.m0.MAIN, null, null, false, z11, false, new s1(this, i10), 1786);
        }
        if (i10 == this.h) {
            m(i10);
        }
        View view = v9Var.f15082e;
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
        boolean z10;
        boolean z11;
        String str;
        LinkedHashMap linkedHashMap = this.f14368i;
        if (linkedHashMap.get(Integer.valueOf(i10)) == null) {
            return;
        }
        if (this.f14364d.m4) {
            ArrayList arrayList = this.f14367g;
            xl.l0 l0Var = (xl.l0) arrayList.get(i10);
            if (l0Var != null && !l0Var.b()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                xl.l0 l0Var2 = (xl.l0) arrayList.get(i10);
                if (l0Var2 != null && (str = l0Var2.f35967b) != null) {
                    z11 = u2.b(str).f12155c;
                } else {
                    z11 = false;
                }
                if (!z11) {
                    xl.l0 l0Var3 = (xl.l0) arrayList.get(i10);
                    if (l0Var3 != null) {
                        if (l0Var3.a()) {
                            q(i10);
                        } else {
                            n(i10);
                        }
                        if (this.f14369j == null) {
                            this.f14369j = new dn.b(this.f14363c, this.f14365e);
                            vt.a.f33658a.a("create VideoPlayer", new Object[0]);
                        }
                        dn.b bVar = this.f14369j;
                        if (bVar != null) {
                            Object obj = linkedHashMap.get(Integer.valueOf(i10));
                            Intrinsics.d(obj, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.databinding.CellProductImageBinding");
                            PlayerView productVideo = ((v9) obj).D;
                            Intrinsics.checkNotNullExpressionValue(productVideo, "productVideo");
                            LinkedHashMap linkedHashMap2 = u2.f14356a;
                            String str2 = l0Var3.f35967b;
                            dn.b.a(bVar, productVideo, str2, u2.b(str2), true, true, new t1(this, i10), new u1(this), false, 128);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
        q(i10);
    }

    public final void n(int i10) {
        v9 v9Var = (v9) this.f14368i.get(Integer.valueOf(i10));
        if (v9Var != null) {
            ImageView productImage = v9Var.C;
            Intrinsics.checkNotNullExpressionValue(productImage, "productImage");
            lj.s0.h(productImage);
            PlayerView productVideo = v9Var.D;
            Intrinsics.checkNotNullExpressionValue(productVideo, "productVideo");
            lj.s0.h(productVideo);
            ConstraintLayout videoLoadFailed = v9Var.E;
            Intrinsics.checkNotNullExpressionValue(videoLoadFailed, "videoLoadFailed");
            lj.s0.h(videoLoadFailed);
        }
    }

    public final void o() {
        boolean z10;
        String str;
        ArrayList arrayList = this.f14367g;
        int size = arrayList.size();
        int i10 = this.h;
        if (size <= i10) {
            return;
        }
        if (this.f14364d.m4) {
            xl.l0 l0Var = (xl.l0) arrayList.get(i10);
            boolean z11 = false;
            if (l0Var != null && !l0Var.b()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                if (this.f14372m) {
                    r(this.h);
                    return;
                }
                xl.l0 l0Var2 = (xl.l0) arrayList.get(this.h);
                if (l0Var2 != null && (str = l0Var2.f35967b) != null) {
                    z11 = u2.b(str).f12155c;
                }
                if (z11) {
                    s(this.h);
                    return;
                }
                if (this.f14370k) {
                    dn.b bVar = this.f14369j;
                    if (bVar != null) {
                        bVar.d();
                        return;
                    }
                    return;
                }
                m(this.h);
                return;
            }
        }
        q(this.h);
    }

    public final void p(@NotNull List<xl.l0> productImageList) {
        boolean z10;
        Intrinsics.checkNotNullParameter(productImageList, "productImageList");
        ArrayList arrayList = this.f14367g;
        if (Intrinsics.a(arrayList, productImageList)) {
            return;
        }
        arrayList.clear();
        arrayList.addAll(productImageList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            xl.l0 l0Var = (xl.l0) it.next();
            if (l0Var != null) {
                LinkedHashMap linkedHashMap = u2.f14356a;
                String videoUrl = l0Var.f35967b;
                Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
                if (videoUrl.length() > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    String a10 = u2.a(videoUrl);
                    vt.a.f33658a.a(a0.a.k("removePlayerData: ", a10), new Object[0]);
                    u2.f14356a.remove(a10);
                }
            }
        }
        s(this.h);
        this.h = 0;
        this.f14368i.clear();
        h();
    }

    public final void q(int i10) {
        v9 v9Var = (v9) this.f14368i.get(Integer.valueOf(i10));
        if (v9Var != null) {
            PlayerView productVideo = v9Var.D;
            Intrinsics.checkNotNullExpressionValue(productVideo, "productVideo");
            ImageView productImage = v9Var.C;
            Intrinsics.checkNotNullExpressionValue(productImage, "productImage");
            an.h2.b(productVideo, productImage);
            ConstraintLayout videoLoadFailed = v9Var.E;
            Intrinsics.checkNotNullExpressionValue(videoLoadFailed, "videoLoadFailed");
            lj.s0.h(videoLoadFailed);
        }
    }

    public final void r(int i10) {
        if (!this.f14371l) {
            q(i10);
            return;
        }
        v9 v9Var = (v9) this.f14368i.get(Integer.valueOf(i10));
        if (v9Var != null) {
            ImageView productImage = v9Var.C;
            Intrinsics.checkNotNullExpressionValue(productImage, "productImage");
            lj.s0.h(productImage);
            PlayerView productVideo = v9Var.D;
            Intrinsics.checkNotNullExpressionValue(productVideo, "productVideo");
            lj.s0.h(productVideo);
            ConstraintLayout videoLoadFailed = v9Var.E;
            Intrinsics.checkNotNullExpressionValue(videoLoadFailed, "videoLoadFailed");
            lj.s0.i(videoLoadFailed);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
    
        if (r0.a() == true) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(int i10) {
        boolean z10;
        dn.b bVar = this.f14369j;
        if (bVar != null) {
            bVar.e();
        }
        xl.l0 l0Var = (xl.l0) zr.z.w(i10, this.f14367g);
        if (l0Var != null) {
            z10 = true;
        }
        z10 = false;
        if (z10) {
            q(i10);
        } else {
            n(i10);
        }
        this.f14370k = false;
        this.f14372m = false;
    }
}
