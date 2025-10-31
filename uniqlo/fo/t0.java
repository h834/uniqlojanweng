package fo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowMetrics;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.b;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.facebook.stetho.websocket.CloseCodes;
import com.fastretailing.data.collection.entity.RegistrationItem;
import com.fastretailing.data.common.QueueItException;
import com.fastretailing.data.product.entity.ProductIds;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import com.queue_it.androidsdk.QueueITException;
import com.skydoves.balloon.radius.RadiusLayout;
import com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity;
import com.uniqlo.ja.catalogue.view.mobile.reviewlist.ReviewListActivity;
import com.uniqlo.ja.catalogue.view.mobile.store.StoreActivity;
import com.uniqlo.ja.catalogue.view.widget.InfinitePagerTabLayout;
import com.uniqlo.ja.catalogue.view.widget.SimilarProductsTableView;
import com.uniqlo.sg.catalogue.R;
import dn.g;
import fo.k1;
import fo.p;
import gk.o;
import go.d;
import hj.d;
import ho.g;
import ij.hc;
import ij.j8;
import ij.l9;
import ij.la;
import ij.lc;
import ij.mn;
import ij.nb;
import ij.nc;
import ij.pc;
import ij.te;
import ij.vb;
import ij.zb;
import il.a;
import io.b;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import kn.a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import qn.a;
import rj.d;
import tn.a;
import v0.e0;
import vt.a;
import w7.d0;
import w7.v;
import wl.i1;
import xl.t;
import yr.h;

/* compiled from: ProductFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class t0 extends wn.a implements tn.b {

    /* renamed from: b1, reason: collision with root package name */
    public static final /* synthetic */ int f14230b1 = 0;
    public wl.i1 A0;
    public wl.e B0;
    public wl.k C0;
    public wl.h2 D0;
    public wl.s E0;
    public vm.f F0;
    public zk.d G0;
    public mn H0;
    public fo.k1 I0;
    public fo.v1 J0;
    public rk.d N0;
    public Integer P0;
    public boolean Q0;
    public boolean R0;
    public View X0;
    public boolean Y0;
    public io.b Z0;

    /* renamed from: s0, reason: collision with root package name */
    public boolean f14232s0;

    /* renamed from: t0, reason: collision with root package name */
    public an.a0 f14233t0;

    /* renamed from: u0, reason: collision with root package name */
    public hj.b f14234u0;

    /* renamed from: v0, reason: collision with root package name */
    public an.i1 f14235v0;

    /* renamed from: w0, reason: collision with root package name */
    public an.r f14236w0;

    /* renamed from: x0, reason: collision with root package name */
    public OkHttpClient f14237x0;

    /* renamed from: y0, reason: collision with root package name */
    public k7.b f14238y0;

    /* renamed from: z0, reason: collision with root package name */
    public w7.b f14239z0;

    @NotNull
    public final Point K0 = new Point();

    @NotNull
    public final xq.a L0 = new xq.a();

    @NotNull
    public final xq.a M0 = new xq.a();

    @NotNull
    public final xq.a O0 = new xq.a();

    @NotNull
    public final dj.a S0 = new dj.a(this, ms.z.a(fo.k.class));

    @NotNull
    public final an.x0<Unit> T0 = new an.x0<>(new z2());

    @NotNull
    public final yr.d U0 = yr.e.a(new a3());

    @NotNull
    public final dj.a V0 = new dj.a(this, ms.z.a(jo.a.class));

    @NotNull
    public final dj.a W0 = new dj.a(this, ms.z.a(e3.class));

    /* renamed from: a1, reason: collision with root package name */
    @NotNull
    public final an.y0<Unit, Pair<LayoutInflater, ViewGroup>> f14231a1 = new an.y0<>(new a());

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function1<Pair<? extends LayoutInflater, ? extends ViewGroup>, Unit> {
        public a() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends LayoutInflater, ? extends ViewGroup> pair) {
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            Integer num;
            String str6;
            boolean z10;
            Unit unit;
            String string;
            Serializable serializable;
            String string2;
            Pair<? extends LayoutInflater, ? extends ViewGroup> pair2 = pair;
            Intrinsics.checkNotNullParameter(pair2, "<name for destructuring parameter 0>");
            LayoutInflater layoutInflater = (LayoutInflater) pair2.f21784a;
            ViewGroup viewGroup = (ViewGroup) pair2.f21785b;
            int i10 = mn.P;
            DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
            int i11 = 0;
            mn mnVar = (mn) h1.v.Y(layoutInflater, R.layout.fragment_product, viewGroup, false, null);
            Intrinsics.checkNotNullExpressionValue(mnVar, "inflate(...)");
            final t0 t0Var = t0.this;
            t0Var.H0 = mnVar;
            if (mnVar != null) {
                wl.i1 i1Var = t0Var.A0;
                if (i1Var != null) {
                    mnVar.q0(i1Var);
                    mn mnVar2 = t0Var.H0;
                    if (mnVar2 != null) {
                        v.a aVar = w7.v.Companion;
                        wl.i1 i1Var2 = t0Var.A0;
                        if (i1Var2 != null) {
                            String f02 = i1Var2.f0();
                            aVar.getClass();
                            mnVar2.n0(v.a.a(f02));
                            i.c f10 = lj.o.f(t0Var);
                            mn mnVar3 = t0Var.H0;
                            if (mnVar3 != null) {
                                f10.setSupportActionBar(mnVar3.J);
                                mn mnVar4 = t0Var.H0;
                                if (mnVar4 != null) {
                                    mnVar4.J.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
                                    Fragment fragment = t0Var.D;
                                    int i12 = 2;
                                    if (fragment != null && (fragment instanceof fo.g2)) {
                                        mn mnVar5 = t0Var.H0;
                                        if (mnVar5 != null) {
                                            mnVar5.J.setNavigationOnClickListener(new s9.b(t0Var, i12));
                                        } else {
                                            Intrinsics.k("binding");
                                            throw null;
                                        }
                                    }
                                    wl.i1 i1Var3 = t0Var.A0;
                                    if (i1Var3 != null) {
                                        String F0 = t0Var.F0();
                                        boolean g4 = lj.i.g(f10);
                                        Intrinsics.checkNotNullParameter(f10, "<this>");
                                        Object systemService = f10.getSystemService("location");
                                        Intrinsics.d(systemService, "null cannot be cast to non-null type android.location.LocationManager");
                                        boolean isProviderEnabled = ((LocationManager) systemService).isProviderEnabled("gps");
                                        Bundle bundle = t0Var.f3302i;
                                        if (bundle != null) {
                                            str = bundle.getString("colorDisplayCode");
                                        } else {
                                            str = null;
                                        }
                                        Bundle bundle2 = t0Var.f3302i;
                                        if (bundle2 != null) {
                                            str2 = bundle2.getString("sizeDisplayCode");
                                        } else {
                                            str2 = null;
                                        }
                                        Bundle bundle3 = t0Var.f3302i;
                                        if (bundle3 != null) {
                                            str3 = bundle3.getString("pldDisplayCode");
                                        } else {
                                            str3 = null;
                                        }
                                        Bundle bundle4 = t0Var.f3302i;
                                        if (bundle4 != null) {
                                            str4 = bundle4.getString("category");
                                        } else {
                                            str4 = null;
                                        }
                                        String E0 = t0Var.E0();
                                        Bundle bundle5 = t0Var.f3302i;
                                        if (bundle5 != null) {
                                            str5 = bundle5.getString("semiOrderMode");
                                        } else {
                                            str5 = null;
                                        }
                                        Bundle bundle6 = t0Var.f3302i;
                                        if (bundle6 != null && (string2 = bundle6.getString("alternationType")) != null) {
                                            num = Integer.valueOf(Integer.parseInt(string2));
                                        } else {
                                            num = null;
                                        }
                                        Bundle bundle7 = t0Var.f3302i;
                                        if (bundle7 != null) {
                                            str6 = bundle7.getString("alternationLength");
                                        } else {
                                            str6 = null;
                                        }
                                        Bundle bundle8 = t0Var.f3302i;
                                        if (bundle8 != null) {
                                            z10 = bundle8.getBoolean("fromScan", false);
                                        } else {
                                            z10 = false;
                                        }
                                        i1Var3.W1(F0, g4, isProviderEnabled, str, str2, str3, str4, E0, str5, num, str6, z10);
                                        wl.i1 i1Var4 = t0Var.A0;
                                        if (i1Var4 != null) {
                                            i1Var4.f34636y.c0();
                                            wl.i1 i1Var5 = t0Var.A0;
                                            if (i1Var5 != null) {
                                                Intrinsics.checkNotNullParameter("l4", "page");
                                                Intrinsics.checkNotNullParameter("app", "appType");
                                                if (i1Var5.L.V0()) {
                                                    i1Var5.N.C1("l4");
                                                }
                                                wl.i1 i1Var6 = t0Var.A0;
                                                if (i1Var6 != null) {
                                                    i1Var6.N();
                                                    wl.i1 i1Var7 = t0Var.A0;
                                                    if (i1Var7 != null) {
                                                        i1Var7.f34642z.G3();
                                                        wl.i1 i1Var8 = t0Var.A0;
                                                        if (i1Var8 != null) {
                                                            a.C0237a.a(i1Var8.C, false, false, false, 7);
                                                            t0Var.L0();
                                                            mn mnVar6 = t0Var.H0;
                                                            if (mnVar6 != null) {
                                                                ViewPager viewPager = mnVar6.E.F;
                                                                Context g0 = t0Var.g0();
                                                                Intrinsics.checkNotNullExpressionValue(g0, "requireContext(...)");
                                                                wl.i1 i1Var9 = t0Var.A0;
                                                                if (i1Var9 != null) {
                                                                    OkHttpClient okHttpClient = t0Var.f14237x0;
                                                                    if (okHttpClient != null) {
                                                                        fo.v1 v1Var = new fo.v1(g0, i1Var9, okHttpClient, new fo.d1(t0Var));
                                                                        t0Var.J0 = v1Var;
                                                                        viewPager.setAdapter(v1Var);
                                                                        viewPager.setOffscreenPageLimit(2);
                                                                        ArrayList arrayList = viewPager.f5877c0;
                                                                        if (arrayList != null) {
                                                                            arrayList.clear();
                                                                        }
                                                                        viewPager.b(new fo.e1(t0Var));
                                                                        mn mnVar7 = t0Var.H0;
                                                                        if (mnVar7 != null) {
                                                                            ViewPager imagePager = mnVar7.E.F;
                                                                            Intrinsics.checkNotNullExpressionValue(imagePager, "imagePager");
                                                                            lj.s0.h(imagePager);
                                                                            RadiusLayout radiusLayout = t0Var.V0.getValue().f1033c.f6831d;
                                                                            Intrinsics.checkNotNullExpressionValue(radiusLayout, "binding.balloonCard");
                                                                            ((ImageView) radiusLayout.findViewById(R.id.close_button)).setOnClickListener(new fo.p0(t0Var, i11));
                                                                            RadiusLayout radiusLayout2 = t0Var.G0().f1033c.f6831d;
                                                                            Intrinsics.checkNotNullExpressionValue(radiusLayout2, "binding.balloonCard");
                                                                            ((ImageView) radiusLayout2.findViewById(R.id.close_button)).setOnClickListener(new f4.e(t0Var, 10));
                                                                            mn mnVar8 = t0Var.H0;
                                                                            if (mnVar8 != null) {
                                                                                mnVar8.I.setOnScrollChangeListener(new fo.q0(i11, t0Var));
                                                                                Bundle bundle9 = t0Var.f3302i;
                                                                                if (bundle9 != null && (string = bundle9.getString("sharedElementImageUrl")) != null) {
                                                                                    mn mnVar9 = t0Var.H0;
                                                                                    if (mnVar9 != null) {
                                                                                        ImageView imageView = mnVar9.E.G;
                                                                                        Intrinsics.c(imageView);
                                                                                        Bundle bundle10 = t0Var.f3302i;
                                                                                        if (bundle10 != null) {
                                                                                            serializable = bundle10.getSerializable("sharedElementImageSize");
                                                                                        } else {
                                                                                            serializable = null;
                                                                                        }
                                                                                        Intrinsics.d(serializable, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.ext.RequestSize");
                                                                                        lj.z.d(imageView, string, null, (lj.m0) serializable, null, null, true, false, false, new fo.f1(t0Var), 1722);
                                                                                        unit = Unit.f21786a;
                                                                                    } else {
                                                                                        Intrinsics.k("binding");
                                                                                        throw null;
                                                                                    }
                                                                                } else {
                                                                                    unit = null;
                                                                                }
                                                                                if (unit == null) {
                                                                                    t0Var.A0();
                                                                                }
                                                                                fo.k1 k1Var = t0Var.I0;
                                                                                if (k1Var != null) {
                                                                                    wl.i1 viewModel = t0Var.A0;
                                                                                    if (viewModel != null) {
                                                                                        vm.f filterViewModel = t0Var.F0;
                                                                                        if (filterViewModel != null) {
                                                                                            mn mnVar10 = t0Var.H0;
                                                                                            if (mnVar10 != null) {
                                                                                                RecyclerView contentList = mnVar10.F;
                                                                                                Intrinsics.checkNotNullExpressionValue(contentList, "contentList");
                                                                                                mn mnVar11 = t0Var.H0;
                                                                                                if (mnVar11 != null) {
                                                                                                    RecyclerView topBannerList = mnVar11.K;
                                                                                                    Intrinsics.checkNotNullExpressionValue(topBannerList, "topBannerList");
                                                                                                    mn mnVar12 = t0Var.H0;
                                                                                                    if (mnVar12 != null) {
                                                                                                        ViewPager imagePager2 = mnVar12.E.F;
                                                                                                        Intrinsics.checkNotNullExpressionValue(imagePager2, "imagePager");
                                                                                                        fn.a navigator = t0Var.w0();
                                                                                                        an.a0 featureFlagsConfiguration = t0Var.C0();
                                                                                                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                                                                                                        Intrinsics.checkNotNullParameter(filterViewModel, "filterViewModel");
                                                                                                        Intrinsics.checkNotNullParameter(contentList, "contentList");
                                                                                                        Intrinsics.checkNotNullParameter(topBannerList, "topBannerList");
                                                                                                        Intrinsics.checkNotNullParameter(imagePager2, "imagePager");
                                                                                                        Intrinsics.checkNotNullParameter(navigator, "navigator");
                                                                                                        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                                                                                                        k1Var.O = viewModel;
                                                                                                        k1Var.P = navigator;
                                                                                                        k1Var.Q = featureFlagsConfiguration;
                                                                                                        k1Var.f14119c = new fo.d0(viewModel, new fo.m1(viewModel, imagePager2));
                                                                                                        k1Var.f14120d = new fo.h2(viewModel);
                                                                                                        Context context = contentList.getContext();
                                                                                                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                                                                                        gp.l lVar = k1Var.f14125j;
                                                                                                        String string3 = context.getString(R.string.text_product_detail_description_materials_care_title);
                                                                                                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                                                                                        wl.i1 i1Var10 = k1Var.O;
                                                                                                        if (i1Var10 != null) {
                                                                                                            gp.b bVar = new gp.b(new fo.v(i1Var10, string3, "accordion_material"));
                                                                                                            wl.i1 i1Var11 = k1Var.O;
                                                                                                            if (i1Var11 != null) {
                                                                                                                bVar.q(new fo.a2(i1Var11));
                                                                                                                lVar.q(bVar);
                                                                                                                Context context2 = contentList.getContext();
                                                                                                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                                                                                                gp.l lVar2 = k1Var.f14126k;
                                                                                                                String string4 = context2.getString(R.string.text_product_detail_description_delivery_exchange_and_return_title);
                                                                                                                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                                                                                                                wl.i1 i1Var12 = k1Var.O;
                                                                                                                if (i1Var12 != null) {
                                                                                                                    gp.b bVar2 = new gp.b(new fo.v(i1Var12, string4, "accordion_material"));
                                                                                                                    wl.i1 i1Var13 = k1Var.O;
                                                                                                                    if (i1Var13 != null) {
                                                                                                                        fn.a aVar2 = k1Var.P;
                                                                                                                        if (aVar2 != null) {
                                                                                                                            an.a0 a0Var = k1Var.Q;
                                                                                                                            if (a0Var != null) {
                                                                                                                                bVar2.q(new fo.j0(context2, i1Var13, aVar2, a0Var));
                                                                                                                                lVar2.q(bVar2);
                                                                                                                                k1Var.f14131p = new fo.e2(viewModel);
                                                                                                                                k1Var.f14132q = new fo.l2(viewModel);
                                                                                                                                k1Var.f14136v = new fo.m2(viewModel);
                                                                                                                                k1Var.f14133r = new fo.p2(viewModel);
                                                                                                                                new fo.r2(viewModel);
                                                                                                                                k1Var.f14135t = new fo.o2(viewModel);
                                                                                                                                k1Var.u = new fo.f2(viewModel);
                                                                                                                                k1Var.f14134s = new k1.a<>(new fo.m0(viewModel));
                                                                                                                                gp.l lVar3 = k1Var.f14137w;
                                                                                                                                hp.a[] aVarArr = new hp.a[3];
                                                                                                                                fo.p2 p2Var = k1Var.f14133r;
                                                                                                                                if (p2Var != null) {
                                                                                                                                    aVarArr[0] = p2Var;
                                                                                                                                    fo.o2 o2Var = k1Var.f14135t;
                                                                                                                                    if (o2Var != null) {
                                                                                                                                        aVarArr[1] = o2Var;
                                                                                                                                        fo.f2 f2Var = k1Var.u;
                                                                                                                                        if (f2Var != null) {
                                                                                                                                            aVarArr[2] = f2Var;
                                                                                                                                            lVar3.r(zr.p.e(aVarArr));
                                                                                                                                            k1Var.E = new k1.a<>(new fo.n2(viewModel));
                                                                                                                                            k1Var.F = new k1.a<>(new fo.w(viewModel));
                                                                                                                                            k1Var.G = new k1.a<>(new fo.i2(viewModel));
                                                                                                                                            k1Var.H = new k1.a<>(new fo.f(viewModel));
                                                                                                                                            k1Var.I = new k1.a<>(new b3(viewModel));
                                                                                                                                            h1.q qVar = viewModel.P1;
                                                                                                                                            qVar.h(new fo.l1(qVar, contentList, k1Var, viewModel));
                                                                                                                                            k1Var.f14138x = new k1.a<>(new fo.g(viewModel));
                                                                                                                                            k1Var.f14139y = new k1.a<>(new k3(viewModel, filterViewModel));
                                                                                                                                            k1Var.f14140z = new k1.a<>(new fo.s2(viewModel, xl.e1.BOOK));
                                                                                                                                            k1Var.A = new k1.a<>(new fo.s2(viewModel, xl.e1.HINT));
                                                                                                                                            k1Var.C = new fo.j2(viewModel, v.a.a(viewModel.f0()));
                                                                                                                                            k1Var.D = new fo.j2(viewModel, v.a.a(viewModel.f0()));
                                                                                                                                            k1Var.f14122f = new fo.d2(viewModel, v.a.a(viewModel.f0()));
                                                                                                                                            new fo.x();
                                                                                                                                            k1Var.f14117a = new gp.e<>();
                                                                                                                                            k1Var.f14118b = new gp.e<>();
                                                                                                                                            gp.e<gp.h> eVar = k1Var.f14117a;
                                                                                                                                            if (eVar != null) {
                                                                                                                                                gp.d[] dVarArr = new gp.d[30];
                                                                                                                                                fo.d0 d0Var = k1Var.f14119c;
                                                                                                                                                if (d0Var != null) {
                                                                                                                                                    dVarArr[0] = d0Var;
                                                                                                                                                    k1.a<fo.n2> aVar3 = k1Var.E;
                                                                                                                                                    if (aVar3 != null) {
                                                                                                                                                        dVarArr[1] = aVar3;
                                                                                                                                                        fo.h2 h2Var = k1Var.f14120d;
                                                                                                                                                        if (h2Var != null) {
                                                                                                                                                            dVarArr[2] = h2Var;
                                                                                                                                                            k1.a<fo.w> aVar4 = k1Var.F;
                                                                                                                                                            if (aVar4 != null) {
                                                                                                                                                                dVarArr[3] = aVar4;
                                                                                                                                                                k1.a<fo.i2> aVar5 = k1Var.G;
                                                                                                                                                                if (aVar5 != null) {
                                                                                                                                                                    dVarArr[4] = aVar5;
                                                                                                                                                                    dVarArr[5] = new fo.y(viewModel);
                                                                                                                                                                    dVarArr[6] = k1Var.J;
                                                                                                                                                                    dVarArr[7] = new fo.b(viewModel);
                                                                                                                                                                    k1.a<fo.f> aVar6 = k1Var.H;
                                                                                                                                                                    if (aVar6 != null) {
                                                                                                                                                                        dVarArr[8] = aVar6;
                                                                                                                                                                        k1.a<b3> aVar7 = k1Var.I;
                                                                                                                                                                        if (aVar7 != null) {
                                                                                                                                                                            dVarArr[9] = aVar7;
                                                                                                                                                                            dVarArr[10] = lVar3;
                                                                                                                                                                            k1.a<fo.m0> aVar8 = k1Var.f14134s;
                                                                                                                                                                            if (aVar8 != null) {
                                                                                                                                                                                dVarArr[11] = aVar8;
                                                                                                                                                                                dVarArr[12] = k1Var.L;
                                                                                                                                                                                dVarArr[13] = new fo.u(viewModel);
                                                                                                                                                                                dVarArr[14] = k1Var.h;
                                                                                                                                                                                dVarArr[15] = k1Var.f14124i;
                                                                                                                                                                                dVarArr[16] = lVar;
                                                                                                                                                                                dVarArr[17] = k1Var.f14127l;
                                                                                                                                                                                dVarArr[18] = k1Var.f14128m;
                                                                                                                                                                                dVarArr[19] = k1Var.f14129n;
                                                                                                                                                                                fo.l2 l2Var = k1Var.f14132q;
                                                                                                                                                                                if (l2Var != null) {
                                                                                                                                                                                    dVarArr[20] = l2Var;
                                                                                                                                                                                    k1.a<fo.s2> aVar9 = k1Var.f14140z;
                                                                                                                                                                                    if (aVar9 != null) {
                                                                                                                                                                                        dVarArr[21] = aVar9;
                                                                                                                                                                                        k1.a<fo.s2> aVar10 = k1Var.A;
                                                                                                                                                                                        if (aVar10 != null) {
                                                                                                                                                                                            dVarArr[22] = aVar10;
                                                                                                                                                                                            dVarArr[23] = k1Var.f14121e;
                                                                                                                                                                                            fo.d2 d2Var = k1Var.f14122f;
                                                                                                                                                                                            if (d2Var != null) {
                                                                                                                                                                                                dVarArr[24] = d2Var;
                                                                                                                                                                                                dVarArr[25] = k1Var.f14130o;
                                                                                                                                                                                                fo.j2 j2Var = k1Var.C;
                                                                                                                                                                                                if (j2Var != null) {
                                                                                                                                                                                                    dVarArr[26] = j2Var;
                                                                                                                                                                                                    fo.j2 j2Var2 = k1Var.D;
                                                                                                                                                                                                    if (j2Var2 != null) {
                                                                                                                                                                                                        dVarArr[27] = j2Var2;
                                                                                                                                                                                                        dVarArr[28] = new fo.j1(0, 7);
                                                                                                                                                                                                        dVarArr[29] = k1Var.K;
                                                                                                                                                                                                        eVar.E(zr.p.e(dVarArr));
                                                                                                                                                                                                        gp.e<gp.h> eVar2 = k1Var.f14118b;
                                                                                                                                                                                                        if (eVar2 != null) {
                                                                                                                                                                                                            eVar2.D(k1Var.M);
                                                                                                                                                                                                            contentList.getContext();
                                                                                                                                                                                                            GridLayoutManager gridLayoutManager = new GridLayoutManager(1);
                                                                                                                                                                                                            contentList.setLayoutManager(gridLayoutManager);
                                                                                                                                                                                                            gp.e<gp.h> eVar3 = k1Var.f14117a;
                                                                                                                                                                                                            if (eVar3 != null) {
                                                                                                                                                                                                                gridLayoutManager.S = eVar3.f14959i;
                                                                                                                                                                                                                topBannerList.getContext();
                                                                                                                                                                                                                GridLayoutManager gridLayoutManager2 = new GridLayoutManager(1);
                                                                                                                                                                                                                topBannerList.setLayoutManager(gridLayoutManager2);
                                                                                                                                                                                                                gp.e<gp.h> eVar4 = k1Var.f14118b;
                                                                                                                                                                                                                if (eVar4 != null) {
                                                                                                                                                                                                                    gridLayoutManager2.S = eVar4.f14959i;
                                                                                                                                                                                                                    gp.e<gp.h> eVar5 = k1Var.f14117a;
                                                                                                                                                                                                                    if (eVar5 != null) {
                                                                                                                                                                                                                        contentList.setAdapter(eVar5);
                                                                                                                                                                                                                        gp.e<gp.h> eVar6 = k1Var.f14118b;
                                                                                                                                                                                                                        if (eVar6 != null) {
                                                                                                                                                                                                                            topBannerList.setAdapter(eVar6);
                                                                                                                                                                                                                            contentList.setItemAnimator(null);
                                                                                                                                                                                                                            topBannerList.setItemAnimator(null);
                                                                                                                                                                                                                            Integer num2 = t0Var.P0;
                                                                                                                                                                                                                            if (num2 != null) {
                                                                                                                                                                                                                                final int intValue = num2.intValue();
                                                                                                                                                                                                                                mn mnVar13 = t0Var.H0;
                                                                                                                                                                                                                                if (mnVar13 != null) {
                                                                                                                                                                                                                                    mnVar13.I.post(new Runnable() { // from class: fo.r0
                                                                                                                                                                                                                                        @Override // java.lang.Runnable
                                                                                                                                                                                                                                        public final void run() {
                                                                                                                                                                                                                                            int i13 = t0.f14230b1;
                                                                                                                                                                                                                                            t0 this$0 = t0.this;
                                                                                                                                                                                                                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                                                                                                                                                                                                                            mn mnVar14 = this$0.H0;
                                                                                                                                                                                                                                            if (mnVar14 != null) {
                                                                                                                                                                                                                                                mnVar14.I.scrollTo(0, intValue);
                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                Intrinsics.k("binding");
                                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                    });
                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                    Intrinsics.k("binding");
                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            if (!t0Var.C0().S0()) {
                                                                                                                                                                                                                                fo.k1 k1Var2 = t0Var.I0;
                                                                                                                                                                                                                                if (k1Var2 != null) {
                                                                                                                                                                                                                                    k1Var2.f14137w.s();
                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                    Intrinsics.k("helper");
                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            return Unit.f21786a;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        Intrinsics.k("promotionHeaderAdapter");
                                                                                                                                                                                                                        throw null;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    Intrinsics.k("adapter");
                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                Intrinsics.k("promotionHeaderAdapter");
                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            Intrinsics.k("adapter");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        Intrinsics.k("promotionHeaderAdapter");
                                                                                                                                                                                                        throw null;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    Intrinsics.k("frequentlyBoughtItem");
                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                }
                                                                                                                                                                                                Intrinsics.k("recommendationItem");
                                                                                                                                                                                                throw null;
                                                                                                                                                                                            }
                                                                                                                                                                                            Intrinsics.k("nextModelSection");
                                                                                                                                                                                            throw null;
                                                                                                                                                                                        }
                                                                                                                                                                                        Intrinsics.k("stylingHintSections");
                                                                                                                                                                                        throw null;
                                                                                                                                                                                    }
                                                                                                                                                                                    Intrinsics.k("stylingBookSections");
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                Intrinsics.k("returnItem");
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            Intrinsics.k("productFlowerStoreHeaderItem");
                                                                                                                                                                            throw null;
                                                                                                                                                                        }
                                                                                                                                                                        Intrinsics.k("regionalPromotionSection");
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    Intrinsics.k("couponPromotionSection");
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                Intrinsics.k("priceSection");
                                                                                                                                                                throw null;
                                                                                                                                                            }
                                                                                                                                                            Intrinsics.k("alterationSection");
                                                                                                                                                            throw null;
                                                                                                                                                        }
                                                                                                                                                        Intrinsics.k("pldsItem");
                                                                                                                                                        throw null;
                                                                                                                                                    }
                                                                                                                                                    Intrinsics.k("sizeSection");
                                                                                                                                                    throw null;
                                                                                                                                                }
                                                                                                                                                Intrinsics.k("colorsItem");
                                                                                                                                                throw null;
                                                                                                                                            }
                                                                                                                                            Intrinsics.k("adapter");
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        Intrinsics.k("productOtherShopItem");
                                                                                                                                        throw null;
                                                                                                                                    }
                                                                                                                                    Intrinsics.k("storeInventoriesItem");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                Intrinsics.k("productStoreInventoryHeaderItem");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            Intrinsics.k("featureFlagsConfiguration");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        Intrinsics.k("navigator");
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
                                                                                                    Intrinsics.k("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                Intrinsics.k("binding");
                                                                                                throw null;
                                                                                            }
                                                                                            Intrinsics.k("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        Intrinsics.k("styleHintFilterViewModel");
                                                                                        throw null;
                                                                                    }
                                                                                    Intrinsics.k("productViewModel");
                                                                                    throw null;
                                                                                }
                                                                                Intrinsics.k("helper");
                                                                                throw null;
                                                                            }
                                                                            Intrinsics.k("binding");
                                                                            throw null;
                                                                        }
                                                                        Intrinsics.k("binding");
                                                                        throw null;
                                                                    }
                                                                    Intrinsics.k("videoOkHttpClient");
                                                                    throw null;
                                                                }
                                                                Intrinsics.k("productViewModel");
                                                                throw null;
                                                            }
                                                            Intrinsics.k("binding");
                                                            throw null;
                                                        }
                                                        Intrinsics.k("productViewModel");
                                                        throw null;
                                                    }
                                                    Intrinsics.k("productViewModel");
                                                    throw null;
                                                }
                                                Intrinsics.k("productViewModel");
                                                throw null;
                                            }
                                            Intrinsics.k("productViewModel");
                                            throw null;
                                        }
                                        Intrinsics.k("productViewModel");
                                        throw null;
                                    }
                                    Intrinsics.k("productViewModel");
                                    throw null;
                                }
                                Intrinsics.k("binding");
                                throw null;
                            }
                            Intrinsics.k("binding");
                            throw null;
                        }
                        Intrinsics.k("productViewModel");
                        throw null;
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                Intrinsics.k("productViewModel");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a0 extends ms.j implements Function1<an.o1, Unit> {
        public a0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            boolean z10;
            gp.e eVar;
            t0 t0Var = t0.this;
            fo.k1 k1Var = t0Var.I0;
            if (k1Var != null) {
                fo.d2 d2Var = k1Var.f14122f;
                if (d2Var != null) {
                    j8 j8Var = d2Var.f14059f;
                    if (j8Var != null) {
                        wl.i1 i1Var = d2Var.f14057d;
                        if (i1Var.i0().f36039d.size() > 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        j8Var.o0(Boolean.valueOf(z10));
                        j8 j8Var2 = d2Var.f14059f;
                        if (j8Var2 != null) {
                            RecyclerView.f adapter = j8Var2.C.getAdapter();
                            if (adapter instanceof gp.e) {
                                eVar = (gp.e) adapter;
                            } else {
                                eVar = null;
                            }
                            if (eVar != null) {
                                List<xl.m0> list = i1Var.i0().f36039d;
                                ArrayList arrayList = new ArrayList(zr.q.i(list));
                                Iterator<T> it = list.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(new fo.c2((xl.m0) it.next(), i1Var, false, d2Var.f14058e));
                                }
                                eVar.L(arrayList);
                            }
                            if (t0Var.A0 != null) {
                                if (!r2.i0().f36039d.isEmpty()) {
                                    hj.j u02 = t0Var.u0();
                                    wl.i1 i1Var2 = t0Var.A0;
                                    if (i1Var2 != null) {
                                        hj.j.t(u02, "next_model_items", "display_next_model_items", ((xl.m0) zr.z.t(i1Var2.i0().f36039d)).f35987g, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                                    } else {
                                        Intrinsics.k("productViewModel");
                                        throw null;
                                    }
                                }
                                return Unit.f21786a;
                            }
                            Intrinsics.k("productViewModel");
                            throw null;
                        }
                        Intrinsics.k("binding");
                        throw null;
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                Intrinsics.k("nextModelSection");
                throw null;
            }
            Intrinsics.k("helper");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a1 extends ms.j implements Function1<p3, Boolean> {

        /* renamed from: a, reason: collision with root package name */
        public static final a1 f14242a = new a1();

        public a1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(p3 p3Var) {
            return Boolean.valueOf(p3Var instanceof h3);
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a2 extends ms.j implements Function1<an.o1, Unit> {
        public a2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            boolean z10;
            String str6;
            String str7;
            String str8;
            String str9;
            t0 t0Var = t0.this;
            if (t0Var.G()) {
                fn.a w02 = t0Var.w0();
                wl.i1 i1Var = t0Var.A0;
                if (i1Var != null) {
                    xl.y0 W0 = i1Var.W0();
                    if (W0 == null || (str = W0.f36221x) == null) {
                        str = "";
                    }
                    wl.i1 i1Var2 = t0Var.A0;
                    if (i1Var2 != null) {
                        xl.m1 m1Var = i1Var2.M2;
                        if (m1Var == null || (str9 = m1Var.f36003b) == null) {
                            str2 = "";
                        } else {
                            str2 = str9;
                        }
                        xl.e0 e0Var = i1Var2.f34565j1.f15070b;
                        if (e0Var == null || (str8 = e0Var.f35864i) == null) {
                            str3 = "";
                        } else {
                            str3 = str8;
                        }
                        xl.x0 x0Var = i1Var2.f34570k1.f15070b;
                        if (x0Var == null || (str7 = x0Var.h) == null) {
                            str4 = "";
                        } else {
                            str4 = str7;
                        }
                        xl.t0 t0Var2 = i1Var2.f34575l1.f15070b;
                        if (t0Var2 == null || (str6 = t0Var2.f36116a) == null) {
                            str5 = "";
                        } else {
                            str5 = str6;
                        }
                        if (t0Var2 != null) {
                            z10 = t0Var2.f36119d;
                        } else {
                            z10 = false;
                        }
                        w02.e(str, str2, str3, str4, str5, z10);
                    } else {
                        Intrinsics.k("productViewModel");
                        throw null;
                    }
                } else {
                    Intrinsics.k("productViewModel");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a3 extends ms.j implements Function0<Pair<? extends Integer, ? extends Integer>> {
        public a3() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Pair<? extends Integer, ? extends Integer> invoke() {
            WindowMetrics currentWindowMetrics;
            WindowInsets windowInsets;
            int navigationBars;
            int displayCutout;
            Insets insetsIgnoringVisibility;
            int i10;
            int i11;
            int i12;
            int i13;
            Rect bounds;
            androidx.fragment.app.v f02 = t0.this.f0();
            Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
            Intrinsics.checkNotNullParameter(f02, "<this>");
            if (Build.VERSION.SDK_INT >= 30) {
                currentWindowMetrics = f02.getWindowManager().getCurrentWindowMetrics();
                Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "getCurrentWindowMetrics(...)");
                windowInsets = currentWindowMetrics.getWindowInsets();
                Intrinsics.checkNotNullExpressionValue(windowInsets, "getWindowInsets(...)");
                navigationBars = WindowInsets.Type.navigationBars();
                displayCutout = WindowInsets.Type.displayCutout();
                insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(navigationBars | displayCutout);
                Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
                i10 = insetsIgnoringVisibility.right;
                i11 = insetsIgnoringVisibility.left;
                int i14 = i11 + i10;
                i12 = insetsIgnoringVisibility.top;
                i13 = insetsIgnoringVisibility.bottom;
                bounds = currentWindowMetrics.getBounds();
                Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                Size size = new Size(bounds.width() - i14, bounds.height() - (i13 + i12));
                return new Pair<>(Integer.valueOf(size.getWidth()), Integer.valueOf(size.getHeight()));
            }
            Point point = new Point();
            f02.getWindowManager().getDefaultDisplay().getSize(point);
            return new Pair<>(Integer.valueOf(point.x), Integer.valueOf(point.y));
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function0<Unit> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            wl.i1 i1Var = t0.this.A0;
            if (i1Var != null) {
                i1Var.E();
                return Unit.f21786a;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b0 extends ms.j implements Function1<an.o1, Unit> {
        public b0() {
            super(1);
        }

        /* JADX WARN: Removed duplicated region for block: B:70:0x01c0  */
        /* JADX WARN: Type inference failed for: r7v1 */
        /* JADX WARN: Type inference failed for: r7v2, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r7v9 */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Unit invoke(an.o1 o1Var) {
            String str;
            boolean z10;
            gp.e eVar;
            int i10;
            Iterator it;
            gp.e eVar2;
            String str2;
            fo.c0 c0Var;
            wl.i1 i1Var;
            String str3;
            String str4;
            xl.p pVar;
            wl.i1 i1Var2;
            ArrayList arrayList;
            gp.i z2Var;
            fo.c0 c0Var2;
            ArrayList arrayList2;
            String str5;
            t0 t0Var = t0.this;
            hj.j u02 = t0Var.u0();
            wl.i1 i1Var3 = t0Var.A0;
            if (i1Var3 != null) {
                xl.y yVar = i1Var3.f34605r3;
                if (yVar != null) {
                    str = yVar.f36182k;
                } else {
                    str = null;
                }
                hj.j.t(u02, "pdp_setup_products", "display_setup_products", str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                fo.k1 k1Var = t0Var.I0;
                if (k1Var != null) {
                    fo.c0 c0Var3 = k1Var.f14123g;
                    if (c0Var3 != null) {
                        wl.i1 i1Var4 = c0Var3.f14035d;
                        xl.c0 c0Var4 = i1Var4.f34592o4;
                        if (c0Var4 != null) {
                            int size = c0Var4.f35840d.size();
                            l9 l9Var = c0Var3.f14037f;
                            if (l9Var != null) {
                                int i11 = 0;
                                ?? r72 = 1;
                                if (size > 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                l9Var.o0(Boolean.valueOf(z10));
                                l9 l9Var2 = c0Var3.f14037f;
                                String str6 = "binding";
                                if (l9Var2 != null) {
                                    RecyclerView.f adapter = l9Var2.C.getAdapter();
                                    if (adapter instanceof gp.e) {
                                        eVar = (gp.e) adapter;
                                    } else {
                                        eVar = null;
                                    }
                                    if (eVar != null) {
                                        l9 l9Var3 = c0Var3.f14037f;
                                        if (l9Var3 != null) {
                                            l9Var3.C.setItemViewCacheSize(size);
                                            xl.c0 c0Var5 = i1Var4.f34592o4;
                                            if (c0Var5 != null) {
                                                List<xl.m0> list = c0Var5.f35840d;
                                                ArrayList arrayList3 = new ArrayList(zr.q.i(list));
                                                Iterator it2 = list.iterator();
                                                fo.c0 c0Var6 = c0Var3;
                                                while (it2.hasNext()) {
                                                    xl.m0 m0Var = (xl.m0) it2.next();
                                                    if (size < 4) {
                                                        l9 l9Var4 = c0Var6.f14037f;
                                                        if (l9Var4 != null) {
                                                            if (l9Var4.C.getLayoutManager() == null) {
                                                                l9 l9Var5 = c0Var6.f14037f;
                                                                if (l9Var5 != null) {
                                                                    RecyclerView recyclerView = l9Var5.C;
                                                                    recyclerView.getContext();
                                                                    recyclerView.setLayoutManager(new LinearLayoutManager(r72));
                                                                } else {
                                                                    Intrinsics.k(str6);
                                                                    throw null;
                                                                }
                                                            }
                                                            z2Var = new fo.c2(m0Var, i1Var4, r72, c0Var6.f14036e);
                                                            i1Var2 = i1Var4;
                                                            i10 = size;
                                                            it = it2;
                                                            eVar2 = eVar;
                                                            str2 = str6;
                                                            c0Var2 = c0Var3;
                                                            arrayList2 = arrayList3;
                                                        } else {
                                                            Intrinsics.k(str6);
                                                            throw null;
                                                        }
                                                    } else {
                                                        l9 l9Var6 = c0Var6.f14037f;
                                                        if (l9Var6 != null) {
                                                            if (l9Var6.C.getLayoutManager() == null) {
                                                                l9 l9Var7 = c0Var6.f14037f;
                                                                if (l9Var7 != null) {
                                                                    RecyclerView recyclerView2 = l9Var7.C;
                                                                    recyclerView2.getContext();
                                                                    recyclerView2.setLayoutManager(new LinearLayoutManager(i11));
                                                                } else {
                                                                    Intrinsics.k(str6);
                                                                    throw null;
                                                                }
                                                            }
                                                            String str7 = m0Var.f35981a;
                                                            String str8 = m0Var.f35985e;
                                                            String str9 = m0Var.f35982b;
                                                            Float valueOf = Float.valueOf(m0Var.f35983c);
                                                            String str10 = m0Var.f35986f;
                                                            List<xl.g0> list2 = m0Var.f35995p;
                                                            Boolean valueOf2 = Boolean.valueOf(m0Var.f35984d);
                                                            Boolean valueOf3 = Boolean.valueOf(m0Var.f35997r);
                                                            List<String> list3 = m0Var.f35988i;
                                                            String str11 = m0Var.f35987g;
                                                            String str12 = m0Var.f35994o;
                                                            i10 = size;
                                                            String str13 = m0Var.h;
                                                            it = it2;
                                                            Float f10 = m0Var.f35999t;
                                                            eVar2 = eVar;
                                                            String str14 = m0Var.u;
                                                            str2 = str6;
                                                            String str15 = m0Var.f35998s;
                                                            ArrayList arrayList4 = arrayList3;
                                                            Float valueOf4 = Float.valueOf(m0Var.f35991l);
                                                            Integer valueOf5 = Integer.valueOf(m0Var.f35989j);
                                                            List<am.i> list4 = m0Var.f36000v;
                                                            if (list4 != null) {
                                                                c0Var = c0Var3;
                                                                int size2 = list4.size();
                                                                i1Var = i1Var4;
                                                                if (size2 != 0 && size2 != 1) {
                                                                    str3 = str15;
                                                                    str5 = ag.x.h(((am.i) zr.z.t(list4)).f1270b, "-", ((am.i) zr.z.A(list4)).f1270b);
                                                                } else {
                                                                    str3 = str15;
                                                                    am.i iVar = (am.i) zr.z.v(list4);
                                                                    if (iVar != null) {
                                                                        str5 = iVar.f1270b;
                                                                    } else {
                                                                        str5 = null;
                                                                    }
                                                                    if (str5 == null) {
                                                                        str5 = "";
                                                                    }
                                                                }
                                                                if (str5 != null) {
                                                                    str4 = str5;
                                                                    pVar = new xl.p(str7, str8, str9, valueOf, str10, list2, valueOf2, valueOf3, list3, str11, str12, str13, f10, str14, str3, valueOf4, valueOf5, list4, str4, m0Var.f35992m);
                                                                    i1Var2 = i1Var;
                                                                    arrayList = i1Var2.f34597p4;
                                                                    if (!arrayList.contains(pVar)) {
                                                                        arrayList.add(pVar);
                                                                    }
                                                                    c0Var2 = c0Var;
                                                                    z2Var = new fo.z2(c0Var2.f14035d, pVar, true, false, c0Var2.f14036e, 8);
                                                                    c0Var6 = c0Var2;
                                                                    arrayList2 = arrayList4;
                                                                }
                                                            } else {
                                                                c0Var = c0Var3;
                                                                i1Var = i1Var4;
                                                                str3 = str15;
                                                            }
                                                            str4 = "";
                                                            pVar = new xl.p(str7, str8, str9, valueOf, str10, list2, valueOf2, valueOf3, list3, str11, str12, str13, f10, str14, str3, valueOf4, valueOf5, list4, str4, m0Var.f35992m);
                                                            i1Var2 = i1Var;
                                                            arrayList = i1Var2.f34597p4;
                                                            if (!arrayList.contains(pVar)) {
                                                            }
                                                            c0Var2 = c0Var;
                                                            z2Var = new fo.z2(c0Var2.f14035d, pVar, true, false, c0Var2.f14036e, 8);
                                                            c0Var6 = c0Var2;
                                                            arrayList2 = arrayList4;
                                                        } else {
                                                            Intrinsics.k(str6);
                                                            throw null;
                                                        }
                                                    }
                                                    arrayList2.add(z2Var);
                                                    i11 = 0;
                                                    r72 = 1;
                                                    size = i10;
                                                    arrayList3 = arrayList2;
                                                    c0Var3 = c0Var2;
                                                    it2 = it;
                                                    eVar = eVar2;
                                                    str6 = str2;
                                                    i1Var4 = i1Var2;
                                                }
                                                eVar.L(arrayList3);
                                            } else {
                                                Intrinsics.k("collectionModelProduct");
                                                throw null;
                                            }
                                        } else {
                                            Intrinsics.k("binding");
                                            throw null;
                                        }
                                    }
                                } else {
                                    Intrinsics.k("binding");
                                    throw null;
                                }
                            }
                        } else {
                            Intrinsics.k("collectionModelProduct");
                            throw null;
                        }
                    }
                    return Unit.f21786a;
                }
                Intrinsics.k("helper");
                throw null;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b1 extends ms.j implements Function1<an.o1, Unit> {
        public b1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            int i10 = t0.f14230b1;
            t0 t0Var = t0.this;
            t0Var.w0().t(sl.a.LOCATION_GPS_OFF, new fo.h1(t0Var));
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b2 extends ms.j implements Function1<an.o1, Unit> {
        public b2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            t0 t0Var = t0.this;
            if (t0Var.G()) {
                t0Var.w0().L();
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function0<Unit> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            wl.i1 i1Var = t0.this.A0;
            if (i1Var != null) {
                i1Var.D();
                return Unit.f21786a;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c0 extends ms.j implements Function1<d.a, Unit> {
        public c0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(d.a aVar) {
            boolean z10;
            String str;
            String str2;
            String str3;
            boolean z11;
            String str4;
            String str5;
            boolean z12;
            String str6;
            d.a aVar2 = aVar;
            int i10 = t0.f14230b1;
            t0 t0Var = t0.this;
            boolean z13 = true;
            String substring = t0Var.F0().substring(1, 7);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            wl.i1 i1Var = t0Var.A0;
            if (i1Var != null) {
                if (i1Var.f34547f1.size() > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                wl.i1 i1Var2 = t0Var.A0;
                if (i1Var2 != null) {
                    xl.y yVar = i1Var2.f34605r3;
                    if (yVar != null) {
                        str = yVar.f36192v;
                    } else {
                        str = null;
                    }
                    if (!lj.o0.f(str) || !z10) {
                        z13 = false;
                    }
                    String str7 = "";
                    if (!z13) {
                        str2 = "";
                    } else {
                        wl.i1 i1Var3 = t0Var.A0;
                        if (i1Var3 != null) {
                            k7.b bVar = i1Var3.O;
                            String d5 = bVar.d();
                            String locale = i1Var3.P.getLocale();
                            String str8 = i1Var3.f34557h3;
                            if (str8 != null) {
                                String str9 = i1Var3.f34572k3;
                                StringBuilder m4 = a2.p.m(d5, "/");
                                ag.x.m(m4, bVar.f20611b, "/", locale, "/products/");
                                m4.append(str8);
                                m4.append("/");
                                m4.append(str9);
                                m4.append("/size");
                                str2 = m4.toString();
                                ArrayList arrayList = new ArrayList();
                                if (lj.o0.f(i1Var3.f34584n1)) {
                                    arrayList.add("sizeDisplayCode=" + i1Var3.f34584n1);
                                }
                                y8.a aVar3 = i1Var3.U;
                                if (aVar3 != null) {
                                    str5 = aVar3.f36720a;
                                } else {
                                    str5 = null;
                                }
                                if (lj.o0.f(str5)) {
                                    y8.a aVar4 = i1Var3.U;
                                    if (aVar4 != null) {
                                        str6 = aVar4.f36720a;
                                    } else {
                                        str6 = null;
                                    }
                                    arrayList.add("storeId=" + str6);
                                }
                                String z14 = zr.z.z(arrayList, "&", null, null, null, 62);
                                if (z14.length() == 0) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if (!z12) {
                                    str2 = ag.x.h(str2, "?", z14);
                                }
                            } else {
                                Intrinsics.k("productId");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("productViewModel");
                            throw null;
                        }
                    }
                    wl.i1 i1Var4 = t0Var.A0;
                    if (i1Var4 != null) {
                        xl.e0 e0Var = i1Var4.f34565j1.f15070b;
                        if (e0Var == null || (str3 = e0Var.f35859c) == null) {
                            str3 = "";
                        }
                        xl.x0 x0Var = i1Var4.f34570k1.f15070b;
                        if (x0Var != null && (str4 = x0Var.f36169d) != null) {
                            str7 = str4;
                        }
                        if (i1Var4.f34531b4.f15069b && z10) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        String q02 = t0Var.C0().q0();
                        String F0 = t0Var.F0();
                        String E0 = t0Var.E0();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(q02);
                        sb2.append("?pageInfo=l4&appType=native_app&productId=");
                        sb2.append(F0);
                        sb2.append("&productL1Id=");
                        sb2.append(substring);
                        ag.x.m(sb2, "&priceGroup=", E0, "&colorDisplayCode=", str3);
                        ag.x.m(sb2, "&sizeDisplayCode=", str7, "&sizeChartLink=", str2);
                        sb2.append("&isSizeChartUrlAvailable=");
                        sb2.append(z13);
                        sb2.append("&isMySizeAssistAvailable=");
                        sb2.append(z11);
                        String sb3 = sb2.toString();
                        Intrinsics.checkNotNullParameter(sb3, "<set-?>");
                        i1Var4.u = sb3;
                        k7.b bVar2 = t0Var.f14238y0;
                        if (bVar2 != null) {
                            String url = bVar2.i(false);
                            wl.i1 i1Var5 = t0Var.A0;
                            if (i1Var5 != null) {
                                String value = "fr-app-session-id=" + i1Var5.f29727v;
                                Intrinsics.checkNotNullParameter(url, "url");
                                Intrinsics.checkNotNullParameter(value, "value");
                                dr.o k10 = i1Var5.f34636y.f(url, value).k(i1Var5.R);
                                Intrinsics.checkNotNullExpressionValue(k10, "observeOn(...)");
                                or.a.a(or.c.j(k10, null, new wl.z1(i1Var5), 1), i1Var5.f29715i);
                                if (Intrinsics.a(aVar2, d.a.b.f29730a)) {
                                    t0Var.u0().b("l4");
                                }
                                if (Intrinsics.a(aVar2, d.a.C0414a.f29729a)) {
                                    t0Var.u0().a("l4");
                                }
                                return Unit.f21786a;
                            }
                            Intrinsics.k("productViewModel");
                            throw null;
                        }
                        Intrinsics.k("endpoint");
                        throw null;
                    }
                    Intrinsics.k("productViewModel");
                    throw null;
                }
                Intrinsics.k("productViewModel");
                throw null;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c1<T> implements yq.e {
        public c1() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            xl.m1 m1Var;
            boolean z10;
            RecyclerView.f fVar;
            boolean z11;
            zb zbVar;
            hc hcVar;
            RecyclerView recyclerView;
            boolean z12;
            t0 t0Var = t0.this;
            wl.i1 i1Var = t0Var.A0;
            gp.e eVar = null;
            if (i1Var != null) {
                if (!lj.h.c(i1Var.f34618u2)) {
                    fo.k1 k1Var = t0Var.I0;
                    if (k1Var != null) {
                        fo.o2 o2Var = k1Var.f14135t;
                        if (o2Var != null) {
                            wl.i1 i1Var2 = o2Var.f14192d;
                            try {
                                h1.n nVar = i1Var2.T0;
                                h1.l<xl.m1> lVar = i1Var2.f34618u2;
                                Iterator<xl.m1> it = lVar.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        m1Var = it.next();
                                        xl.m1 m1Var2 = m1Var;
                                        if (m1Var2 != null) {
                                            z12 = Intrinsics.a(m1Var2.f36008g, Boolean.TRUE);
                                        } else {
                                            z12 = false;
                                        }
                                        if (z12) {
                                            break;
                                        }
                                    } else {
                                        m1Var = null;
                                        break;
                                    }
                                }
                                if (m1Var != null) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                nVar.s(z10);
                                zb zbVar2 = o2Var.f14193e;
                                if (zbVar2 != null && (hcVar = zbVar2.G) != null && (recyclerView = hcVar.C) != null) {
                                    fVar = recyclerView.getAdapter();
                                } else {
                                    fVar = null;
                                }
                                if (fVar instanceof gp.e) {
                                    eVar = (gp.e) fVar;
                                }
                                if (eVar != null) {
                                    eVar.F();
                                }
                                if (eVar != null) {
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(new fo.q2(i1Var2, (xl.m1) zr.z.t(lVar)));
                                    eVar.L(arrayList);
                                    zb zbVar3 = o2Var.f14193e;
                                    if (zbVar3 != null) {
                                        z11 = Intrinsics.a(zbVar3.K, Boolean.FALSE);
                                    } else {
                                        z11 = false;
                                    }
                                    if (z11 && (zbVar = o2Var.f14193e) != null) {
                                        zbVar.n0(Boolean.TRUE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            } catch (Exception e10) {
                                a.C0488a c0488a = vt.a.f33658a;
                                e10.printStackTrace();
                                c0488a.a("updateStoreList: " + Unit.f21786a, new Object[0]);
                                return;
                            }
                        }
                        Intrinsics.k("storeInventoriesItem");
                        throw null;
                    }
                    Intrinsics.k("helper");
                    throw null;
                }
                return;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c2 extends ms.j implements Function1<Pair<? extends String, ? extends String>, Unit> {
        public c2() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends String, ? extends String> pair) {
            Pair<? extends String, ? extends String> pair2 = pair;
            t0 t0Var = t0.this;
            if (t0Var.G()) {
                hj.j.t(t0Var.u0(), "store_inventory", "display_pickup_store_confirmation", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048572);
                t0Var.w0().x((String) pair2.f21784a, (String) pair2.f21785b);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<List<? extends t.f>, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends t.f> list) {
            List<? extends t.f> list2 = list;
            fo.k1 k1Var = t0.this.I0;
            if (k1Var != null) {
                Intrinsics.c(list2);
                k1Var.a(list2);
                return Unit.f21786a;
            }
            Intrinsics.k("helper");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d0 extends ms.j implements Function1<an.o1, Unit> {
        public d0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            t0 t0Var = t0.this;
            fn.a w02 = t0Var.w0();
            wl.i1 i1Var = t0Var.A0;
            if (i1Var != null) {
                fn.a.S(w02, i1Var.u, t0Var.f0().getString(R.string.text_iq_chat_inquiry), null, null, null, 120);
                return Unit.f21786a;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d1<T> implements yq.e {
        public d1() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            t0 t0Var = t0.this;
            fo.k1 k1Var = t0Var.I0;
            if (k1Var != null) {
                Context context = t0Var.g0();
                Intrinsics.checkNotNullExpressionValue(context, "requireContext(...)");
                Intrinsics.checkNotNullParameter(context, "context");
                gp.l lVar = k1Var.f14129n;
                lVar.s();
                String string = context.getString(R.string.text_limited_offer_notes_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                wl.i1 i1Var = k1Var.O;
                if (i1Var != null) {
                    gp.b bVar = new gp.b(new fo.v(i1Var, string, "accordion_limited_offer"), true);
                    String string2 = context.getString(R.string.text_limited_offer_notes);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    bVar.q(new fo.t(null, string2));
                    lVar.q(bVar);
                    return;
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("helper");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d2 extends ms.j implements Function1<an.o1, Unit> {
        public d2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            boolean z10;
            String str6;
            String str7;
            String str8;
            String str9;
            t0 t0Var = t0.this;
            if (t0Var.G()) {
                fn.a w02 = t0Var.w0();
                wl.i1 i1Var = t0Var.A0;
                if (i1Var != null) {
                    xl.y0 W0 = i1Var.W0();
                    if (W0 == null || (str = W0.f36221x) == null) {
                        str = "";
                    }
                    wl.i1 i1Var2 = t0Var.A0;
                    if (i1Var2 != null) {
                        xl.m1 m1Var = i1Var2.M2;
                        if (m1Var == null || (str9 = m1Var.f36003b) == null) {
                            str2 = "";
                        } else {
                            str2 = str9;
                        }
                        xl.e0 e0Var = i1Var2.f34565j1.f15070b;
                        if (e0Var == null || (str8 = e0Var.f35864i) == null) {
                            str3 = "";
                        } else {
                            str3 = str8;
                        }
                        xl.x0 x0Var = i1Var2.f34570k1.f15070b;
                        if (x0Var == null || (str7 = x0Var.h) == null) {
                            str4 = "";
                        } else {
                            str4 = str7;
                        }
                        xl.t0 t0Var2 = i1Var2.f34575l1.f15070b;
                        if (t0Var2 == null || (str6 = t0Var2.f36116a) == null) {
                            str5 = "";
                        } else {
                            str5 = str6;
                        }
                        if (t0Var2 != null) {
                            z10 = t0Var2.f36119d;
                        } else {
                            z10 = false;
                        }
                        w02.e(str, str2, str3, str4, str5, z10);
                    } else {
                        Intrinsics.k("productViewModel");
                        throw null;
                    }
                } else {
                    Intrinsics.k("productViewModel");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<xl.d, Unit> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(xl.d dVar) {
            ek.o oVar;
            xl.e eVar;
            te teVar;
            ek.n nVar;
            ek.n nVar2;
            xl.d items = dVar;
            fo.k1 k1Var = t0.this.I0;
            ek.o oVar2 = null;
            if (k1Var != null) {
                Intrinsics.c(items);
                Intrinsics.checkNotNullParameter(items, "items");
                ArrayList arrayList = new ArrayList();
                xl.e eVar2 = items.f35842b;
                if (eVar2 != null && (nVar2 = eVar2.f35856b) != null) {
                    oVar = nVar2.f13133a;
                } else {
                    oVar = null;
                }
                if (oVar instanceof ek.q1) {
                    ek.q1 q1Var = (ek.q1) oVar;
                    wl.i1 i1Var = k1Var.O;
                    if (i1Var != null) {
                        arrayList.add(new fo.n(q1Var, i1Var, items));
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                }
                k1Var.J.D(arrayList, true);
                wl.i1 i1Var2 = k1Var.O;
                if (i1Var2 != null) {
                    if (i1Var2.f34624v3) {
                        List<xl.e> list = items.f35841a;
                        if (!lj.h.c(list)) {
                            k1.a<b3> aVar = k1Var.I;
                            if (aVar != null) {
                                aVar.H();
                                k1.a<b3> aVar2 = k1Var.I;
                                if (aVar2 != null) {
                                    b3 b3Var = aVar2.f14141j;
                                    b3Var.f14033e = list;
                                    te teVar2 = b3Var.f14034f;
                                    if (teVar2 != null) {
                                        teVar2.H();
                                    }
                                    if (list != null) {
                                        eVar = (xl.e) zr.z.t(list);
                                    } else {
                                        eVar = null;
                                    }
                                    if (eVar != null && (nVar = eVar.f35856b) != null) {
                                        oVar2 = nVar.f13133a;
                                    }
                                    if ((oVar2 instanceof ek.q1) && (teVar = b3Var.f14034f) != null) {
                                        ek.o oVar3 = eVar.f35856b.f13133a;
                                        Intrinsics.d(oVar3, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.cmsER.businessmodel.TextLayoutData");
                                        teVar.n0((ek.q1) oVar3);
                                    }
                                    return Unit.f21786a;
                                }
                                Intrinsics.k("regionalPromotionSection");
                                throw null;
                            }
                            Intrinsics.k("regionalPromotionSection");
                            throw null;
                        }
                    }
                    k1.a<b3> aVar3 = k1Var.I;
                    if (aVar3 != null) {
                        aVar3.E();
                        return Unit.f21786a;
                    }
                    Intrinsics.k("regionalPromotionSection");
                    throw null;
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("helper");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e0 extends ms.j implements Function1<dn.f, Unit> {
        public e0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(dn.f fVar) {
            dn.f status = fVar;
            Intrinsics.checkNotNullParameter(status, "status");
            dn.g gVar = dn.g.f12149c;
            boolean b9 = g.a.b(status);
            fo.v1 v1Var = t0.this.J0;
            if (v1Var != null) {
                v1Var.f14371l = b9;
                if (b9) {
                    v1Var.h();
                } else {
                    v1Var.q(v1Var.h);
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e1<T> implements yq.e {
        public e1() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            List<xl.l0> list;
            String str;
            String str2;
            String i10;
            t0 t0Var = t0.this;
            Context context = t0Var.g0();
            fo.k1 k1Var = t0Var.I0;
            if (k1Var != null) {
                Intrinsics.checkNotNullParameter(context, "context");
                wl.i1 i1Var = k1Var.O;
                if (i1Var != null) {
                    xl.y yVar = i1Var.f34605r3;
                    if (yVar != null && (str2 = yVar.f36187p) != null && (i10 = lj.o0.i(str2)) != null) {
                        gp.l lVar = k1Var.f14124i;
                        lVar.s();
                        String string = context.getString(R.string.text_product_detail_description_details_title);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        wl.i1 i1Var2 = k1Var.O;
                        if (i1Var2 != null) {
                            gp.b bVar = new gp.b(new fo.v(i1Var2, string, "accordion_overview"));
                            wl.i1 i1Var3 = k1Var.O;
                            if (i1Var3 != null) {
                                bVar.q(new fo.t(i1Var3, i10));
                                lVar.q(bVar);
                            } else {
                                Intrinsics.k("viewModel");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                    }
                    fo.k1 k1Var2 = t0Var.I0;
                    if (k1Var2 != null) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        wl.i1 i1Var4 = k1Var2.O;
                        if (i1Var4 != null) {
                            if (i1Var4.L.C0()) {
                                gp.l lVar2 = k1Var2.f14128m;
                                lVar2.s();
                                String string2 = context.getString(R.string.text_customer_service);
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                wl.i1 i1Var5 = k1Var2.O;
                                if (i1Var5 != null) {
                                    gp.b bVar2 = new gp.b(new fo.v(i1Var5, string2, "accordion_service"));
                                    wl.i1 i1Var6 = k1Var2.O;
                                    if (i1Var6 != null) {
                                        xl.y yVar2 = i1Var6.f34605r3;
                                        if (yVar2 != null) {
                                            str = yVar2.f36188q;
                                        } else {
                                            str = null;
                                        }
                                        if (str == null) {
                                            str = "";
                                        }
                                        bVar2.q(new fo.t(null, str));
                                        lVar2.q(bVar2);
                                    } else {
                                        Intrinsics.k("viewModel");
                                        throw null;
                                    }
                                } else {
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                            }
                            fo.k1 k1Var3 = t0Var.I0;
                            if (k1Var3 != null) {
                                Intrinsics.checkNotNullParameter(context, "context");
                                wl.i1 i1Var7 = k1Var3.O;
                                if (i1Var7 != null) {
                                    xl.y yVar3 = i1Var7.f34605r3;
                                    if (yVar3 != null) {
                                        list = yVar3.f36179g;
                                    } else {
                                        list = null;
                                    }
                                    if (!lj.h.c(list)) {
                                        gp.l lVar3 = k1Var3.h;
                                        lVar3.s();
                                        String string3 = context.getString(R.string.text_product_detail_description_features_title);
                                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                        wl.i1 i1Var8 = k1Var3.O;
                                        if (i1Var8 != null) {
                                            gp.b bVar3 = new gp.b(new fo.v(i1Var8, string3, "accordion_overview"), true);
                                            wl.i1 i1Var9 = k1Var3.O;
                                            if (i1Var9 != null) {
                                                bVar3.q(new fo.l0(i1Var9));
                                                lVar3.q(bVar3);
                                                return;
                                            } else {
                                                Intrinsics.k("viewModel");
                                                throw null;
                                            }
                                        }
                                        Intrinsics.k("viewModel");
                                        throw null;
                                    }
                                    return;
                                }
                                Intrinsics.k("viewModel");
                                throw null;
                            }
                            Intrinsics.k("helper");
                            throw null;
                        }
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                    Intrinsics.k("helper");
                    throw null;
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("helper");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e2 extends ms.j implements Function1<String, Unit> {
        public e2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String str2 = str;
            if (str2 != null && str2.hashCode() == 1828880983 && str2.equals("dialogTagExcessiveError")) {
                t0.this.f0().onBackPressed();
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function1<List<? extends t.f>, Unit> {
        public f() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v10, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r8v11, types: [fo.z] */
        /* JADX WARN: Type inference failed for: r8v6, types: [fo.i1] */
        /* JADX WARN: Type inference failed for: r8v7 */
        /* JADX WARN: Type inference failed for: r8v8, types: [fo.c0] */
        /* JADX WARN: Type inference failed for: r8v9, types: [fo.a0] */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends t.f> list) {
            ?? i1Var;
            List<String> list2;
            List<? extends t.f> items = list;
            fo.k1 k1Var = t0.this.I0;
            if (k1Var != null) {
                Intrinsics.c(items);
                Intrinsics.checkNotNullParameter(items, "items");
                List<? extends t.f> list3 = items;
                ArrayList arrayList = new ArrayList(zr.q.i(list3));
                Iterator it = list3.iterator();
                int i10 = 0;
                while (true) {
                    boolean z10 = true;
                    if (it.hasNext()) {
                        Object next = it.next();
                        int i11 = i10 + 1;
                        if (i10 >= 0) {
                            t.f fVar = (t.f) next;
                            if (fVar instanceof t.a) {
                                t.a aVar = (t.a) fVar;
                                wl.i1 i1Var2 = k1Var.O;
                                if (i1Var2 != null) {
                                    if (i10 != 0) {
                                        z10 = false;
                                    }
                                    i1Var = new fo.z(aVar, i1Var2, z10, 16);
                                } else {
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                            } else if (fVar instanceof t.b) {
                                t.b bVar = (t.b) fVar;
                                wl.i1 i1Var3 = k1Var.O;
                                if (i1Var3 != null) {
                                    if (i10 != 0) {
                                        z10 = false;
                                    }
                                    i1Var = new fo.a0(bVar, i1Var3, z10, 16);
                                } else {
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                            } else if (fVar instanceof t.c) {
                                t.c cVar = (t.c) fVar;
                                ProductIds productIds = cVar.f36095j;
                                if (productIds == null || (list2 = productIds.getDefault()) == null || !(!list2.isEmpty())) {
                                    z10 = false;
                                }
                                if (z10) {
                                    wl.i1 i1Var4 = k1Var.O;
                                    if (i1Var4 != null) {
                                        v.a aVar2 = w7.v.Companion;
                                        String f02 = i1Var4.f0();
                                        aVar2.getClass();
                                        i1Var = new fo.c0(cVar, i1Var4, v.a.a(f02));
                                        k1Var.f14123g = i1Var;
                                    } else {
                                        Intrinsics.k("viewModel");
                                        throw null;
                                    }
                                }
                                i1Var = 0;
                            } else {
                                if (fVar instanceof t.d) {
                                    t.d dVar = (t.d) fVar;
                                    if (lj.o0.f(dVar.f36099i)) {
                                        if (i10 != 0) {
                                            z10 = false;
                                        }
                                        i1Var = new fo.i1(dVar, z10);
                                    }
                                }
                                i1Var = 0;
                            }
                            arrayList.add(i1Var);
                            i10 = i11;
                        } else {
                            zr.p.h();
                            throw null;
                        }
                    } else {
                        if (!arrayList.isEmpty()) {
                            gp.l lVar = k1Var.L;
                            lVar.C(new fo.j1(R.dimen.xxl_spacer, 6));
                            lVar.D(arrayList, true);
                            lVar.B(new fo.j1(R.dimen.no_spacer, 6));
                        }
                        return Unit.f21786a;
                    }
                }
            } else {
                Intrinsics.k("helper");
                throw null;
            }
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f0<T> implements yq.e {
        public f0() {
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x0154 A[ORIG_RETURN, RETURN] */
        @Override // yq.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void accept(Object obj) {
            String str;
            String str2;
            String str3;
            String str4;
            float f10;
            String str5;
            String str6;
            String str7;
            String str8;
            String str9;
            String str10;
            double d5;
            String str11;
            String str12;
            String str13;
            xl.s0 s0Var;
            xl.w0 w0Var;
            xl.d0 d0Var;
            String str14;
            wl.i1 i1Var = t0.this.A0;
            if (i1Var != null) {
                boolean z10 = false;
                i1Var.W2.s(false);
                xl.v vVar = i1Var.f34632x1.f15070b;
                if (vVar != null && (str14 = vVar.f36149c) != null) {
                    if (str14.length() > 0) {
                        z10 = true;
                    }
                    if (z10) {
                        str = str14;
                        String str15 = i1Var.f34638y1.f15070b;
                        String str16 = i1Var.f34644z1.f15070b;
                        str2 = i1Var.D3;
                        if (str2 == null) {
                            wl.b0 b0Var = i1Var.f34636y;
                            xl.y0 W0 = i1Var.W0();
                            if (W0 != null) {
                                str3 = W0.f36200a;
                            } else {
                                str3 = null;
                            }
                            if (str3 == null) {
                                str4 = "";
                            } else {
                                str4 = str3;
                            }
                            h1.o<String> oVar = i1Var.J1;
                            String str17 = oVar.f15070b;
                            if (str17 == null) {
                                str17 = "";
                            }
                            String str18 = i1Var.f34557h3;
                            if (str18 != null) {
                                xl.y0 W02 = i1Var.W0();
                                if (W02 != null) {
                                    f10 = (float) W02.f36205f;
                                } else {
                                    f10 = 0.0f;
                                }
                                h1.o<Integer> oVar2 = i1Var.f34553g3;
                                Integer num = oVar2.f15070b;
                                if (num == null) {
                                    num = 1;
                                }
                                Intrinsics.c(num);
                                int intValue = num.intValue();
                                String str19 = i1Var.f34572k3;
                                String str20 = i1Var.E3;
                                if (str20 != null) {
                                    str5 = lj.o0.k(str20);
                                } else {
                                    str5 = null;
                                }
                                if (str5 == null) {
                                    str6 = "";
                                } else {
                                    str6 = str5;
                                }
                                xl.y0 W03 = i1Var.W0();
                                if (W03 != null && (d0Var = W03.f36201b) != null) {
                                    str7 = d0Var.f35847d;
                                } else {
                                    str7 = null;
                                }
                                xl.y0 W04 = i1Var.W0();
                                if (W04 != null && (w0Var = W04.h) != null) {
                                    str8 = w0Var.f36162c;
                                } else {
                                    str8 = null;
                                }
                                xl.y0 W05 = i1Var.W0();
                                if (W05 != null && (s0Var = W05.f36208j) != null) {
                                    str9 = s0Var.f36073c;
                                } else {
                                    str9 = null;
                                }
                                String str21 = oVar.f15070b;
                                if (str21 == null) {
                                    str10 = "";
                                } else {
                                    str10 = str21;
                                }
                                b0Var.T2(str4, str17, str18, f10, str2, intValue, str, str15, str16, str19, str6, str7, str8, str9, str10);
                                hj.d dVar = i1Var.K;
                                String str22 = i1Var.f34557h3;
                                if (str22 != null) {
                                    d.a.a(dVar, "APPPRODUCT", "addtocart_op", str22, null, 8);
                                    xl.y0 W06 = i1Var.W0();
                                    if (W06 != null) {
                                        d5 = W06.f36205f;
                                    } else {
                                        d5 = 0.0d;
                                    }
                                    double d10 = d5;
                                    Integer num2 = oVar2.f15070b;
                                    if (num2 == null) {
                                        num2 = 1;
                                    }
                                    Intrinsics.c(num2);
                                    int intValue2 = num2.intValue();
                                    hj.j jVar = i1Var.I;
                                    String str23 = oVar.f15070b;
                                    if (str23 == null) {
                                        str11 = "";
                                    } else {
                                        str11 = str23;
                                    }
                                    double d11 = intValue2 * d10;
                                    String str24 = i1Var.f34557h3;
                                    if (str24 != null) {
                                        xl.y yVar = i1Var.f34605r3;
                                        if (yVar != null) {
                                            str12 = yVar.f36174b;
                                        } else {
                                            str12 = null;
                                        }
                                        if (str12 == null) {
                                            str13 = "";
                                        } else {
                                            str13 = str12;
                                        }
                                        hj.j.m(jVar, str2, str11, d10, d11, intValue2, "product_detail", false, str24, str13, 64);
                                        return;
                                    }
                                    Intrinsics.k("productId");
                                    throw null;
                                }
                                Intrinsics.k("productId");
                                throw null;
                            }
                            Intrinsics.k("productId");
                            throw null;
                        }
                        return;
                    }
                }
                str = null;
                String str152 = i1Var.f34638y1.f15070b;
                String str162 = i1Var.f34644z1.f15070b;
                str2 = i1Var.D3;
                if (str2 == null) {
                }
            } else {
                Intrinsics.k("productViewModel");
                throw null;
            }
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f1<T> implements yq.e {
        public f1() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            t0 t0Var = t0.this;
            Context context = t0Var.g0();
            fo.k1 k1Var = t0Var.I0;
            if (k1Var != null) {
                Intrinsics.checkNotNullParameter(context, "context");
                gp.l lVar = k1Var.f14127l;
                lVar.s();
                String string = context.getString(R.string.text_flower_notes_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                wl.i1 i1Var = k1Var.O;
                if (i1Var != null) {
                    gp.b bVar = new gp.b(new fo.v(i1Var, string, "accordion_notes"), true);
                    String string2 = context.getString(R.string.text_flower_only_for_reference);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    Boolean bool = Boolean.TRUE;
                    wl.i1 i1Var2 = k1Var.O;
                    if (i1Var2 != null) {
                        bVar.q(new fo.d(string2, null, bool, false, i1Var2, 26));
                        String string3 = context.getString(R.string.text_flower_notes_message_01);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        wl.i1 i1Var3 = k1Var.O;
                        if (i1Var3 != null) {
                            bVar.q(new fo.d(string3, null, null, false, i1Var3, 30));
                            String string4 = context.getString(R.string.text_flower_notes_message_02);
                            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                            wl.i1 i1Var4 = k1Var.O;
                            if (i1Var4 != null) {
                                bVar.q(new fo.d(string4, null, null, false, i1Var4, 30));
                                String string5 = context.getString(R.string.text_flower_notes_message_03);
                                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                                wl.i1 i1Var5 = k1Var.O;
                                if (i1Var5 != null) {
                                    bVar.q(new fo.d(string5, null, null, false, i1Var5, 30));
                                    String string6 = context.getString(R.string.text_app_flower_notes_message_04);
                                    wl.i1 i1Var6 = k1Var.O;
                                    if (i1Var6 != null) {
                                        Intrinsics.c(string6);
                                        bVar.q(new fo.d(string6, null, null, true, i1Var6, 14));
                                        String string7 = context.getString(R.string.text_flower_notes_message_05);
                                        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                                        wl.i1 i1Var7 = k1Var.O;
                                        if (i1Var7 != null) {
                                            bVar.q(new fo.d(string7, bool, null, false, i1Var7, 28));
                                            lVar.q(bVar);
                                            return;
                                        } else {
                                            Intrinsics.k("viewModel");
                                            throw null;
                                        }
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
            Intrinsics.k("helper");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f2 extends ms.j implements Function1<an.o1, Unit> {
        public f2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            g.a aVar = ho.g.B0;
            int i10 = t0.f14230b1;
            t0 t0Var = t0.this;
            t0Var.getClass();
            String z10 = zr.z.z(zr.p.e(Integer.valueOf(R.string.text_pre_order_notes_01), Integer.valueOf(R.string.text_pre_order_notes_02), Integer.valueOf(R.string.text_pre_order_notes_03), Integer.valueOf(R.string.text_pre_order_notes_04), Integer.valueOf(R.string.text_pre_order_notes_05)), "\n", null, null, new fo.b1(t0Var), 30);
            aVar.getClass();
            g.a.a(z10, R.string.text_pre_order_notes, R.string.text_ok, "dialogTagPreOrder", null).z0(t0Var.t(), "");
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g extends ms.j implements Function1<List<? extends t.f>, Unit> {
        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends t.f> list) {
            gp.i iVar;
            List<? extends t.f> items = list;
            fo.k1 k1Var = t0.this.I0;
            if (k1Var != null) {
                Intrinsics.c(items);
                Intrinsics.checkNotNullParameter(items, "items");
                List<? extends t.f> list2 = items;
                ArrayList arrayList = new ArrayList(zr.q.i(list2));
                Iterator<T> it = list2.iterator();
                int i10 = 0;
                while (true) {
                    boolean z10 = true;
                    if (it.hasNext()) {
                        Object next = it.next();
                        int i11 = i10 + 1;
                        if (i10 >= 0) {
                            t.f fVar = (t.f) next;
                            if (fVar instanceof t.a) {
                                t.a aVar = (t.a) fVar;
                                wl.i1 i1Var = k1Var.O;
                                if (i1Var != null) {
                                    if (i10 != 0) {
                                        z10 = false;
                                    }
                                    iVar = new fo.z(aVar, i1Var, z10, 24);
                                } else {
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                            } else if (fVar instanceof t.b) {
                                t.b bVar = (t.b) fVar;
                                wl.i1 i1Var2 = k1Var.O;
                                if (i1Var2 != null) {
                                    if (i10 != 0) {
                                        z10 = false;
                                    }
                                    iVar = new fo.a0(bVar, i1Var2, z10, 24);
                                } else {
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                            } else {
                                iVar = null;
                            }
                            arrayList.add(iVar);
                            i10 = i11;
                        } else {
                            zr.p.h();
                            throw null;
                        }
                    } else {
                        if (!arrayList.isEmpty()) {
                            gp.l lVar = k1Var.K;
                            lVar.C(new fo.j1(R.dimen.xl_spacer, 6));
                            lVar.D(arrayList, true);
                            lVar.B(new fo.j1(R.dimen.xxl_spacer, 6));
                        }
                        return Unit.f21786a;
                    }
                }
            } else {
                Intrinsics.k("helper");
                throw null;
            }
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g0 extends ms.j implements Function1<an.o1, Unit> {
        public g0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            wl.i1 i1Var = t0.this.A0;
            if (i1Var != null) {
                String str = i1Var.f34557h3;
                if (str != null) {
                    i1Var.f34636y.e0(str);
                    return Unit.f21786a;
                }
                Intrinsics.k("productId");
                throw null;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g1<T> implements yq.e {
        public g1() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            boolean booleanValue = ((Boolean) obj).booleanValue();
            t0 t0Var = t0.this;
            if (booleanValue) {
                int i10 = t0.f14230b1;
                t0Var.H0().j();
                t0Var.X0 = null;
                fo.k1 k1Var = t0Var.I0;
                if (k1Var != null) {
                    fo.o2 o2Var = k1Var.f14135t;
                    if (o2Var != null) {
                        zb zbVar = o2Var.f14193e;
                        if (zbVar != null) {
                            zbVar.n0(Boolean.FALSE);
                            return;
                        }
                        return;
                    }
                    Intrinsics.k("storeInventoriesItem");
                    throw null;
                }
                Intrinsics.k("helper");
                throw null;
            }
            fo.k1 k1Var2 = t0Var.I0;
            if (k1Var2 != null) {
                fo.o2 o2Var2 = k1Var2.f14135t;
                if (o2Var2 != null) {
                    zb zbVar2 = o2Var2.f14193e;
                    if (zbVar2 != null) {
                        zbVar2.n0(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                Intrinsics.k("storeInventoriesItem");
                throw null;
            }
            Intrinsics.k("helper");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g2 extends ms.j implements Function1<String, Unit> {
        public g2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String url = str;
            t0 t0Var = t0.this;
            fn.a w02 = t0Var.w0();
            Intrinsics.c(url);
            Intrinsics.checkNotNullParameter(url, "url");
            vt.a.f33658a.f("openSharesheet: ".concat(url), new Object[0]);
            Intrinsics.checkNotNullParameter(url, "url");
            Intent intent = new Intent();
            intent.setAction("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.TEXT", url);
            intent.setType("text/plain");
            Intent createChooser = Intent.createChooser(intent, null);
            Intrinsics.checkNotNullExpressionValue(createChooser, "createChooser(...)");
            lj.i.j(w02.f14016a, createChooser);
            hj.a s02 = t0Var.s0();
            wl.i1 i1Var = t0Var.A0;
            if (i1Var != null) {
                hj.a.b(s02, "Products", "Click_Share", null, 0L, i1Var.D3, null, null, null, null, null, null, null, null, null, 131004);
                return Unit.f21786a;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h extends ms.j implements Function1<t.f, Unit> {
        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(t.f fVar) {
            t.a aVar;
            t.f fVar2 = fVar;
            t0 t0Var = t0.this;
            fn.a w02 = t0Var.w0();
            androidx.fragment.app.v f02 = t0Var.f0();
            Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
            an.a0 C0 = t0Var.C0();
            k7.b bVar = t0Var.f14238y0;
            String str = null;
            if (bVar != null) {
                if (fVar2 instanceof t.a) {
                    aVar = (t.a) fVar2;
                } else {
                    aVar = null;
                }
                if (aVar != null) {
                    str = aVar.f36084i;
                }
                an.m mVar = new an.m(new fo.t2(w02, f02, C0, bVar, str));
                Uri parse = Uri.parse(fVar2.d());
                Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
                mVar.a(parse);
                return Unit.f21786a;
            }
            Intrinsics.k("endpoint");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h0 extends ms.j implements Function1<xl.b, Unit> {
        public h0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(xl.b bVar) {
            hl.f fVar;
            float f10;
            String str;
            int i10;
            boolean z10;
            float f11;
            float f12;
            boolean z11;
            String str2;
            yk.a aVar;
            xl.b bVar2 = bVar;
            a.C0276a c0276a = kn.a.F0;
            float f13 = bVar2.f35809d;
            String str3 = bVar2.f35808c;
            int i11 = bVar2.f35807b;
            boolean z12 = bVar2.f35811f;
            float f14 = bVar2.f35810e;
            float f15 = bVar2.f35812g;
            t0 t0Var = t0.this;
            wl.i1 i1Var = t0Var.A0;
            if (i1Var != null) {
                boolean C1 = i1Var.C1();
                wl.i1 i1Var2 = t0Var.A0;
                if (i1Var2 != null) {
                    yk.b recommendationPageType = yk.b.ADD_TO_CART;
                    Intrinsics.checkNotNullParameter(recommendationPageType, "recommendationPageType");
                    Iterator<hl.f> it = i1Var2.M4.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            fVar = it.next();
                            if (Intrinsics.a(fVar.f15976c, recommendationPageType.getPageType())) {
                                break;
                            }
                        } else {
                            fVar = null;
                            break;
                        }
                    }
                    hl.f fVar2 = fVar;
                    if (fVar2 != null) {
                        str2 = "productViewModel";
                        z11 = C1;
                        f12 = f15;
                        f11 = f14;
                        z10 = z12;
                        i10 = i11;
                        str = str3;
                        f10 = f13;
                        aVar = new yk.a(fVar2.f15974a, fVar2.f15975b, fVar2.f15976c, fVar2.f15977d, fVar2.f15978e, fVar2.f15979f, fVar2.f15980g, fVar2.h, fVar2.f15981i, fVar2.f15982j, fVar2.f15983k, fVar2.f15984l, fVar2.f15985m);
                    } else {
                        f10 = f13;
                        str = str3;
                        i10 = i11;
                        z10 = z12;
                        f11 = f14;
                        f12 = f15;
                        z11 = C1;
                        str2 = "productViewModel";
                        aVar = null;
                    }
                    wl.i1 i1Var3 = t0Var.A0;
                    if (i1Var3 != null) {
                        String w12 = i1Var3.w1();
                        c0276a.getClass();
                        kn.a a10 = a.C0276a.a(f10, str, i10, z10, f11, f12, z11, aVar, w12);
                        androidx.fragment.app.h0 w10 = t0Var.w();
                        Intrinsics.checkNotNullExpressionValue(w10, "getParentFragmentManager(...)");
                        a10.z0(w10, null);
                        t0Var.t0().s(true);
                        return Unit.f21786a;
                    }
                    Intrinsics.k(str2);
                    throw null;
                }
                Intrinsics.k("productViewModel");
                throw null;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h1 extends ms.j implements Function1<an.o1, Unit> {
        public h1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            new g3().z0(t0.this.w(), null);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h2 extends ms.j implements Function1<xl.f1, Unit> {
        public h2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(xl.f1 f1Var) {
            xl.f1 f1Var2 = f1Var;
            fn.a w02 = t0.this.w0();
            String productId = f1Var2.f35875a;
            Intrinsics.checkNotNullParameter(productId, "productId");
            String productName = f1Var2.f35876b;
            Intrinsics.checkNotNullParameter(productName, "productName");
            String priceGroup = f1Var2.f35877c;
            Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
            int i10 = ReviewListActivity.f11058c;
            Activity activity = w02.f14016a;
            Context context = activity.getBaseContext();
            Intrinsics.checkNotNullExpressionValue(context, "getBaseContext(...)");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(productName, "productName");
            Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
            Intent intent = new Intent(context, (Class<?>) ReviewListActivity.class);
            intent.putExtra("product_id", productId);
            intent.putExtra("product_name", productName);
            intent.putExtra("price_group", priceGroup);
            intent.putExtra("is_flower", f1Var2.f35878d);
            intent.putExtra("write_review_available", f1Var2.f35879e);
            activity.startActivity(intent);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i extends ms.j implements Function1<t.f, Unit> {
        public i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(t.f fVar) {
            t.f item = fVar;
            fo.k1 k1Var = t0.this.I0;
            if (k1Var != null) {
                Intrinsics.c(item);
                Intrinsics.checkNotNullParameter(item, "item");
                ArrayList arrayList = k1Var.N;
                arrayList.remove(item);
                k1Var.a(zr.z.M(arrayList));
                return Unit.f21786a;
            }
            Intrinsics.k("helper");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i0 extends ms.j implements Function1<an.o1, Unit> {
        public i0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            fo.k1 k1Var = t0.this.I0;
            if (k1Var != null) {
                k1.a<fo.w> aVar = k1Var.F;
                if (aVar != null) {
                    aVar.H();
                    return Unit.f21786a;
                }
                Intrinsics.k("alterationSection");
                throw null;
            }
            Intrinsics.k("helper");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i1 extends ms.j implements Function1<xl.l1, Unit> {
        public i1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(xl.l1 l1Var) {
            xl.l1 l1Var2 = l1Var;
            t0 t0Var = t0.this;
            hj.j.t(t0Var.u0(), "store_infomation_promotion_banner", "display_banner", l1Var2.f35978c, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
            fo.v2.A0.getClass();
            String imageUrl = l1Var2.f35979d;
            Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
            String campaignUrl = l1Var2.f35980e;
            Intrinsics.checkNotNullParameter(campaignUrl, "campaignUrl");
            String campaignName = l1Var2.f35978c;
            Intrinsics.checkNotNullParameter(campaignName, "campaignName");
            fo.v2 v2Var = new fo.v2();
            Bundle bundle = new Bundle();
            bundle.putString("imageUrl", imageUrl);
            bundle.putString("campaignUrl", campaignUrl);
            bundle.putString("campaignName", campaignName);
            v2Var.k0(bundle);
            v2Var.z0(t0Var.t(), "PromotionalInfoBanner");
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i2 extends ms.j implements Function1<mm.e, Unit> {
        public i2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(mm.e eVar) {
            mm.e eVar2 = eVar;
            t0 t0Var = t0.this;
            if (t0Var.G()) {
                fn.a w02 = t0Var.w0();
                Intrinsics.c(eVar2);
                wl.i1 i1Var = t0Var.A0;
                String str = null;
                if (i1Var != null) {
                    xl.m1 m1Var = i1Var.M2;
                    if (m1Var != null) {
                        str = m1Var.f36003b;
                    }
                    w02.f(eVar2, str);
                } else {
                    Intrinsics.k("productViewModel");
                    throw null;
                }
            }
            t0Var.t0().s(true);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class j extends ms.j implements Function1<gk.n, Unit> {

        /* compiled from: ProductFragment.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f14278a;

            static {
                int[] iArr = new int[o.a.values().length];
                try {
                    iArr[o.a.BASKET_EXCEED_LIMIT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[o.a.EC_TOKEN_EXPIRED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[o.a.ACCESS_RESTRICTION.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[o.a.ACCESS_RESTRICTION_WITH_ADD_TO_BASKET.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[o.a.ALTERATION_DISABLED.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[o.a.MUST_BE_QUEUED.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f14278a = iArr;
            }
        }

        public j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(gk.n nVar) {
            int i10;
            androidx.fragment.app.h0 h0Var;
            Throwable th2;
            QueueItException queueItException;
            String str;
            Object obj;
            String str2;
            gk.n it = nVar;
            Intrinsics.checkNotNullParameter(it, "it");
            o.a aVar = it.h;
            if (aVar == null) {
                i10 = -1;
            } else {
                i10 = a.f14278a[aVar.ordinal()];
            }
            boolean z10 = false;
            Unit unit = null;
            Object obj2 = null;
            androidx.fragment.app.a1 a1Var = null;
            t0 fragment = t0.this;
            switch (i10) {
                case 1:
                    int i11 = t0.f14230b1;
                    new fo.w2().z0(fragment.w(), null);
                    break;
                case 2:
                    Integer num = it.f14836b;
                    if (num != null) {
                        int intValue = num.intValue();
                        int i12 = fo.p.A0;
                        String y10 = fragment.y(intValue);
                        Intrinsics.checkNotNullExpressionValue(y10, "getString(...)");
                        p.a.a(y10).z0(fragment.w(), null);
                        unit = Unit.f21786a;
                    }
                    if (unit == null) {
                        int i13 = tn.a.B0;
                        a.C0444a.a(CloseCodes.PROTOCOL_ERROR, fragment).z0(fragment.w(), "");
                        break;
                    }
                    break;
                case 3:
                    hj.j.t(fragment.u0(), "access_restriction", "display_dialog", "product_detail", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                    g.a aVar2 = ho.g.B0;
                    wl.i1 i1Var = fragment.A0;
                    if (i1Var != null) {
                        String a10 = i1Var.D.a();
                        if (a10.length() == 0) {
                            z10 = true;
                        }
                        if (z10) {
                            a10 = fragment.g0().getString(R.string.text_app_error_excessive_access_dialog_description);
                            Intrinsics.checkNotNullExpressionValue(a10, "getString(...)");
                        }
                        aVar2.getClass();
                        g.a.a(a10, R.string.text_app_error_excessive_access_dialog_title, R.string.text_ok, "dialogTagExcessiveError", "AccessRestriction").z0(fragment.t(), "");
                        break;
                    } else {
                        Intrinsics.k("productViewModel");
                        throw null;
                    }
                case 4:
                    wl.i1 i1Var2 = fragment.A0;
                    if (i1Var2 != null) {
                        ac.g.B(fragment, i1Var2.D.a());
                        break;
                    } else {
                        Intrinsics.k("productViewModel");
                        throw null;
                    }
                case 5:
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    Bundle bundle = new Bundle();
                    if (fragment == null || (h0Var = fragment.t()) == null) {
                        h0Var = null;
                    }
                    if (h0Var != null) {
                        if (fragment != null) {
                            a1Var = fragment.A();
                        }
                        if (a1Var != null) {
                            bundle.putInt("title", R.string.text_reload_page);
                            bundle.putInt("message", R.string.text_error_alteration_unavailable);
                            h0Var.c0("positive_listener", a1Var, new a1.d(new fo.x0(fragment), 7));
                            bundle.putInt("positive_label", android.R.string.ok);
                            e9.a aVar3 = new e9.a();
                            aVar3.k0(bundle);
                            aVar3.z0(fragment.t(), "");
                            break;
                        } else {
                            throw new IllegalStateException("Required value was null.");
                        }
                    } else {
                        throw new IllegalStateException("Required value was null.");
                    }
                    break;
                case 6:
                    gk.o oVar = it.f14839e;
                    if (oVar != null) {
                        th2 = oVar.f14842a;
                    } else {
                        th2 = null;
                    }
                    if (th2 instanceof QueueItException) {
                        queueItException = (QueueItException) th2;
                    } else {
                        queueItException = null;
                    }
                    if (queueItException != null && (str = queueItException.f7980b) != null) {
                        w7.a0 a0Var = queueItException.f7981c;
                        int i14 = t0.f14230b1;
                        fragment.getClass();
                        try {
                            Uri parse = Uri.parse(URLDecoder.decode(str, StandardCharsets.UTF_8.name()));
                            String queryParameter = parse.getQueryParameter("c");
                            String queryParameter2 = parse.getQueryParameter("e");
                            try {
                                h.a aVar4 = yr.h.f37737b;
                                obj = parse.getQueryParameter("cid");
                            } catch (Throwable th3) {
                                h.a aVar5 = yr.h.f37737b;
                                obj = yr.i.a(th3);
                            }
                            if (!(obj instanceof h.b)) {
                                obj2 = obj;
                            }
                            String str3 = (String) obj2;
                            if (str3 == null) {
                                str2 = "";
                            } else {
                                str2 = str3;
                            }
                            zi.m mVar = new zi.m(fragment.f0(), queryParameter, queryParameter2, str2, new fo.c1(fragment, a0Var), new zi.s(0));
                            fragment.f0();
                            mVar.a();
                            break;
                        } catch (QueueITException e10) {
                            vt.a.f33658a.d(e10, a0.a.k("error: ", e10.getMessage()), new Object[0]);
                            break;
                        } catch (UnsupportedEncodingException e11) {
                            vt.a.f33658a.d(e11, a0.a.k("error: ", e11.getMessage()), new Object[0]);
                            break;
                        }
                    }
                    break;
                default:
                    mn mnVar = fragment.H0;
                    if (mnVar != null) {
                        View view = mnVar.f15082e;
                        Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                        wl.i1 i1Var3 = fragment.A0;
                        if (i1Var3 != null) {
                            an.i1 i1Var4 = fragment.f14235v0;
                            if (i1Var4 != null) {
                                lj.o.i(fragment, it, view, i1Var3, i1Var4, 0, false, 48);
                                break;
                            } else {
                                Intrinsics.k("networkStateObserver");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("productViewModel");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("binding");
                        throw null;
                    }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class j0 extends ms.j implements Function1<an.o1, Unit> {
        public j0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            fo.k1 k1Var = t0.this.I0;
            if (k1Var != null) {
                k1.a<fo.i2> aVar = k1Var.G;
                if (aVar != null) {
                    aVar.H();
                    return Unit.f21786a;
                }
                Intrinsics.k("priceSection");
                throw null;
            }
            Intrinsics.k("helper");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class j1 extends ms.j implements Function1<Pair<? extends Boolean, ? extends Boolean>, Unit> {
        public j1() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends Boolean, ? extends Boolean> pair) {
            boolean z10;
            Pair<? extends Boolean, ? extends Boolean> pair2 = pair;
            boolean booleanValue = ((Boolean) pair2.f21784a).booleanValue();
            boolean booleanValue2 = ((Boolean) pair2.f21785b).booleanValue();
            t0 t0Var = t0.this;
            Context u = t0Var.u();
            int i10 = 1;
            if (u != null && !lj.i.h(lj.i.a(u))) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                mn mnVar = t0Var.H0;
                if (mnVar != null) {
                    Snackbar i11 = Snackbar.i(mnVar.f15082e, t0Var.y(R.string.text_no_internet_connection), -2);
                    Intrinsics.checkNotNullExpressionValue(i11, "make(...)");
                    Intrinsics.checkNotNullParameter(i11, "<this>");
                    ((TextView) i11.f9442i.findViewById(R.id.snackbar_action)).setAllCaps(false);
                    i11.k(t0Var.y(R.string.text_retry), new fo.p0(t0Var, i10));
                    i11.l();
                } else {
                    Intrinsics.k("binding");
                    throw null;
                }
            } else if (booleanValue) {
                new i3().z0(t0Var.w(), null);
            } else if (booleanValue2) {
                t0Var.w0().L();
            } else {
                wl.i1 i1Var = t0Var.A0;
                if (i1Var != null) {
                    i1Var.L();
                } else {
                    Intrinsics.k("productViewModel");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class j2 extends ms.j implements Function1<an.o1, Unit> {
        public j2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            wl.k kVar = t0.this.C0;
            if (kVar != null) {
                kVar.u.c(an.o1.f1589a);
                return Unit.f21786a;
            }
            Intrinsics.k("cartAddedBottomSheetDialogViewModel");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class k extends ms.j implements Function1<an.o1, Unit> {
        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            new ho.b().z0(t0.this.t(), "");
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class k0 extends ms.j implements Function1<an.o1, Unit> {
        public k0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            t0 t0Var = t0.this;
            fo.k1 k1Var = t0Var.I0;
            if (k1Var != null) {
                k1Var.f14137w.s();
                fo.k1 k1Var2 = t0Var.I0;
                if (k1Var2 != null) {
                    k1.a<fo.m0> aVar = k1Var2.f14134s;
                    if (aVar != null) {
                        aVar.H();
                        return Unit.f21786a;
                    }
                    Intrinsics.k("productFlowerStoreHeaderItem");
                    throw null;
                }
                Intrinsics.k("helper");
                throw null;
            }
            Intrinsics.k("helper");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class k1 extends ms.j implements Function1<an.o1, Unit> {
        public k1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            new fo.j().z0(t0.this.w(), null);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class k2 extends ms.j implements Function1<mm.f, Unit> {
        public k2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(mm.f fVar) {
            String str;
            Object obj;
            String str2;
            String str3;
            boolean z10;
            String str4;
            mm.h hVar;
            mm.f storeBaskets = fVar;
            t0 t0Var = t0.this;
            if (t0Var.G()) {
                wl.i1 i1Var = t0Var.A0;
                String str5 = null;
                if (i1Var != null) {
                    Intrinsics.c(storeBaskets);
                    Intrinsics.checkNotNullParameter(storeBaskets, "storeBaskets");
                    xl.m1 m1Var = i1Var.M2;
                    if (m1Var != null) {
                        str = m1Var.h;
                    } else {
                        str = null;
                    }
                    Iterator<T> it = storeBaskets.f23341a.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj = it.next();
                            if (Intrinsics.a(((mm.e) obj).f23339e, "STORE")) {
                                break;
                            }
                        } else {
                            obj = null;
                            break;
                        }
                    }
                    mm.e eVar = (mm.e) obj;
                    if (eVar != null && (hVar = eVar.f23340f) != null) {
                        str2 = hVar.f23346c;
                    } else {
                        str2 = null;
                    }
                    a.C0488a c0488a = vt.a.f33658a;
                    c0488a.a(a0.a.k("selected store id : ", str), new Object[0]);
                    c0488a.a("previous store id : " + str2, new Object[0]);
                    if (eVar != null) {
                        str3 = eVar.f23335a;
                    } else {
                        str3 = null;
                    }
                    i1Var.N3 = str3;
                    if (eVar != null) {
                        str5 = eVar.f23336b;
                    }
                    i1Var.P3 = str5;
                    boolean z11 = true;
                    if (str != null && !kotlin.text.n.k(str)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (!z10) {
                        if (str2 != null && !kotlin.text.n.k(str2)) {
                            z11 = false;
                        }
                        if (!z11 && !Intrinsics.a(str, str2)) {
                            xl.m1 m1Var2 = i1Var.M2;
                            if (m1Var2 == null || (str4 = m1Var2.f36003b) == null) {
                                str4 = "";
                            }
                            i1Var.Q3 = str4;
                            i1Var.R3 = eVar.f23340f.f23345b;
                            i1Var.B.y0();
                        } else {
                            i1Var.O3 = false;
                            i1Var.S3.c(an.o1.f1589a);
                        }
                    }
                } else {
                    Intrinsics.k("productViewModel");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class l extends ms.j implements Function1<an.o1, Unit> {
        public l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            new ho.a().z0(t0.this.t(), "");
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class l0 extends ms.j implements Function1<String, Unit> {
        public l0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String str2 = str;
            t0 t0Var = t0.this;
            wl.i1 i1Var = t0Var.A0;
            if (i1Var != null) {
                if (i1Var.f34624v3) {
                    fo.k1 k1Var = t0Var.I0;
                    if (k1Var != null) {
                        k1.a<fo.f> aVar = k1Var.H;
                        if (aVar != null) {
                            if (aVar.F()) {
                                k1.a<fo.f> aVar2 = k1Var.H;
                                if (aVar2 != null) {
                                    aVar2.E();
                                } else {
                                    Intrinsics.k("couponPromotionSection");
                                    throw null;
                                }
                            }
                            fo.k1 k1Var2 = t0Var.I0;
                            if (k1Var2 != null) {
                                k1.a<b3> aVar3 = k1Var2.I;
                                if (aVar3 != null) {
                                    aVar3.H();
                                } else {
                                    Intrinsics.k("regionalPromotionSection");
                                    throw null;
                                }
                            } else {
                                Intrinsics.k("helper");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("couponPromotionSection");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("helper");
                        throw null;
                    }
                } else {
                    fo.k1 k1Var3 = t0Var.I0;
                    if (k1Var3 != null) {
                        k1.a<fo.f> aVar4 = k1Var3.H;
                        if (aVar4 != null) {
                            aVar4.H();
                            fo.k1 k1Var4 = t0Var.I0;
                            if (k1Var4 != null) {
                                k1.a<b3> aVar5 = k1Var4.I;
                                if (aVar5 != null) {
                                    aVar5.E();
                                } else {
                                    Intrinsics.k("regionalPromotionSection");
                                    throw null;
                                }
                            } else {
                                Intrinsics.k("helper");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("couponPromotionSection");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("helper");
                        throw null;
                    }
                }
                hj.j.t(t0Var.u0(), "coupon_promotion_pdp", "display_coupon_promotion_pdp", str2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                hj.a.b(t0Var.s0(), "coupon_promotion_pdp", "display_coupon_promotion_pdp", str2, 0L, null, null, null, null, null, null, null, null, null, null, 131064);
                return Unit.f21786a;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class l1 extends ms.j implements Function1<p3, Unit> {
        public l1() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(p3 p3Var) {
            View view;
            TextView textView;
            String str;
            p3 p3Var2 = p3Var;
            t0 t0Var = t0.this;
            fo.k1 k1Var = t0Var.I0;
            CharSequence charSequence = null;
            if (k1Var != null) {
                gp.e<gp.h> eVar = k1Var.f14117a;
                if (eVar != null) {
                    fo.e2 e2Var = k1Var.f14131p;
                    if (e2Var != null) {
                        int H = eVar.H(e2Var);
                        mn mnVar = t0Var.H0;
                        if (mnVar != null) {
                            RecyclerView.n layoutManager = mnVar.F.getLayoutManager();
                            if (layoutManager != null) {
                                view = layoutManager.B(H);
                            } else {
                                view = null;
                            }
                            if (p3Var2 instanceof d3) {
                                wl.i1 i1Var = t0Var.A0;
                                if (i1Var != null) {
                                    if (i1Var.f34563i4.f15069b) {
                                        fn.a.T(t0Var.w0(), ((d3) p3Var2).f14060a, t0Var.y(R.string.text_sizechart), false, null, Boolean.TRUE, 236);
                                    } else {
                                        fn.a.S(t0Var.w0(), ((d3) p3Var2).f14060a, t0Var.y(R.string.text_sizechart), null, null, null, 124);
                                    }
                                    t0Var.G0().j();
                                } else {
                                    Intrinsics.k("productViewModel");
                                    throw null;
                                }
                            } else if (p3Var2 instanceof fo.c) {
                                t0Var.V0.getValue().j();
                                fn.a w02 = t0Var.w0();
                                String A = t0Var.C0().A();
                                wl.i1 i1Var2 = t0Var.A0;
                                if (i1Var2 != null) {
                                    xl.y yVar = i1Var2.f34605r3;
                                    if (yVar != null) {
                                        str = yVar.f36182k;
                                    } else {
                                        str = null;
                                    }
                                    if (yVar != null) {
                                        charSequence = yVar.f36174b;
                                    }
                                    fn.a.S(w02, A, null, str, charSequence, null, 78);
                                    t0Var.f14232s0 = true;
                                } else {
                                    Intrinsics.k("productViewModel");
                                    throw null;
                                }
                            } else if (p3Var2 instanceof c3) {
                                fn.a.T(t0Var.w0(), a0.f.n(new Object[]{((c3) p3Var2).f14044a}, 1, t0Var.C0().p0(), "format(...)"), t0Var.y(R.string.text_review_entrytitle), false, null, null, 492);
                            } else if (p3Var2 instanceof j3) {
                                fn.a w03 = t0Var.w0();
                                String l02 = t0Var.C0().l0();
                                if (view != null && (textView = (TextView) view.findViewById(R.id.forBeginner)) != null) {
                                    charSequence = textView.getText();
                                }
                                fn.a.S(w03, l02, String.valueOf(charSequence), null, null, null, 124);
                            } else if (p3Var2 instanceof fo.a3) {
                                fn.a.S(t0Var.w0(), t0Var.C0().n0(), t0Var.y(R.string.text_return_policy), null, null, null, 124);
                            } else if (p3Var2 instanceof fo.a) {
                                fn.a w04 = t0Var.w0();
                                an.f2 f2Var = w04.f14017b;
                                String d5 = f2Var.f1489a.d();
                                w7.b bVar = f2Var.f1490b;
                                fn.a.S(w04, d5 + "/" + bVar.B0() + "/" + bVar.getLocale() + "/special-feature/uniqlo-flower", null, null, null, null, 126);
                            } else if (p3Var2 instanceof fo.l) {
                                fn.a w05 = t0Var.w0();
                                w05.f14017b.getClass();
                                fn.a.S(w05, "https://faq.uniqlo.com/articles/FAQ/100008119#checkout_delivery", null, null, null, null, 126);
                            } else if (p3Var2 instanceof fo.q) {
                                fn.a.S(t0Var.w0(), t0Var.C0().r0(), t0Var.y(R.string.text_about_store_inventory_purchase), null, null, null, 124);
                            } else if (p3Var2 instanceof fo.o) {
                                fn.a.S(t0Var.w0(), t0Var.C0().m0(), t0Var.y(R.string.text_length_feeling), null, null, null, 124);
                            } else if (p3Var2 instanceof h3) {
                                t0Var.w0().I();
                            } else if (p3Var2 instanceof fo.m) {
                                fn.a w06 = t0Var.w0();
                                an.f2 f2Var2 = w06.f14017b;
                                String d10 = f2Var2.f1489a.d();
                                w7.b bVar2 = f2Var2.f1490b;
                                fn.a.S(w06, d10 + "/" + bVar2.B0() + "/" + bVar2.getLocale() + "/special-feature/measurement", null, null, null, null, 126);
                            } else if (p3Var2 instanceof fo.r) {
                                fn.a.S(t0Var.w0(), ((fo.r) p3Var2).f14212a, null, null, null, null, 126);
                            }
                            return Unit.f21786a;
                        }
                        Intrinsics.k("binding");
                        throw null;
                    }
                    Intrinsics.k("otherItem");
                    throw null;
                }
                Intrinsics.k("adapter");
                throw null;
            }
            Intrinsics.k("helper");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class l2 extends ms.j implements Function1<mm.a, Unit> {
        public l2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(mm.a aVar) {
            mm.a count = aVar;
            t0 t0Var = t0.this;
            if (t0Var.G()) {
                wl.i1 i1Var = t0Var.A0;
                if (i1Var != null) {
                    Intrinsics.c(count);
                    Intrinsics.checkNotNullParameter(count, "count");
                    int i10 = count.f23323b;
                    if (i10 == 0) {
                        i1Var.O3 = true;
                        i1Var.S3.c(an.o1.f1589a);
                    } else if (i10 > 0) {
                        i1Var.O3 = true;
                        i1Var.U3.c(new Pair<>(i1Var.R3, i1Var.Q3));
                    }
                } else {
                    Intrinsics.k("productViewModel");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class m extends ms.j implements Function1<an.o1, Unit> {
        public m() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            new ho.f().z0(t0.this.t(), "");
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class m0 extends ms.j implements Function1<String, Unit> {
        public m0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String str2 = str;
            t0 t0Var = t0.this;
            fn.a.i(t0Var.w0(), null, null, 3);
            hj.j.t(t0Var.u0(), "coupon_promotion_pdp", "click_coupon_promotion_pdp", str2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
            hj.a.b(t0Var.s0(), "coupon_promotion_pdp", "click_coupon_promotion_pdp", str2, 0L, null, null, null, null, null, null, null, null, null, null, 131064);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class m1 extends ms.j implements Function1<an.o1, Unit> {
        public m1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            t0 t0Var = t0.this;
            t0Var.w0().m(t0Var, 12);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class m2 extends ms.j implements Function1<gk.n, Unit> {

        /* compiled from: ProductFragment.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f14294a;

            static {
                int[] iArr = new int[o.a.values().length];
                try {
                    iArr[o.a.EC_TOKEN_EXPIRED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[o.a.BASKET_EXCEED_LIMIT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f14294a = iArr;
            }
        }

        public m2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(gk.n nVar) {
            int i10;
            gk.n it = nVar;
            Intrinsics.checkNotNullParameter(it, "it");
            boolean z10 = it.f14840f instanceof o.b.d;
            t0 t0Var = t0.this;
            if (z10) {
                o.a aVar = it.h;
                if (aVar == null) {
                    i10 = -1;
                } else {
                    i10 = a.f14294a[aVar.ordinal()];
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        b.a aVar2 = new b.a(t0Var.g0(), R.style.CustomDialog);
                        aVar2.a(R.string.text_alert_description);
                        aVar2.setPositiveButton(R.string.text_try_again, new o9.c(it, 5)).create().show();
                    } else {
                        wl.i1 i1Var = t0Var.A0;
                        if (i1Var != null) {
                            i1Var.N2.s(true);
                        } else {
                            Intrinsics.k("productViewModel");
                            throw null;
                        }
                    }
                } else {
                    t0Var.w0().m(t0Var, 17);
                }
            } else {
                mn mnVar = t0Var.H0;
                if (mnVar != null) {
                    View view = mnVar.f15082e;
                    Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                    wl.e eVar = t0Var.B0;
                    if (eVar != null) {
                        an.i1 i1Var2 = t0Var.f14235v0;
                        if (i1Var2 != null) {
                            lj.o.i(t0Var, it, view, eVar, i1Var2, 0, false, 48);
                        } else {
                            Intrinsics.k("networkStateObserver");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("bisViewModel");
                        throw null;
                    }
                } else {
                    Intrinsics.k("binding");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class n extends ms.j implements Function1<an.o1, Unit> {
        public n() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            go.c cVar = new go.c();
            androidx.fragment.app.h0 w10 = t0.this.w();
            Intrinsics.checkNotNullExpressionValue(w10, "getParentFragmentManager(...)");
            cVar.z0(w10, null);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class n0 extends ms.j implements Function1<an.o1, Unit> {
        public n0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            fo.k1 k1Var = t0.this.I0;
            if (k1Var != null) {
                k1.a<fo.i2> aVar = k1Var.G;
                if (aVar != null) {
                    aVar.E();
                    return Unit.f21786a;
                }
                Intrinsics.k("priceSection");
                throw null;
            }
            Intrinsics.k("helper");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class n1 extends ms.j implements Function1<String, Unit> {
        public n1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String str2 = str;
            Intrinsics.c(str2);
            t0.z0(t0.this, str2, true);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class n2 extends ms.j implements Function1<gk.n, Unit> {

        /* compiled from: ProductFragment.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f14299a;

            static {
                int[] iArr = new int[o.a.values().length];
                try {
                    iArr[o.a.ACCESS_RESTRICTION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f14299a = iArr;
            }
        }

        public n2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(gk.n nVar) {
            int i10;
            gk.n it = nVar;
            Intrinsics.checkNotNullParameter(it, "it");
            o.a aVar = it.h;
            if (aVar == null) {
                i10 = -1;
            } else {
                i10 = a.f14299a[aVar.ordinal()];
            }
            t0 t0Var = t0.this;
            if (i10 == 1) {
                wl.i1 i1Var = t0Var.A0;
                if (i1Var != null) {
                    ac.g.B(t0Var, i1Var.D.a());
                } else {
                    Intrinsics.k("productViewModel");
                    throw null;
                }
            } else {
                mn mnVar = t0Var.H0;
                if (mnVar != null) {
                    View view = mnVar.f15082e;
                    Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                    wl.e eVar = t0Var.B0;
                    if (eVar != null) {
                        an.i1 i1Var2 = t0Var.f14235v0;
                        if (i1Var2 != null) {
                            lj.o.i(t0Var, it, view, eVar, i1Var2, 0, false, 48);
                        } else {
                            Intrinsics.k("networkStateObserver");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("bisViewModel");
                        throw null;
                    }
                } else {
                    Intrinsics.k("binding");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class o extends ms.j implements Function1<Integer, Unit> {
        public o() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Integer num) {
            go.a aVar = new go.a();
            androidx.fragment.app.h0 w10 = t0.this.w();
            Intrinsics.checkNotNullExpressionValue(w10, "getParentFragmentManager(...)");
            aVar.z0(w10, null);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class o0 extends ms.j implements Function1<an.o1, Unit> {
        public o0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            t0 t0Var = t0.this;
            fn.a.S(t0Var.w0(), t0Var.C0().a(), t0Var.y(R.string.text_about_alterations), null, null, null, 120);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class o1 extends ms.j implements Function1<String, Unit> {
        public o1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String str2 = str;
            Intrinsics.c(str2);
            t0.z0(t0.this, str2, false);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class o2 extends ms.j implements Function1<an.o1, Unit> {
        public o2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            boolean z10;
            wl.i1 i1Var = t0.this.A0;
            if (i1Var != null) {
                String str = i1Var.D3;
                if (str != null) {
                    String str2 = i1Var.f34572k3;
                    if (str2 == null) {
                        vt.a.f33658a.g("priceGroupSequence must not be null", new Object[0]);
                    } else {
                        h2.p0 p0Var = new h2.p0(8, str, str2, i1Var);
                        tj.a aVar = i1Var.B3;
                        if (aVar != null && !aVar.f31711c) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            i1Var.C3 = p0Var;
                            vt.a.f33658a.a("storeInventoryPurchaseButton is pressed without linkage", new Object[0]);
                            i1Var.f34559i0.c(i1.a.STORE_INVENTORY_PURCHASE);
                        } else {
                            p0Var.run();
                        }
                    }
                    return Unit.f21786a;
                }
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class p extends ms.j implements Function1<RegistrationItem, Unit> {
        public p() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(RegistrationItem registrationItem) {
            RegistrationItem registrationItem2 = registrationItem;
            int i10 = go.d.D0;
            Intrinsics.c(registrationItem2);
            go.d a10 = d.a.a(registrationItem2);
            androidx.fragment.app.h0 w10 = t0.this.w();
            Intrinsics.checkNotNullExpressionValue(w10, "getParentFragmentManager(...)");
            a10.z0(w10, null);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class p0 extends ms.j implements Function1<String, Unit> {
        public p0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String str2 = str;
            t0 t0Var = t0.this;
            fn.a w02 = t0Var.w0();
            Intrinsics.c(str2);
            fn.a.S(w02, str2, t0Var.y(R.string.text_multibuy_item), null, null, null, 124);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class p1 extends ms.j implements Function1<List<? extends xl.k>, Unit> {
        public p1() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends xl.k> list) {
            List<? extends xl.k> items = list;
            fo.k1 k1Var = t0.this.I0;
            if (k1Var != null) {
                Intrinsics.c(items);
                Intrinsics.checkNotNullParameter(items, "styleBookList");
                k1.a<fo.g> aVar = k1Var.f14138x;
                if (aVar != null) {
                    boolean z10 = true;
                    aVar.G(!items.isEmpty());
                    k1.a<fo.g> aVar2 = k1Var.f14138x;
                    if (aVar2 != null) {
                        if (!aVar2.F()) {
                            k1.a<k3> aVar3 = k1Var.f14139y;
                            if (aVar3 != null) {
                                if (!aVar3.F()) {
                                    z10 = false;
                                }
                            } else {
                                Intrinsics.k("stylingHintSection");
                                throw null;
                            }
                        }
                        k1Var.B.G(z10);
                        k1.a<fo.g> aVar4 = k1Var.f14138x;
                        if (aVar4 != null) {
                            fo.g gVar = aVar4.f14141j;
                            gVar.getClass();
                            Intrinsics.checkNotNullParameter(items, "items");
                            gVar.f14077f = items;
                            lc lcVar = gVar.f14076e;
                            if (lcVar != null) {
                                lcVar.H();
                            }
                            return Unit.f21786a;
                        }
                        Intrinsics.k("stylingBookSection");
                        throw null;
                    }
                    Intrinsics.k("stylingBookSection");
                    throw null;
                }
                Intrinsics.k("stylingBookSection");
                throw null;
            }
            Intrinsics.k("helper");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class p2 extends ms.j implements Function1<View, Unit> {
        public p2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(View view) {
            View view2 = view;
            int i10 = t0.f14230b1;
            t0 t0Var = t0.this;
            if (!t0Var.H0().f1036f) {
                wl.i1 i1Var = t0Var.A0;
                if (i1Var != null) {
                    if (i1Var.B.U3()) {
                        t0Var.X0 = view2;
                        RadiusLayout radiusLayout = t0Var.H0().f1033c.f6831d;
                        Intrinsics.checkNotNullExpressionValue(radiusLayout, "binding.balloonCard");
                        ((TextView) radiusLayout.findViewById(R.id.tool_tip_message)).setText(t0Var.y(R.string.text_app_floor_map_description));
                        try {
                            h.a aVar = yr.h.f37737b;
                            aj.h H0 = t0Var.H0();
                            Intrinsics.c(view2);
                            aj.h.u(H0, view2);
                            Unit unit = Unit.f21786a;
                        } catch (Throwable th2) {
                            h.a aVar2 = yr.h.f37737b;
                            yr.i.a(th2);
                        }
                    }
                } else {
                    Intrinsics.k("productViewModel");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class q extends ms.j implements Function1<String, Unit> {
        public q() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            go.b bVar = new go.b();
            androidx.fragment.app.h0 w10 = t0.this.w();
            Intrinsics.checkNotNullExpressionValue(w10, "getParentFragmentManager(...)");
            bVar.z0(w10, null);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class q0 extends ms.j implements Function1<List<? extends xl.e0>, Unit> {
        public q0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends xl.e0> list) {
            RecyclerView.f fVar;
            gp.e eVar;
            int i10;
            String str;
            boolean z10;
            boolean z11;
            RecyclerView recyclerView;
            List<? extends xl.e0> items = list;
            fo.k1 k1Var = t0.this.I0;
            if (k1Var != null) {
                Intrinsics.c(items);
                Intrinsics.checkNotNullParameter(items, "items");
                fo.d0 d0Var = k1Var.f14119c;
                if (d0Var != null) {
                    Intrinsics.checkNotNullParameter(items, "items");
                    la laVar = d0Var.f14053f;
                    if (laVar != null && (recyclerView = laVar.C) != null) {
                        fVar = recyclerView.getAdapter();
                    } else {
                        fVar = null;
                    }
                    if (fVar instanceof gp.e) {
                        eVar = (gp.e) fVar;
                    } else {
                        eVar = null;
                    }
                    if (eVar != null) {
                        List<? extends xl.e0> list2 = items;
                        ArrayList arrayList = new ArrayList(zr.q.i(list2));
                        i10 = -1;
                        int i11 = 0;
                        for (Object obj : list2) {
                            int i12 = i11 + 1;
                            if (i11 >= 0) {
                                xl.e0 e0Var = (xl.e0) obj;
                                wl.i1 i1Var = d0Var.f14051d;
                                xl.e0 e0Var2 = i1Var.f34565j1.f15070b;
                                if (e0Var2 != null) {
                                    str = e0Var2.f35858b;
                                } else {
                                    str = null;
                                }
                                if (kotlin.text.n.h(str, e0Var.f35858b)) {
                                    i10 = i11;
                                }
                                if (i11 == 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (i11 == items.size() - 1) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                arrayList.add(new fo.e(i1Var, e0Var, z10, z11));
                                i11 = i12;
                            } else {
                                zr.p.h();
                                throw null;
                            }
                        }
                        eVar.L(arrayList);
                    } else {
                        i10 = -1;
                    }
                    if (i10 >= -1 && !d0Var.f14054g) {
                        d0Var.h.B0(i10);
                    }
                    return Unit.f21786a;
                }
                Intrinsics.k("colorsItem");
                throw null;
            }
            Intrinsics.k("helper");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class q1 extends ms.j implements Function1<List<? extends xl.r1>, Unit> {
        public q1() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x00cd  */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Unit invoke(List<? extends xl.r1> list) {
            boolean z10;
            boolean z11;
            k1.a<k3> aVar;
            Object obj;
            RecyclerView recyclerView;
            List<? extends xl.r1> items = list;
            fo.k1 k1Var = t0.this.I0;
            gp.e eVar = null;
            if (k1Var != null) {
                Intrinsics.c(items);
                Intrinsics.checkNotNullParameter(items, "styleHintList");
                k1.a<k3> aVar2 = k1Var.f14139y;
                if (aVar2 != null) {
                    boolean z12 = false;
                    if (!aVar2.F() && !(!items.isEmpty())) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    aVar2.G(z10);
                    k1.a<fo.g> aVar3 = k1Var.f14138x;
                    if (aVar3 != null) {
                        if (!aVar3.F()) {
                            k1.a<k3> aVar4 = k1Var.f14139y;
                            if (aVar4 != null) {
                                if (!aVar4.F()) {
                                    z11 = false;
                                    k1Var.B.G(z11);
                                    aVar = k1Var.f14139y;
                                    if (aVar == null) {
                                        k3 k3Var = aVar.f14141j;
                                        k3Var.getClass();
                                        Intrinsics.checkNotNullParameter(items, "items");
                                        k3Var.f14148g = items;
                                        nc ncVar = k3Var.f14147f;
                                        if (ncVar != null && (recyclerView = ncVar.D) != null) {
                                            obj = recyclerView.getAdapter();
                                        } else {
                                            obj = null;
                                        }
                                        if (obj instanceof gp.e) {
                                            eVar = (gp.e) obj;
                                        }
                                        if (eVar != null) {
                                            eVar.F();
                                            List<xl.r1> list2 = k3Var.f14148g;
                                            if (list2 != null) {
                                                List<xl.r1> list3 = list2;
                                                ArrayList arrayList = new ArrayList(zr.q.i(list3));
                                                Iterator<T> it = list3.iterator();
                                                while (it.hasNext()) {
                                                    eVar.D(new m3((xl.r1) it.next(), k3Var.f14145d));
                                                    arrayList.add(Unit.f21786a);
                                                }
                                            }
                                        }
                                        nc ncVar2 = k3Var.f14147f;
                                        if (ncVar2 != null) {
                                            if (items.size() > 2) {
                                                z12 = true;
                                            }
                                            ncVar2.n0(Boolean.valueOf(z12));
                                        }
                                        k3Var.y();
                                        nc ncVar3 = k3Var.f14147f;
                                        if (ncVar3 != null) {
                                            ncVar3.H();
                                        }
                                        return Unit.f21786a;
                                    }
                                    Intrinsics.k("stylingHintSection");
                                    throw null;
                                }
                            } else {
                                Intrinsics.k("stylingHintSection");
                                throw null;
                            }
                        }
                        z11 = true;
                        k1Var.B.G(z11);
                        aVar = k1Var.f14139y;
                        if (aVar == null) {
                        }
                    } else {
                        Intrinsics.k("stylingBookSection");
                        throw null;
                    }
                } else {
                    Intrinsics.k("stylingHintSection");
                    throw null;
                }
            } else {
                Intrinsics.k("helper");
                throw null;
            }
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class q2 extends ms.j implements Function1<xl.m1, Unit> {
        public q2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(xl.m1 m1Var) {
            Long l10;
            String str;
            xl.m1 m1Var2 = m1Var;
            t0 t0Var = t0.this;
            fn.a w02 = t0Var.w0();
            String str2 = m1Var2.h;
            Long l11 = null;
            if (str2 != null) {
                l10 = Long.valueOf(Long.parseLong(str2));
            } else {
                l10 = null;
            }
            wl.i1 i1Var = t0Var.A0;
            if (i1Var != null) {
                String str3 = i1Var.R1.f15070b;
                xl.e0 e0Var = i1Var.f34565j1.f15070b;
                if (e0Var != null) {
                    str = e0Var.f35859c;
                } else {
                    str = null;
                }
                w02.K(l10, str3, str);
                hj.j u02 = t0Var.u0();
                String str4 = m1Var2.h;
                if (str4 != null) {
                    l11 = Long.valueOf(Long.parseLong(str4));
                }
                hj.j.t(u02, "floor_map", "click_floor_map", "product_detail", null, null, null, l11, null, null, null, null, null, null, null, null, null, null, null, null, 1048504);
                return Unit.f21786a;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class r extends ms.j implements Function1<xl.y, Unit> {
        public r() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(xl.y yVar) {
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            String str6;
            String str7;
            String str8;
            String str9;
            String str10;
            xl.y yVar2 = yVar;
            t0 t0Var = t0.this;
            hj.a s02 = t0Var.s0();
            if (lj.o.e(t0Var)) {
                str = "Click_SearchOtherStore_on";
            } else {
                str = "Click_SearchOtherStore_off";
            }
            hj.a.b(s02, "FindInStore", str, null, 0L, null, null, null, null, null, null, null, null, null, null, 131068);
            fn.a w02 = t0Var.w0();
            Intrinsics.c(yVar2);
            wl.i1 i1Var = t0Var.A0;
            if (i1Var != null) {
                double d5 = i1Var.C1.f15071b;
                xl.e0 e0Var = i1Var.f34565j1.f15070b;
                if (e0Var != null) {
                    str2 = e0Var.f35857a;
                } else {
                    str2 = null;
                }
                xl.x0 x0Var = i1Var.f34570k1.f15070b;
                if (x0Var != null) {
                    str3 = x0Var.f36167b;
                } else {
                    str3 = null;
                }
                xl.t0 t0Var2 = i1Var.f34575l1.f15070b;
                if (t0Var2 != null) {
                    str4 = t0Var2.f36116a;
                } else {
                    str4 = null;
                }
                if (e0Var != null) {
                    str5 = e0Var.f35858b;
                } else {
                    str5 = null;
                }
                if (x0Var != null) {
                    str6 = x0Var.f36168c;
                } else {
                    str6 = null;
                }
                if (t0Var2 != null) {
                    str7 = t0Var2.f36117b;
                } else {
                    str7 = null;
                }
                if (e0Var != null) {
                    str8 = e0Var.f35859c;
                } else {
                    str8 = null;
                }
                if (x0Var != null) {
                    str9 = x0Var.f36169d;
                } else {
                    str9 = null;
                }
                if (t0Var2 != null) {
                    str10 = t0Var2.f36118c;
                } else {
                    str10 = null;
                }
                ArrayList X0 = i1Var.X0();
                wl.i1 i1Var2 = t0Var.A0;
                if (i1Var2 != null) {
                    w02.A(yVar2, new xl.g1(d5, str2, str3, str4, str5, str6, str7, str8, str9, str10, X0, i1Var2.J1.f15070b, i1Var2.E3, i1Var2.D3, t0Var.E0()));
                    return Unit.f21786a;
                }
                Intrinsics.k("productViewModel");
                throw null;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class r0 extends ms.j implements Function1<List<? extends xl.x0>, Unit> {
        public r0() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends xl.x0> list) {
            boolean z10;
            List<? extends xl.x0> items = list;
            fo.k1 k1Var = t0.this.I0;
            if (k1Var != null) {
                Intrinsics.c(items);
                Intrinsics.checkNotNullParameter(items, "items");
                k1.a<fo.n2> aVar = k1Var.E;
                if (aVar != null) {
                    aVar.f14141j.y(items);
                    List<? extends xl.x0> list2 = items;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            z10 = true;
                            if (!((xl.x0) it.next()).f36170e) {
                                break;
                            }
                        }
                    }
                    z10 = false;
                    if (z10) {
                        k1.a<fo.n2> aVar2 = k1Var.E;
                        if (aVar2 != null) {
                            aVar2.H();
                        } else {
                            Intrinsics.k("sizeSection");
                            throw null;
                        }
                    }
                    return Unit.f21786a;
                }
                Intrinsics.k("sizeSection");
                throw null;
            }
            Intrinsics.k("helper");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class r1 extends ms.j implements Function1<Pair<? extends xl.d1, ? extends xl.d1>, Unit> {
        public r1() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends xl.d1, ? extends xl.d1> pair) {
            Pair<? extends xl.d1, ? extends xl.d1> pair2 = pair;
            fo.k1 k1Var = t0.this.I0;
            if (k1Var != null) {
                xl.d1 items = (xl.d1) pair2.f21784a;
                xl.d1 items2 = (xl.d1) pair2.f21785b;
                Intrinsics.checkNotNullParameter(items, "stylingBookList");
                Intrinsics.checkNotNullParameter(items2, "stylingHintList");
                boolean z10 = true;
                boolean z11 = !items.f35852c.isEmpty();
                boolean z12 = !items2.f35852c.isEmpty();
                k1.a<fo.s2> aVar = k1Var.f14140z;
                if (aVar != null) {
                    aVar.G(z11);
                    k1.a<fo.s2> aVar2 = k1Var.A;
                    if (aVar2 != null) {
                        aVar2.G(z12);
                        wl.i1 i1Var = k1Var.O;
                        if (i1Var != null) {
                            i1Var.P4.s(z12);
                            if (!z11 && !z12) {
                                z10 = false;
                            }
                            k1Var.B.G(z10);
                            k1.a<fo.s2> aVar3 = k1Var.f14140z;
                            if (aVar3 != null) {
                                fo.s2 s2Var = aVar3.f14141j;
                                s2Var.getClass();
                                Intrinsics.checkNotNullParameter(items, "items");
                                s2Var.f14227g = items;
                                pc pcVar = s2Var.f14226f;
                                if (pcVar != null) {
                                    pcVar.n0(items);
                                }
                                pc pcVar2 = s2Var.f14226f;
                                if (pcVar2 != null) {
                                    pcVar2.H();
                                }
                                k1.a<fo.s2> aVar4 = k1Var.A;
                                if (aVar4 != null) {
                                    fo.s2 s2Var2 = aVar4.f14141j;
                                    s2Var2.getClass();
                                    Intrinsics.checkNotNullParameter(items2, "items");
                                    s2Var2.f14227g = items2;
                                    pc pcVar3 = s2Var2.f14226f;
                                    if (pcVar3 != null) {
                                        pcVar3.n0(items2);
                                    }
                                    pc pcVar4 = s2Var2.f14226f;
                                    if (pcVar4 != null) {
                                        pcVar4.H();
                                    }
                                    return Unit.f21786a;
                                }
                                Intrinsics.k("stylingHintSections");
                                throw null;
                            }
                            Intrinsics.k("stylingBookSections");
                            throw null;
                        }
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                    Intrinsics.k("stylingHintSections");
                    throw null;
                }
                Intrinsics.k("stylingBookSections");
                throw null;
            }
            Intrinsics.k("helper");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class r2<T> implements yq.e {
        public r2() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Boolean bool = (Boolean) obj;
            Intrinsics.c(bool);
            if (bool.booleanValue()) {
                t0.this.u0().c();
            }
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class s extends ms.j implements Function1<an.o1, Unit> {
        public s() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            String str6;
            String str7;
            String str8;
            String str9;
            String str10;
            t0 t0Var = t0.this;
            wl.i1 i1Var = t0Var.A0;
            if (i1Var != null) {
                xl.y yVar = i1Var.f34605r3;
                if (yVar != null) {
                    t0Var.Y0 = true;
                    t0Var.H0().j();
                    fn.a w02 = t0Var.w0();
                    wl.i1 i1Var2 = t0Var.A0;
                    if (i1Var2 != null) {
                        double d5 = i1Var2.C1.f15071b;
                        xl.e0 e0Var = i1Var2.f34565j1.f15070b;
                        if (e0Var != null) {
                            str = e0Var.f35857a;
                        } else {
                            str = null;
                        }
                        xl.x0 x0Var = i1Var2.f34570k1.f15070b;
                        if (x0Var != null) {
                            str2 = x0Var.f36167b;
                        } else {
                            str2 = null;
                        }
                        xl.t0 t0Var2 = i1Var2.f34575l1.f15070b;
                        if (t0Var2 != null) {
                            str3 = t0Var2.f36116a;
                        } else {
                            str3 = null;
                        }
                        if (e0Var != null) {
                            str4 = e0Var.f35858b;
                        } else {
                            str4 = null;
                        }
                        if (x0Var != null) {
                            str5 = x0Var.f36168c;
                        } else {
                            str5 = null;
                        }
                        if (t0Var2 != null) {
                            str6 = "productViewModel";
                            str7 = t0Var2.f36117b;
                        } else {
                            str6 = "productViewModel";
                            str7 = null;
                        }
                        if (e0Var != null) {
                            str8 = e0Var.f35859c;
                        } else {
                            str8 = null;
                        }
                        if (x0Var != null) {
                            str9 = x0Var.f36169d;
                        } else {
                            str9 = null;
                        }
                        if (t0Var2 != null) {
                            str10 = t0Var2.f36118c;
                        } else {
                            str10 = null;
                        }
                        ArrayList X0 = i1Var2.X0();
                        wl.i1 i1Var3 = t0Var.A0;
                        if (i1Var3 != null) {
                            xl.g1 g1Var = new xl.g1(d5, str, str2, str3, str4, str5, str7, str8, str9, str10, X0, i1Var3.J1.f15070b, i1Var3.E3, i1Var3.D3, t0Var.E0());
                            y8.c storeSelectionScenario = y8.c.O2O;
                            Intrinsics.checkNotNullParameter(storeSelectionScenario, "storeSelectionScenario");
                            int i10 = StoreActivity.f11091d;
                            Activity activity = w02.f14016a;
                            activity.startActivity(StoreActivity.a.a(activity, yVar, g1Var, storeSelectionScenario));
                        } else {
                            Intrinsics.k(str6);
                            throw null;
                        }
                    } else {
                        Intrinsics.k("productViewModel");
                        throw null;
                    }
                }
                return Unit.f21786a;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class s0 extends ms.j implements Function1<List<? extends xl.t0>, Unit> {
        public s0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends xl.t0> list) {
            String str;
            xl.j jVar;
            boolean z10;
            boolean z11;
            RecyclerView.f fVar;
            gp.e eVar;
            RecyclerView recyclerView;
            RecyclerView.n nVar;
            RecyclerView recyclerView2;
            RecyclerView recyclerView3;
            xl.i iVar;
            boolean z12;
            boolean z13;
            boolean z14;
            boolean z15;
            Boolean bool;
            Boolean bool2;
            Map<String, xl.i> map;
            RecyclerView recyclerView4;
            Map<String, xl.j> map2;
            String str2;
            List<? extends xl.t0> items = list;
            fo.k1 k1Var = t0.this.I0;
            Context context = null;
            if (k1Var != null) {
                Intrinsics.c(items);
                Intrinsics.checkNotNullParameter(items, "items");
                fo.h2 h2Var = k1Var.f14120d;
                if (h2Var != null) {
                    Intrinsics.checkNotNullParameter(items, "items");
                    List<? extends xl.t0> list2 = items;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list2) {
                        if (true ^ ((xl.t0) obj).f36119d) {
                            arrayList.add(obj);
                        }
                    }
                    nb nbVar = h2Var.f14093e;
                    if (nbVar != null) {
                        nbVar.o0(Boolean.valueOf(!arrayList.isEmpty()));
                    }
                    wl.i1 i1Var = h2Var.f14092d;
                    LinkedHashMap linkedHashMap = i1Var.C4;
                    xl.e0 e0Var = i1Var.f34565j1.f15070b;
                    if (e0Var != null) {
                        str = e0Var.f35858b;
                    } else {
                        str = null;
                    }
                    xl.h hVar = (xl.h) linkedHashMap.get(str);
                    if (hVar != null && (map2 = hVar.f35905c) != null) {
                        xl.x0 x0Var = i1Var.f34570k1.f15070b;
                        if (x0Var != null) {
                            str2 = x0Var.f36168c;
                        } else {
                            str2 = null;
                        }
                        jVar = map2.get(str2);
                    } else {
                        jVar = null;
                    }
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            String str3 = ((xl.t0) it.next()).f36116a;
                            if (str3 == null) {
                                str3 = "";
                            }
                            if (str3.length() > 3) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                                z11 = true;
                                break;
                            }
                        }
                    }
                    z11 = false;
                    nb nbVar2 = h2Var.f14093e;
                    if (nbVar2 != null && (recyclerView4 = nbVar2.G) != null) {
                        fVar = recyclerView4.getAdapter();
                    } else {
                        fVar = null;
                    }
                    if (fVar instanceof gp.e) {
                        eVar = (gp.e) fVar;
                    } else {
                        eVar = null;
                    }
                    if (eVar != null) {
                        ArrayList arrayList2 = new ArrayList(zr.q.i(list2));
                        for (xl.t0 t0Var : list2) {
                            if (jVar != null && (map = jVar.f35929c) != null) {
                                iVar = map.get(t0Var.f36117b);
                            } else {
                                iVar = null;
                            }
                            if (iVar != null) {
                                z12 = iVar.f35910b;
                            } else {
                                z12 = false;
                            }
                            if (hVar != null && (bool2 = hVar.f35904b) != null) {
                                z13 = bool2.booleanValue();
                            } else {
                                z13 = false;
                            }
                            if (jVar != null && (bool = jVar.f35928b) != null) {
                                z14 = bool.booleanValue();
                            } else {
                                z14 = false;
                            }
                            if (!z13 && !z14 && !z12) {
                                z15 = false;
                            } else {
                                z15 = true;
                            }
                            arrayList2.add(new fo.s(t0Var, z11, i1Var, Boolean.valueOf(z15)));
                        }
                        eVar.L(arrayList2);
                    }
                    nb nbVar3 = h2Var.f14093e;
                    if (nbVar3 != null) {
                        recyclerView = nbVar3.G;
                    } else {
                        recyclerView = null;
                    }
                    if (recyclerView != null) {
                        if (z11) {
                            if (nbVar3 != null && (recyclerView3 = nbVar3.G) != null) {
                                recyclerView3.getContext();
                            }
                            nVar = new GridLayoutManager(3);
                        } else {
                            nb nbVar4 = h2Var.f14093e;
                            if (nbVar4 != null && (recyclerView2 = nbVar4.G) != null) {
                                context = recyclerView2.getContext();
                            }
                            FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(context);
                            flexboxLayoutManager.f1(0);
                            nVar = flexboxLayoutManager;
                        }
                        recyclerView.setLayoutManager(nVar);
                    }
                    return Unit.f21786a;
                }
                Intrinsics.k("pldsItem");
                throw null;
            }
            Intrinsics.k("helper");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class s1 extends ms.j implements Function1<Pair<? extends xl.c1, ? extends xl.e1>, Unit> {
        public s1() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends xl.c1, ? extends xl.e1> pair) {
            Pair<? extends xl.c1, ? extends xl.e1> pair2 = pair;
            xl.c1 c1Var = (xl.c1) pair2.f21784a;
            xl.e1 e1Var = (xl.e1) pair2.f21785b;
            t0 t0Var = t0.this;
            t0Var.w0().P(c1Var.b(), e1Var, t0Var.D0());
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class s2 extends ms.j implements Function1<String, Unit> {
        public s2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            t0.this.w0().M();
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class t extends ms.j implements Function1<Pair<? extends xl.p, ? extends Boolean>, Unit> {
        public t() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends xl.p, ? extends Boolean> pair) {
            String str;
            Pair<? extends xl.p, ? extends Boolean> pair2 = pair;
            xl.p pVar = (xl.p) pair2.f21784a;
            boolean booleanValue = ((Boolean) pair2.f21785b).booleanValue();
            t0 t0Var = t0.this;
            wl.i1 i1Var = t0Var.A0;
            String str2 = null;
            if (i1Var != null) {
                if (i1Var.f34602q4) {
                    hj.j u02 = t0Var.u0();
                    wl.i1 i1Var2 = t0Var.A0;
                    if (i1Var2 != null) {
                        xl.y yVar = i1Var2.f34605r3;
                        if (yVar != null) {
                            str2 = yVar.f36182k;
                        }
                        hj.j.t(u02, "setup", String.valueOf(str2), pVar.f36022e, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                    } else {
                        Intrinsics.k("productViewModel");
                        throw null;
                    }
                }
                hj.a.b(t0Var.s0(), "ProductRecommendation", "click_product", pVar.f36026j, 0L, pVar.f36028l, null, null, null, null, null, null, null, null, null, 131000);
                hj.j u03 = t0Var.u0();
                if (booleanValue) {
                    str = "frequently_bought_together";
                } else {
                    str = "similar_items";
                }
                hj.j.t(u03, str, "click_product", pVar.f36026j, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                fn.a w02 = t0Var.w0();
                String str3 = pVar.f36022e;
                Intrinsics.c(str3);
                fn.a.z(w02, str3, null, null, null, null, "ProductRecommendation", null, pVar.f36031o, null, null, false, t0Var.D0(), 7870);
                return Unit.f21786a;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* renamed from: fo.t0$t0, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0189t0 extends ms.j implements Function1<xl.v0, Unit> {
        public C0189t0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(xl.v0 v0Var) {
            xl.v0 productRecommendationBusinessModel = v0Var;
            fo.k1 k1Var = t0.this.I0;
            if (k1Var != null) {
                Intrinsics.c(productRecommendationBusinessModel);
                Intrinsics.checkNotNullParameter(productRecommendationBusinessModel, "productRecommendationBusinessModel");
                fo.j2 j2Var = k1Var.C;
                if (j2Var != null) {
                    j2Var.y(productRecommendationBusinessModel);
                    return Unit.f21786a;
                }
                Intrinsics.k("recommendationItem");
                throw null;
            }
            Intrinsics.k("helper");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class t1 extends ms.j implements Function1<i1.b, Unit> {
        public t1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(i1.b bVar) {
            i1.b styling = bVar;
            t0 t0Var = t0.this;
            t0Var.w0();
            Intrinsics.c(styling);
            wi.a D0 = t0Var.D0();
            Intrinsics.checkNotNullParameter(styling, "styling");
            if (D0 != null) {
                int i10 = bp.m.f6924v0;
                String productId = styling.f34651a;
                Intrinsics.checkNotNullParameter(productId, "productId");
                xl.e1 type = styling.f34654d;
                Intrinsics.checkNotNullParameter(type, "type");
                bp.m mVar = new bp.m();
                mVar.k0(r0.d.a(new Pair("productId", productId), new Pair("l1Id", styling.f34652b), new Pair("l2Id", styling.f34653c), new Pair("stylingType", type)));
                D0.n(mVar, D0.f34271d);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class t2 extends ms.j implements Function1<String, Unit> {
        public t2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String it = str;
            Intrinsics.checkNotNullParameter(it, "it");
            int i10 = t0.f14230b1;
            t0.this.J0(it);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class u extends ms.j implements Function1<xl.m0, Unit> {
        public u() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(xl.m0 m0Var) {
            xl.m0 m0Var2 = m0Var;
            Intrinsics.c(m0Var2);
            t0 t0Var = t0.this;
            wl.i1 i1Var = t0Var.A0;
            String str = null;
            if (i1Var != null) {
                if (i1Var.f34602q4) {
                    hj.j u02 = t0Var.u0();
                    wl.i1 i1Var2 = t0Var.A0;
                    if (i1Var2 != null) {
                        xl.y yVar = i1Var2.f34605r3;
                        if (yVar != null) {
                            str = yVar.f36182k;
                        }
                        hj.j.t(u02, "setup", String.valueOf(str), m0Var2.f35986f, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                    } else {
                        Intrinsics.k("productViewModel");
                        throw null;
                    }
                }
                hj.j.t(t0Var.u0(), "next_model_items", "click_product", m0Var2.f35987g, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                fn.a.z(t0Var.w0(), m0Var2.f35986f, null, null, null, null, null, null, m0Var2.f35998s, null, null, false, t0Var.D0(), 7934);
                return Unit.f21786a;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class u0 extends ms.j implements Function1<xl.v0, Unit> {
        public u0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(xl.v0 v0Var) {
            xl.v0 productRecommendationBusinessModel = v0Var;
            fo.k1 k1Var = t0.this.I0;
            if (k1Var != null) {
                Intrinsics.c(productRecommendationBusinessModel);
                Intrinsics.checkNotNullParameter(productRecommendationBusinessModel, "productRecommendationBusinessModel");
                fo.j2 j2Var = k1Var.D;
                if (j2Var != null) {
                    j2Var.y(productRecommendationBusinessModel);
                    return Unit.f21786a;
                }
                Intrinsics.k("frequentlyBoughtItem");
                throw null;
            }
            Intrinsics.k("helper");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class u1 extends ms.j implements Function1<Pair<? extends String, ? extends String>, Unit> {
        public u1() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends String, ? extends String> pair) {
            Pair<? extends String, ? extends String> pair2 = pair;
            String productId = (String) pair2.f21784a;
            String str = (String) pair2.f21785b;
            fn.a w02 = t0.this.w0();
            Intrinsics.checkNotNullParameter(productId, "productId");
            wi.a a10 = w02.a();
            if (a10 != null) {
                int i10 = bp.b.f6869m0;
                Intrinsics.checkNotNullParameter(productId, "productId");
                bp.b bVar = new bp.b();
                bVar.k0(r0.d.a(new Pair("productId", productId), new Pair("l2Id", str)));
                a10.n(bVar, a10.f34271d);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class u2 extends ms.j implements Function1<String, Unit> {
        public u2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            androidx.fragment.app.h0 i10;
            t0 t0Var = t0.this;
            if (t0Var.G()) {
                t0Var.w0();
                wi.a D0 = t0Var.D0();
                if (D0 != null && (i10 = D0.i()) != null) {
                    ho.h.f16129y0.getClass();
                    ho.h hVar = ho.h.A0;
                    if (hVar == null) {
                        hVar = new ho.h();
                        ho.h.A0 = hVar;
                    }
                    l9.e.a(hVar, i10, "");
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class v extends ms.j implements Function1<Pair<? extends String, ? extends String>, Unit> {
        public v() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends String, ? extends String> pair) {
            Pair<? extends String, ? extends String> pair2 = pair;
            t0 t0Var = t0.this;
            wl.i1 i1Var = t0Var.A0;
            if (i1Var != null) {
                i1Var.f34641y4.d();
                int i10 = qn.a.D0;
                qn.a a10 = a.C0390a.a((String) pair2.f21784a, (String) pair2.f21785b);
                hr.h0 r10 = a10.C0.r(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                or.a.a(or.c.h(r10, null, null, new fo.y0(t0Var), 3), t0Var.L0);
                a10.z0(t0Var.t(), "");
                return Unit.f21786a;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class v0<T> implements yq.e {
        public v0() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            wl.i1 i1Var = t0.this.A0;
            if (i1Var != null) {
                i1Var.S1();
                i1Var.updateStatus();
            } else {
                Intrinsics.k("productViewModel");
                throw null;
            }
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class v1 extends ms.j implements Function1<Pair<? extends String, ? extends String>, Unit> {
        public v1() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends String, ? extends String> pair) {
            Pair<? extends String, ? extends String> pair2 = pair;
            String productId = (String) pair2.f21784a;
            String str = (String) pair2.f21785b;
            fn.a w02 = t0.this.w0();
            Intrinsics.checkNotNullParameter(productId, "productId");
            wi.a a10 = w02.a();
            if (a10 != null) {
                int i10 = bp.g.f6891o0;
                Intrinsics.checkNotNullParameter(productId, "productId");
                bp.g gVar = new bp.g();
                gVar.k0(r0.d.a(new Pair("productId", productId), new Pair("l2Id", str)));
                a10.n(gVar, a10.f34271d);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class v2 extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final v2 f14331a = new v2();

        public v2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            a.C0488a c0488a = vt.a.f33658a;
            it.printStackTrace();
            Unit unit = Unit.f21786a;
            c0488a.b("ProductFragment " + unit, new Object[0]);
            return unit;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class w extends ms.j implements Function1<Boolean, Unit> {
        public w() {
            super(1);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0071, code lost:
        
            if (r6 != null) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0083, code lost:
        
            r32 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00a4, code lost:
        
            if (r6 != null) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00b6, code lost:
        
            r34 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00be, code lost:
        
            if (r0 != null) goto L61;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00d0, code lost:
        
            r35 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00cb, code lost:
        
            r35 = r0.f31101i;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00c9, code lost:
        
            if (r0 != null) goto L61;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00b1, code lost:
        
            r34 = r6.f31099e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00af, code lost:
        
            if (r6 != null) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x007e, code lost:
        
            r32 = r6.f31098d;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x007c, code lost:
        
            if (r6 != null) goto L29;
         */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Unit invoke(Boolean bool) {
            String str;
            String str2;
            String str3;
            sk.u1 u1Var;
            Boolean bool2;
            String str4;
            sk.u1 u1Var2;
            Boolean bool3;
            sk.u1 u1Var3;
            Boolean bool4;
            Boolean bool5 = bool;
            Intrinsics.c(bool5);
            boolean booleanValue = bool5.booleanValue();
            int i10 = t0.f14230b1;
            t0 t0Var = t0.this;
            hj.j u02 = t0Var.u0();
            if (booleanValue) {
                str = "frequently_bought_together";
            } else {
                str = "similar_items";
            }
            hj.j.t(u02, str, "click_view_more", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048572);
            fn.a w02 = t0Var.w0();
            wl.i1 i1Var = t0Var.A0;
            if (i1Var != null) {
                if (Intrinsics.a(i1Var.f34567j3, "ProductRecommendation")) {
                    str2 = "product_r";
                } else {
                    str2 = "product";
                }
                String str5 = str2;
                if (booleanValue) {
                    str3 = "association_purchase";
                } else {
                    str3 = "association_view";
                }
                String str6 = str3;
                wl.i1 i1Var2 = t0Var.A0;
                if (i1Var2 != null) {
                    String g0 = i1Var2.g0();
                    wl.i1 i1Var3 = t0Var.A0;
                    if (booleanValue) {
                        if (i1Var3 != null) {
                            u1Var = i1Var3.K4;
                        } else {
                            Intrinsics.k("productViewModel");
                            throw null;
                        }
                    } else if (i1Var3 != null) {
                        u1Var = i1Var3.L4;
                    } else {
                        Intrinsics.k("productViewModel");
                        throw null;
                    }
                    if (booleanValue) {
                        str4 = "screen_pdp_frequently_bought_together_view_more";
                    } else {
                        str4 = "screen_pdp_people_also_viewed_view_more";
                    }
                    String str7 = str4;
                    if (i1Var3 != null) {
                        String w12 = i1Var3.w1();
                        wl.i1 i1Var4 = t0Var.A0;
                        if (i1Var4 != null) {
                            String T0 = i1Var4.T0(booleanValue);
                            wl.i1 i1Var5 = t0Var.A0;
                            if (booleanValue) {
                                if (i1Var5 != null) {
                                    u1Var2 = i1Var5.K4;
                                } else {
                                    Intrinsics.k("productViewModel");
                                    throw null;
                                }
                            } else if (i1Var5 != null) {
                                u1Var2 = i1Var5.L4;
                            } else {
                                Intrinsics.k("productViewModel");
                                throw null;
                            }
                            if (booleanValue) {
                                if (i1Var5 != null) {
                                    u1Var3 = i1Var5.K4;
                                } else {
                                    Intrinsics.k("productViewModel");
                                    throw null;
                                }
                            } else if (i1Var5 != null) {
                                u1Var3 = i1Var5.L4;
                            } else {
                                Intrinsics.k("productViewModel");
                                throw null;
                            }
                            fn.a.E(w02, "product", str5, str6, g0, w12, T0, true, bool2, str7, bool3, bool4, t0Var.D0(), 32);
                            return Unit.f21786a;
                        }
                        Intrinsics.k("productViewModel");
                        throw null;
                    }
                    Intrinsics.k("productViewModel");
                    throw null;
                }
                Intrinsics.k("productViewModel");
                throw null;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class w0<T> implements yq.e {
        public w0() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            an.o1 it = (an.o1) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            wl.i1 i1Var = t0.this.A0;
            if (i1Var != null) {
                i1Var.N();
            } else {
                Intrinsics.k("productViewModel");
                throw null;
            }
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class w1 extends ms.j implements Function1<String, Unit> {
        public w1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            t0 t0Var = t0.this;
            fn.a.S(t0Var.w0(), a0.f.n(new Object[]{str}, 1, t0Var.C0().o0(), "format(...)"), t0Var.y(R.string.text_review), null, null, t0Var.D0(), 56);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class w2 extends ms.j implements Function1<Integer, Unit> {
        public w2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Integer num) {
            List<xl.l0> list;
            Integer num2 = num;
            t0 t0Var = t0.this;
            wl.i1 i1Var = t0Var.A0;
            String str = null;
            if (i1Var != null) {
                xl.y yVar = i1Var.f34605r3;
                if (yVar != null && (list = yVar.f36179g) != null) {
                    Intrinsics.c(num2);
                    xl.l0 l0Var = (xl.l0) zr.z.w(num2.intValue(), list);
                    if (l0Var != null) {
                        str = l0Var.f35966a;
                    }
                }
                ko.e eVar = new ko.e();
                Bundle bundle = new Bundle(1);
                bundle.putString("imageUrl", str);
                eVar.k0(bundle);
                if (!eVar.D()) {
                    eVar.z0(t0Var.t(), "");
                }
                return Unit.f21786a;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class x extends ms.j implements Function1<xl.j1, Unit> {
        public x() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(xl.j1 j1Var) {
            xl.j1 j1Var2 = j1Var;
            Intrinsics.c(j1Var2);
            int i10 = t0.f14230b1;
            t0 t0Var = t0.this;
            hj.j.t(t0Var.u0(), "pdp_similar_products", "click_similar_products", t0Var.F0(), null, null, j1Var2.f35931a, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048536);
            String str = j1Var2.f35931a;
            if (str != null) {
                fn.a.z(t0Var.w0(), str, null, null, null, null, null, null, j1Var2.f35932b, null, null, false, t0Var.D0(), 7934);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class x0 extends ms.j implements Function1<hm.g, Unit> {
        public x0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(hm.g gVar) {
            hm.g reviewItem = gVar;
            int i10 = fo.k2.f14142x0;
            Intrinsics.c(reviewItem);
            Intrinsics.checkNotNullParameter(reviewItem, "reviewItem");
            fo.k2 k2Var = new fo.k2();
            Bundle bundle = new Bundle();
            bundle.putSerializable("reportReviewItem", reviewItem);
            k2Var.k0(bundle);
            androidx.fragment.app.h0 w10 = t0.this.w();
            Intrinsics.checkNotNullExpressionValue(w10, "getParentFragmentManager(...)");
            k2Var.z0(w10, null);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class x1 extends ms.j implements Function1<wm.f, Unit> {
        public x1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(wm.f fVar) {
            wm.f fVar2 = fVar;
            t0 t0Var = t0.this;
            fn.a w02 = t0Var.w0();
            String F0 = t0Var.F0();
            Intrinsics.c(fVar2);
            String simpleName = t0.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            w02.O(F0, fVar2, simpleName);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class x2 extends ms.j implements Function1<xl.d, Unit> {
        public x2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(xl.d dVar) {
            int i10 = lo.b.I0;
            List<xl.e> list = dVar.f35843c;
            lo.b bVar = new lo.b();
            bVar.G0 = null;
            bVar.H0 = list;
            if (!bVar.D()) {
                bVar.z0(t0.this.t(), "plpBottomSheet");
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class y extends ms.j implements Function1<List<? extends xl.j1>, Unit> {
        public y() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends xl.j1> list) {
            SimilarProductsTableView similarProductsTableView;
            List<? extends xl.j1> productTableCellItems = list;
            fo.k1 k1Var = t0.this.I0;
            if (k1Var != null) {
                Intrinsics.c(productTableCellItems);
                Intrinsics.checkNotNullParameter(productTableCellItems, "items");
                boolean z10 = true;
                boolean z11 = !productTableCellItems.isEmpty();
                gp.l lVar = k1Var.f14130o;
                if (z11) {
                    xl.j1 j1Var = (xl.j1) zr.z.t(productTableCellItems);
                    if (!(!Intrinsics.a(j1Var.f35936f.f35953c, "-")) && !(!Intrinsics.a(j1Var.f35937g.f35953c, "-")) && !(!Intrinsics.a(j1Var.h.f35953c, "-"))) {
                        z10 = false;
                    }
                    if (z10) {
                        fo.m2 m2Var = k1Var.f14136v;
                        if (m2Var != null) {
                            Intrinsics.checkNotNullParameter(productTableCellItems, "productTableCellItems");
                            vb vbVar = m2Var.f14160e;
                            if (vbVar != null) {
                                similarProductsTableView = vbVar.E;
                            } else {
                                similarProductsTableView = 0;
                            }
                            if (similarProductsTableView != 0) {
                                similarProductsTableView.setProducts(productTableCellItems);
                            }
                            fo.m2 m2Var2 = k1Var.f14136v;
                            if (m2Var2 != null) {
                                if (lVar.g(m2Var2) == -1) {
                                    fo.m2 m2Var3 = k1Var.f14136v;
                                    if (m2Var3 != null) {
                                        lVar.q(m2Var3);
                                    } else {
                                        Intrinsics.k("similarProductsItem");
                                        throw null;
                                    }
                                }
                                return Unit.f21786a;
                            }
                            Intrinsics.k("similarProductsItem");
                            throw null;
                        }
                        Intrinsics.k("similarProductsItem");
                        throw null;
                    }
                }
                fo.m2 m2Var4 = k1Var.f14136v;
                if (m2Var4 != null) {
                    if (lVar.g(m2Var4) != -1) {
                        fo.m2 m2Var5 = k1Var.f14136v;
                        if (m2Var5 != null) {
                            lVar.y(m2Var5);
                        } else {
                            Intrinsics.k("similarProductsItem");
                            throw null;
                        }
                    }
                    return Unit.f21786a;
                }
                Intrinsics.k("similarProductsItem");
                throw null;
            }
            Intrinsics.k("helper");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class y0 extends ms.j implements Function1<Pair<? extends String, ? extends String>, Unit> {
        public y0() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends String, ? extends String> pair) {
            boolean z10;
            sl.a aVar;
            Pair<? extends String, ? extends String> pair2 = pair;
            String str = (String) pair2.f21784a;
            String str2 = (String) pair2.f21785b;
            t0 t0Var = t0.this;
            if (!lj.o.e(t0Var)) {
                wl.i1 i1Var = t0Var.A0;
                if (i1Var != null) {
                    if (i1Var.H2.f15070b != gk.l.RECOMMEND) {
                        hj.a.b(t0Var.s0(), "FindInStore", "Click_NearestShop", null, 0L, null, null, null, null, null, null, null, null, null, null, 131068);
                        fn.a w02 = t0Var.w0();
                        if (t0Var.p0("android.permission.ACCESS_COARSE_LOCATION")) {
                            aVar = sl.a.LOCATION_STORE_DETAIL;
                        } else {
                            aVar = sl.a.LOCATION_DENIED;
                        }
                        w02.t(aVar, new fo.z0(t0Var));
                        return Unit.f21786a;
                    }
                } else {
                    Intrinsics.k("productViewModel");
                    throw null;
                }
            }
            if (str2.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                hj.a.b(t0Var.s0(), "FindInStore", "Click_CurrentStore", str, 0L, null, null, null, str2, null, null, null, null, null, null, 130552);
                fn.a.J(t0Var.w0(), str2);
            } else {
                hj.a.b(t0Var.s0(), "FindInStore", "Click_NearestShop", null, 0L, null, null, null, null, null, null, null, null, null, null, 131068);
                wl.i1 i1Var2 = t0Var.A0;
                if (i1Var2 != null) {
                    i1Var2.R2.s(true);
                    wl.i1 i1Var3 = t0Var.A0;
                    if (i1Var3 != null) {
                        i1Var3.O();
                    } else {
                        Intrinsics.k("productViewModel");
                        throw null;
                    }
                } else {
                    Intrinsics.k("productViewModel");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class y1 extends ms.j implements Function1<yr.l<? extends String, ? extends String, ? extends Integer>, Unit> {
        public y1() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(yr.l<? extends String, ? extends String, ? extends Integer> lVar) {
            yr.l<? extends String, ? extends String, ? extends Integer> lVar2 = lVar;
            String str = (String) lVar2.f37747a;
            String str2 = (String) lVar2.f37748b;
            Integer num = (Integer) lVar2.f37749c;
            t0 t0Var = t0.this;
            if (t0Var.G()) {
                int hashCode = str.hashCode();
                long j10 = 0;
                if (hashCode != 102225) {
                    if (hashCode != 48636469) {
                        if (hashCode == 989204668 && str.equals("recommend")) {
                            hj.a s02 = t0Var.s0();
                            if (num != null) {
                                j10 = num.intValue();
                            }
                            hj.a.b(s02, "Products", "Display_StoreInventory", "Recommend", j10, str2, null, null, null, null, null, null, null, null, null, 130992);
                            hj.j.t(t0Var.u0(), "store_inventory", "display_store_inventory", "recommend", null, null, null, null, str2, num, null, null, null, null, null, null, null, null, null, null, 1047800);
                        }
                    } else if (str.equals("unsupported")) {
                        hj.a.b(t0Var.s0(), "Products", "Display_StoreInventory", "Unsupported", 0L, str2, null, null, null, null, null, null, null, null, null, 130992);
                        hj.j.t(t0Var.u0(), "store_inventory", "display_store_inventory", "unsupported", null, null, null, null, str2, num, null, null, null, null, null, null, null, null, null, null, 1047800);
                    }
                } else if (str.equals("geo")) {
                    hj.a s03 = t0Var.s0();
                    if (num != null) {
                        j10 = num.intValue();
                    }
                    hj.a.b(s03, "Products", "Display_StoreInventory", "Geo", j10, str2, null, null, null, null, null, null, null, null, null, 130992);
                    hj.j.t(t0Var.u0(), "store_inventory", "display_store_inventory", "geo", null, null, null, null, str2, num, null, null, null, null, null, null, null, null, null, null, 1047800);
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class y2 extends ms.j implements Function1<Integer, Unit> {
        public y2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Integer num) {
            Integer num2 = num;
            t0 t0Var = t0.this;
            t0Var.w0();
            Intrinsics.c(num2);
            int intValue = num2.intValue();
            mn mnVar = t0Var.H0;
            String str = null;
            if (mnVar != null) {
                ImageView imageView = mnVar.E.G;
                String productId = t0Var.F0();
                wi.a D0 = t0Var.D0();
                Intrinsics.checkNotNullParameter(productId, "productId");
                fo.o1.f14176p0.getClass();
                Intrinsics.checkNotNullParameter(productId, "productId");
                fo.o1 o1Var = new fo.o1();
                Bundle bundle = new Bundle();
                bundle.putInt("selectedViewPagerPosition", intValue);
                bundle.putString("productId", productId);
                o1Var.k0(bundle);
                y4.b0 b0Var = new y4.b0();
                b0Var.L(new y4.e());
                o1Var.r().f3326l = b0Var;
                o1Var.r().f3327m = new y4.e();
                if (D0 != null) {
                    if (imageView != null) {
                        Intrinsics.checkNotNullParameter(imageView, "<this>");
                        WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
                        str = e0.i.k(imageView);
                    }
                    D0.n(o1Var, fn.a.V(imageView, str));
                }
                return Unit.f21786a;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class z extends ms.j implements Function1<List<? extends hm.g>, Unit> {
        public z() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends hm.g> list) {
            List<? extends hm.g> items = list;
            t0 t0Var = t0.this;
            fo.k1 k1Var = t0Var.I0;
            if (k1Var != null) {
                Intrinsics.c(items);
                wl.i1 viewModel = t0Var.A0;
                if (viewModel != null) {
                    Intrinsics.checkNotNullParameter(items, "items");
                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                    List<? extends hm.g> list2 = items;
                    ArrayList arrayList = new ArrayList(zr.q.i(list2));
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new fo.g0(viewModel, (hm.g) it.next()));
                    }
                    k1Var.f14121e.D(arrayList, true);
                    return Unit.f21786a;
                }
                Intrinsics.k("productViewModel");
                throw null;
            }
            Intrinsics.k("helper");
            throw null;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class z0 extends ms.j implements Function1<an.o1, Unit> {
        public z0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            sl.a aVar;
            t0 t0Var = t0.this;
            fn.a w02 = t0Var.w0();
            if (t0Var.p0("android.permission.ACCESS_COARSE_LOCATION")) {
                aVar = sl.a.LOCATION_PRODUCT;
            } else {
                aVar = sl.a.LOCATION_DENIED;
            }
            w02.t(aVar, new fo.a1(t0Var));
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class z1 extends ms.j implements Function1<i1.a, Unit> {

        /* compiled from: ProductFragment.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f14347a;

            static {
                int[] iArr = new int[i1.a.values().length];
                try {
                    iArr[i1.a.FIND_IN_STORE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[i1.a.STORE_INVENTORY_PURCHASE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f14347a = iArr;
            }
        }

        public z1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(i1.a aVar) {
            int i10;
            i1.a aVar2 = aVar;
            Intrinsics.d(aVar2, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.product.ProductViewModel.LoginPromotion");
            int i11 = a.f14347a[aVar2.ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    i10 = CloseCodes.PROTOCOL_ERROR;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i10 = 1001;
            }
            int i12 = tn.a.B0;
            t0 t0Var = t0.this;
            a.C0444a.a(i10, t0Var).z0(t0Var.w(), "");
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductFragment.kt */
    /* loaded from: classes2.dex */
    public static final class z2 extends ms.j implements Function0<Unit> {
        public z2() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            wl.i1 i1Var = t0.this.A0;
            if (i1Var != null) {
                i1Var.Q1();
                return Unit.f21786a;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
    }

    public static final void z0(t0 t0Var, String productId, boolean z10) {
        t0Var.getClass();
        Intrinsics.checkNotNullParameter(productId, "productId");
        pn.a aVar = new pn.a();
        Bundle bundle = new Bundle();
        bundle.putString("product_id", productId);
        bundle.putBoolean("favorite", z10);
        aVar.k0(bundle);
        hr.h0 r10 = aVar.A0.r(vq.b.a());
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        or.a.a(or.c.h(r10, null, null, new fo.g1(t0Var), 3), t0Var.L0);
        aVar.z0(t0Var.t(), "");
    }

    public final void A0() {
        vt.a.f33658a.f("completeSetUpView: enterTransition: false", new Object[0]);
        this.R0 = true;
        N0();
        L0();
        mn mnVar = this.H0;
        if (mnVar != null) {
            ImageView imagePlaceHolder = mnVar.E.G;
            Intrinsics.checkNotNullExpressionValue(imagePlaceHolder, "imagePlaceHolder");
            Intrinsics.checkNotNullExpressionValue(v0.x.a(imagePlaceHolder, new fo.u0(imagePlaceHolder, this)), "View.doOnPreDraw(\n    cr…dd(this) { action(this) }");
            return;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @NotNull
    public final an.r B0() {
        an.r rVar = this.f14236w0;
        if (rVar != null) {
            return rVar;
        }
        Intrinsics.k("doubleClickPreventer");
        throw null;
    }

    @NotNull
    public final an.a0 C0() {
        an.a0 a0Var = this.f14233t0;
        if (a0Var != null) {
            return a0Var;
        }
        Intrinsics.k("featureFlagsConfiguration");
        throw null;
    }

    public final wi.a D0() {
        fo.g2 g2Var;
        Fragment fragment = this.D;
        if (fragment instanceof fo.g2) {
            g2Var = (fo.g2) fragment;
        } else {
            g2Var = null;
        }
        if (g2Var == null) {
            return null;
        }
        return g2Var.f14081f0;
    }

    public final String E0() {
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            return bundle.getString("priceGroupSequence");
        }
        return null;
    }

    public final String F0() {
        String str;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            str = bundle.getString("productId");
        } else {
            str = null;
        }
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public final aj.h G0() {
        return this.W0.getValue();
    }

    public final aj.h H0() {
        return this.S0.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void I(int i10, int i11, Intent intent) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        if (i10 == 101) {
            if (lj.o.d(this)) {
                wl.i1 i1Var = this.A0;
                if (i1Var != null) {
                    i1Var.S2.s(true);
                    if (i1Var.J4) {
                        i1Var.J4 = false;
                        i1Var.L1();
                        return;
                    } else {
                        i1Var.O();
                        return;
                    }
                }
                Intrinsics.k("productViewModel");
                throw null;
            }
            return;
        }
        if (i11 == -1) {
            switch (i10) {
                case 12:
                    wl.i1 i1Var2 = this.A0;
                    if (i1Var2 != null) {
                        a.C0237a.a(i1Var2.C, false, false, false, 7);
                        mn mnVar = this.H0;
                        if (mnVar != null) {
                            View view = mnVar.f15082e;
                            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                            String text = y(R.string.text_login_complete);
                            Intrinsics.checkNotNullExpressionValue(text, "getString(...)");
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(text, "text");
                            Snackbar i12 = Snackbar.i(view, text, -1);
                            Intrinsics.checkNotNullExpressionValue(i12, "make(...)");
                            Intrinsics.checkNotNullParameter(i12, "<this>");
                            ((TextView) i12.f9442i.findViewById(R.id.snackbar_action)).setAllCaps(false);
                            i12.l();
                            return;
                        }
                        Intrinsics.k("binding");
                        throw null;
                    }
                    Intrinsics.k("productViewModel");
                    throw null;
                case 13:
                case 14:
                    wl.i1 i1Var3 = this.A0;
                    if (i1Var3 != null) {
                        xl.y yVar = i1Var3.f34605r3;
                        if (yVar != null) {
                            fn.a w02 = w0();
                            wl.i1 i1Var4 = this.A0;
                            if (i1Var4 != null) {
                                double d5 = i1Var4.C1.f15071b;
                                xl.e0 e0Var = i1Var4.f34565j1.f15070b;
                                if (e0Var != null) {
                                    str = e0Var.f35857a;
                                } else {
                                    str = null;
                                }
                                xl.x0 x0Var = i1Var4.f34570k1.f15070b;
                                if (x0Var != null) {
                                    str2 = x0Var.f36167b;
                                } else {
                                    str2 = null;
                                }
                                xl.t0 t0Var = i1Var4.f34575l1.f15070b;
                                if (t0Var != null) {
                                    str3 = t0Var.f36116a;
                                } else {
                                    str3 = null;
                                }
                                if (e0Var != null) {
                                    str4 = e0Var.f35858b;
                                } else {
                                    str4 = null;
                                }
                                if (x0Var != null) {
                                    str5 = x0Var.f36168c;
                                } else {
                                    str5 = null;
                                }
                                if (t0Var != null) {
                                    str6 = t0Var.f36117b;
                                } else {
                                    str6 = null;
                                }
                                if (e0Var != null) {
                                    str7 = e0Var.f35859c;
                                } else {
                                    str7 = null;
                                }
                                if (x0Var != null) {
                                    str8 = x0Var.f36169d;
                                } else {
                                    str8 = null;
                                }
                                if (t0Var != null) {
                                    str9 = t0Var.f36118c;
                                } else {
                                    str9 = null;
                                }
                                ArrayList X0 = i1Var4.X0();
                                wl.i1 i1Var5 = this.A0;
                                if (i1Var5 != null) {
                                    w02.A(yVar, new xl.g1(d5, str, str2, str3, str4, str5, str6, str7, str8, str9, X0, i1Var5.J1.f15070b, i1Var5.E3, i1Var5.D3, E0()));
                                    return;
                                }
                                Intrinsics.k("productViewModel");
                                throw null;
                            }
                            Intrinsics.k("productViewModel");
                            throw null;
                        }
                        return;
                    }
                    Intrinsics.k("productViewModel");
                    throw null;
                case 15:
                case 16:
                    wl.i1 i1Var6 = this.A0;
                    if (i1Var6 != null) {
                        a.C0237a.a(i1Var6.C, false, false, false, 7);
                        return;
                    } else {
                        Intrinsics.k("productViewModel");
                        throw null;
                    }
                case 17:
                    wl.i1 i1Var7 = this.A0;
                    if (i1Var7 != null) {
                        i1Var7.L();
                        return;
                    } else {
                        Intrinsics.k("productViewModel");
                        throw null;
                    }
                default:
                    return;
            }
        }
    }

    public final boolean I0(ViewPager viewPager, int i10) {
        f0().getWindowManager().getDefaultDisplay().getSize(this.K0);
        if (i10 <= viewPager.getY() + viewPager.getHeight() && i10 + r1.y >= viewPager.getY()) {
            return true;
        }
        return false;
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b x02 = x0();
        Fragment h02 = h0();
        this.A0 = (wl.i1) a2.p.d(h02, "requireParentFragment(...)", h02, x02, wl.i1.class);
        r0.b x03 = x0();
        Fragment h03 = h0();
        this.B0 = (wl.e) a2.p.d(h03, "requireParentFragment(...)", h03, x03, wl.e.class);
        r0.b x04 = x0();
        androidx.fragment.app.v f02 = f0();
        this.N0 = (rk.d) a2.p.e(f02, "requireActivity(...)", f02, x04, rk.d.class);
        this.C0 = (wl.k) new androidx.lifecycle.r0(this, x0()).a(wl.k.class);
        this.D0 = (wl.h2) new androidx.lifecycle.r0(this, x0()).a(wl.h2.class);
        this.E0 = (wl.s) new androidx.lifecycle.r0(this, x0()).a(wl.s.class);
        r0.b x05 = x0();
        Fragment h04 = h0();
        vm.f fVar = (vm.f) a2.p.d(h04, "requireParentFragment(...)", h04, x05, vm.f.class);
        this.F0 = fVar;
        wl.i1 i1Var = this.A0;
        if (i1Var != null) {
            if (fVar != null) {
                tr.a<wm.e> observable = fVar.f33515v;
                Intrinsics.checkNotNullParameter(observable, "observable");
                hr.r0 r0Var = new hr.r0(observable.r(i1Var.R));
                Intrinsics.checkNotNullExpressionValue(r0Var, "skip(...)");
                or.a.a(or.c.h(r0Var, null, null, new wl.x1(i1Var), 3), i1Var.f29715i);
                r0.b x06 = x0();
                androidx.fragment.app.v f03 = f0();
                this.G0 = (zk.d) a2.p.e(f03, "requireActivity(...)", f03, x06, zk.d.class);
                return;
            }
            Intrinsics.k("styleHintFilterViewModel");
            throw null;
        }
        Intrinsics.k("productViewModel");
        throw null;
    }

    public final void J0(String str) {
        boolean z10;
        io.b bVar;
        io.b bVar2 = this.Z0;
        if (bVar2 != null) {
            aj.h hVar = bVar2.f17161b;
            hVar.j();
            hVar.n(bVar2.f17160a);
        }
        this.Z0 = null;
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return;
        }
        Context u10 = u();
        if (u10 != null) {
            bVar = b.a.a(u10, this);
        } else {
            bVar = null;
        }
        this.Z0 = bVar;
        if (bVar != null) {
            mn mnVar = this.H0;
            if (mnVar != null) {
                FloatingActionButton iqChatButton = mnVar.G.C;
                Intrinsics.checkNotNullExpressionValue(iqChatButton, "iqChatButton");
                io.b.a(bVar, iqChatButton, str, new b(), new c());
                return;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    public final void K0() {
        wl.i1 i1Var = this.A0;
        if (i1Var != null) {
            if (Intrinsics.a(i1Var.S4, new d0.a(w7.a0.PRODUCT_DETAILS))) {
                wl.i1 i1Var2 = this.A0;
                if (i1Var2 != null) {
                    d0.c cVar = d0.c.f34074a;
                    Intrinsics.checkNotNullParameter(cVar, "<set-?>");
                    i1Var2.S4 = cVar;
                    wl.i1 i1Var3 = this.A0;
                    if (i1Var3 != null) {
                        i1Var3.N();
                        return;
                    } else {
                        Intrinsics.k("productViewModel");
                        throw null;
                    }
                }
                Intrinsics.k("productViewModel");
                throw null;
            }
            return;
        }
        Intrinsics.k("productViewModel");
        throw null;
    }

    public final void L0() {
        if (this.Q0 && this.R0) {
            wl.i1 i1Var = this.A0;
            if (i1Var != null) {
                if (i1Var.f34571k2.size() > 1) {
                    mn mnVar = this.H0;
                    if (mnVar != null) {
                        InfinitePagerTabLayout pageTab = mnVar.E.I;
                        Intrinsics.checkNotNullExpressionValue(pageTab, "pageTab");
                        lj.s0.i(pageTab);
                        return;
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
            } else {
                Intrinsics.k("productViewModel");
                throw null;
            }
        }
        mn mnVar2 = this.H0;
        if (mnVar2 != null) {
            InfinitePagerTabLayout pageTab2 = mnVar2.E.I;
            Intrinsics.checkNotNullExpressionValue(pageTab2, "pageTab");
            lj.s0.h(pageTab2);
            return;
        }
        Intrinsics.k("binding");
        throw null;
    }

    /* JADX WARN: Type inference failed for: r9v19, types: [U, kotlin.Pair, java.lang.Object] */
    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.I0 == null) {
            this.I0 = new fo.k1();
        }
        wl.i1 i1Var = this.A0;
        if (i1Var != null) {
            hr.h0 r10 = i1Var.O0.r(vq.b.a());
            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
            cr.k h10 = or.c.h(r10, null, null, new d(), 3);
            xq.a aVar = this.L0;
            or.a.a(h10, aVar);
            wl.i1 i1Var2 = this.A0;
            if (i1Var2 != null) {
                hr.h0 r11 = i1Var2.G4.r(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                or.a.a(or.c.h(r11, null, null, new e(), 3), aVar);
                wl.i1 i1Var3 = this.A0;
                if (i1Var3 != null) {
                    hr.h0 r12 = i1Var3.P0.r(vq.b.a());
                    Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                    or.c.h(r12, null, null, new f(), 3);
                    wl.i1 i1Var4 = this.A0;
                    if (i1Var4 != null) {
                        hr.h0 r13 = i1Var4.Q0.r(vq.b.a());
                        Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
                        or.a.a(or.c.h(r13, null, null, new g(), 3), aVar);
                        wl.i1 i1Var5 = this.A0;
                        if (i1Var5 != null) {
                            String d5 = i1Var5.f34636y.d();
                            Intrinsics.checkNotNullParameter(d5, "<set-?>");
                            i1Var5.f29727v = d5;
                            ?? arg = new Pair(inflater, viewGroup);
                            an.y0<Unit, Pair<LayoutInflater, ViewGroup>> y0Var = this.f14231a1;
                            y0Var.getClass();
                            Intrinsics.checkNotNullParameter(arg, "arg");
                            y0Var.f1864b = arg;
                            y0Var.f1865c.getValue();
                            hj.b bVar = this.f14234u0;
                            if (bVar != null) {
                                String F0 = F0();
                                wl.i1 i1Var6 = this.A0;
                                if (i1Var6 != null) {
                                    String str = i1Var6.J1.f15070b;
                                    if (str == null) {
                                        str = "";
                                    }
                                    bVar.a(F0, str);
                                    mn mnVar = this.H0;
                                    if (mnVar != null) {
                                        View view = mnVar.f15082e;
                                        Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                                        return view;
                                    }
                                    Intrinsics.k("binding");
                                    throw null;
                                }
                                Intrinsics.k("productViewModel");
                                throw null;
                            }
                            Intrinsics.k("appsFlyerManager");
                            throw null;
                        }
                        Intrinsics.k("productViewModel");
                        throw null;
                    }
                    Intrinsics.k("productViewModel");
                    throw null;
                }
                Intrinsics.k("productViewModel");
                throw null;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
        Intrinsics.k("productViewModel");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M0() {
        boolean z10;
        mn mnVar = this.H0;
        if (mnVar != null) {
            TextView textView = (TextView) mnVar.F.findViewById(R.id.sizeChartLink);
            if (textView != null) {
                wl.i1 i1Var = this.A0;
                if (i1Var != null) {
                    boolean z11 = false;
                    if (i1Var.T1.f15069b && i1Var.f34573k4 && i1Var.L.Z0() && i1Var.f34563i4.f15069b) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        int[] iArr = new int[2];
                        textView.getLocationOnScreen(iArr);
                        int i10 = new Point(iArr[0], iArr[1]).y;
                        boolean z12 = G0().f1036f;
                        yr.d dVar = this.U0;
                        int intValue = ((Number) ((Pair) dVar.getValue()).f21785b).intValue() / 25;
                        int intValue2 = ((Number) ((Pair) dVar.getValue()).f21785b).intValue();
                        if (i10 <= intValue2 - (intValue2 / 7) && intValue <= i10) {
                            z11 = true;
                        }
                        if (z12 && !z11) {
                            G0().j();
                            return;
                        }
                        if (!z12 && z11) {
                            try {
                                h.a aVar = yr.h.f37737b;
                                aj.h.u(G0(), textView);
                                Unit unit = Unit.f21786a;
                                return;
                            } catch (Throwable th2) {
                                h.a aVar2 = yr.h.f37737b;
                                yr.i.a(th2);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                Intrinsics.k("productViewModel");
                throw null;
            }
            return;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void N() {
        this.O0.d();
        this.M = true;
    }

    public final void N0() {
        boolean z10;
        a.C0488a c0488a = vt.a.f33658a;
        boolean z11 = false;
        c0488a.f("showViewPager: viewPagerLoaded: " + this.Q0 + ", transitionFinished: " + this.R0, new Object[0]);
        if (this.Q0 && this.R0) {
            mn mnVar = this.H0;
            if (mnVar != null) {
                ViewPager viewPager = mnVar.E.F;
                Intrinsics.c(viewPager);
                if (viewPager.getVisibility() == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                c0488a.f("pager is invisible: " + z10, new Object[0]);
                if (viewPager.getVisibility() == 4) {
                    z11 = true;
                }
                if (z11) {
                    lj.s0.i(viewPager);
                    return;
                }
                return;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
    
        if (r4.a() == true) goto L18;
     */
    @Override // wn.a, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O() {
        boolean z10;
        mn mnVar = this.H0;
        if (mnVar != null) {
            this.P0 = Integer.valueOf(mnVar.I.getScrollY());
            fo.v1 v1Var = this.J0;
            if (v1Var != null) {
                dn.b bVar = v1Var.f14369j;
                if (bVar != null) {
                    bVar.b();
                    vt.a.f33658a.a("destroy VideoPlayer", new Object[0]);
                }
                v1Var.f14369j = null;
                Iterator it = v1Var.f14368i.keySet().iterator();
                while (it.hasNext()) {
                    int intValue = ((Number) it.next()).intValue();
                    xl.l0 l0Var = (xl.l0) v1Var.f14367g.get(intValue);
                    if (l0Var != null) {
                        z10 = true;
                    }
                    z10 = false;
                    if (z10) {
                        v1Var.q(intValue);
                    } else {
                        v1Var.n(intValue);
                    }
                }
                v1Var.f14370k = false;
                v1Var.f14372m = false;
            }
            this.L0.d();
            super.O();
            return;
        }
        Intrinsics.k("binding");
        throw null;
    }

    public final void O0(boolean z10) {
        if (s() instanceof HomeActivity) {
            ((HomeActivity) f0()).L(false);
        }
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

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void T() {
        boolean z10;
        dn.b bVar;
        wl.i1 i1Var = this.A0;
        if (i1Var != null) {
            i1Var.f34641y4.d();
            if (H0().f1036f) {
                H0().j();
            }
            if (G0().f1036f) {
                G0().j();
            }
            wl.i1 i1Var2 = this.A0;
            if (i1Var2 != null) {
                if (i1Var2.f34526a4.f15069b && i1Var2.f34531b4.f15069b && !i1Var2.f34541d4.f15069b && i1Var2.f34558h4.f15069b && i1Var2.f34568j4.f15069b && i1Var2.L.Q0()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    dj.a aVar = this.V0;
                    if (aVar.getValue().f1036f && !(f0().getSupportFragmentManager().y(R.id.fragment_container) instanceof t0)) {
                        wl.i1 i1Var3 = this.A0;
                        if (i1Var3 != null) {
                            i1Var3.f34578l4.s(true);
                            aVar.getValue().j();
                        } else {
                            Intrinsics.k("productViewModel");
                            throw null;
                        }
                    }
                }
                super.T();
                this.M0.d();
                fo.v1 v1Var = this.J0;
                if (v1Var != null && (bVar = v1Var.f14369j) != null) {
                    bVar.c();
                }
                wl.i1 i1Var4 = this.A0;
                if (i1Var4 != null) {
                    i1Var4.f29724r.c(Boolean.FALSE);
                    return;
                } else {
                    Intrinsics.k("productViewModel");
                    throw null;
                }
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
        Intrinsics.k("productViewModel");
        throw null;
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void V() {
        fo.v1 v1Var;
        wl.i1 i1Var = this.A0;
        if (i1Var != null) {
            if (Intrinsics.a(i1Var.S4, new d0.b(w7.a0.PRODUCT_DETAILS))) {
                wl.i1 i1Var2 = this.A0;
                if (i1Var2 != null) {
                    d0.c cVar = d0.c.f34074a;
                    Intrinsics.checkNotNullParameter(cVar, "<set-?>");
                    i1Var2.S4 = cVar;
                    f0().onBackPressed();
                } else {
                    Intrinsics.k("productViewModel");
                    throw null;
                }
            }
            wl.i1 i1Var3 = this.A0;
            if (i1Var3 != null) {
                i1Var3.J1();
                K0();
                rk.d dVar = this.N0;
                if (dVar != null) {
                    dVar.t(-1);
                    mn mnVar = this.H0;
                    if (mnVar != null) {
                        ViewPager viewPager = mnVar.E.F;
                        wl.i1 i1Var4 = this.A0;
                        if (i1Var4 != null) {
                            viewPager.setCurrentItem(i1Var4.f34549f3);
                            wl.i1 i1Var5 = this.A0;
                            if (i1Var5 != null) {
                                String str = i1Var5.f34557h3;
                                if (str != null) {
                                    wl.b0 b0Var = i1Var5.f34636y;
                                    b0Var.X1(str);
                                    b0Var.c0();
                                    boolean d5 = lj.o.d(this);
                                    wl.i1 i1Var6 = this.A0;
                                    if (i1Var6 != null) {
                                        i1Var6.S2.s(d5);
                                        boolean e10 = lj.o.e(this);
                                        wl.i1 i1Var7 = this.A0;
                                        if (i1Var7 != null) {
                                            if (e10 != lj.g.b(i1Var7.R2)) {
                                                wl.i1 i1Var8 = this.A0;
                                                if (i1Var8 != null) {
                                                    i1Var8.R2.s(e10);
                                                } else {
                                                    Intrinsics.k("productViewModel");
                                                    throw null;
                                                }
                                            }
                                            wl.i1 i1Var9 = this.A0;
                                            if (i1Var9 != null) {
                                                if (i1Var9.B.U3() && this.A0 == null) {
                                                    Intrinsics.k("productViewModel");
                                                    throw null;
                                                }
                                                H0().j();
                                                if ((e10 && d5) || this.Y0) {
                                                    this.Y0 = false;
                                                    wl.i1 i1Var10 = this.A0;
                                                    if (i1Var10 != null) {
                                                        i1Var10.O();
                                                    } else {
                                                        Intrinsics.k("productViewModel");
                                                        throw null;
                                                    }
                                                }
                                                if (this.f14232s0) {
                                                    this.f14232s0 = false;
                                                    wl.i1 i1Var11 = this.A0;
                                                    if (i1Var11 != null) {
                                                        i1Var11.M();
                                                    } else {
                                                        Intrinsics.k("productViewModel");
                                                        throw null;
                                                    }
                                                }
                                                M0();
                                                wl.i1 i1Var12 = this.A0;
                                                if (i1Var12 != null) {
                                                    i1Var12.f34578l4.s(false);
                                                    super.V();
                                                    zk.d dVar2 = this.G0;
                                                    if (dVar2 != null) {
                                                        xq.b v4 = dVar2.f38516v.r(vq.b.a()).v(new fo.v0(this), ar.a.f6230e, ar.a.f6228c);
                                                        Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                                                        xq.a aVar = this.L0;
                                                        or.a.a(v4, aVar);
                                                        zk.d dVar3 = this.G0;
                                                        if (dVar3 != null) {
                                                            hr.h0 r10 = dVar3.f38512q.r(vq.b.a());
                                                            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                                            or.a.a(or.c.h(r10, null, null, new fo.w0(this), 3), aVar);
                                                            zk.d dVar4 = this.G0;
                                                            if (dVar4 != null) {
                                                                dVar4.x();
                                                                zk.d dVar5 = this.G0;
                                                                if (dVar5 != null) {
                                                                    dVar5.f38511p.f0();
                                                                    mn mnVar2 = this.H0;
                                                                    if (mnVar2 != null) {
                                                                        ViewPager viewPager2 = mnVar2.E.F;
                                                                        wl.i1 i1Var13 = this.A0;
                                                                        if (i1Var13 != null) {
                                                                            viewPager2.setCurrentItem(i1Var13.f34549f3);
                                                                            mn mnVar3 = this.H0;
                                                                            if (mnVar3 != null) {
                                                                                ViewPager imagePager = mnVar3.E.F;
                                                                                Intrinsics.checkNotNullExpressionValue(imagePager, "imagePager");
                                                                                mn mnVar4 = this.H0;
                                                                                if (mnVar4 != null) {
                                                                                    if (I0(imagePager, mnVar4.I.getScrollY()) && (v1Var = this.J0) != null) {
                                                                                        wl.i1 i1Var14 = this.A0;
                                                                                        if (i1Var14 != null) {
                                                                                            int i10 = i1Var14.f34549f3;
                                                                                            if (v1Var.f14367g.size() > i10) {
                                                                                                v1Var.f14373n = false;
                                                                                                int i11 = v1Var.h;
                                                                                                if (i10 != i11) {
                                                                                                    v1Var.s(i11);
                                                                                                }
                                                                                                v1Var.h = i10;
                                                                                                v1Var.o();
                                                                                            }
                                                                                        } else {
                                                                                            Intrinsics.k("productViewModel");
                                                                                            throw null;
                                                                                        }
                                                                                    }
                                                                                    long integer = x().getInteger(R.integer.delay_ripple);
                                                                                    wl.i1 i1Var15 = this.A0;
                                                                                    if (i1Var15 != null) {
                                                                                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                                                                        or.a.a(or.c.h(a0.a.g(i1Var15.W3.y(400L, timeUnit).i(integer, timeUnit), "observeOn(...)"), null, null, new h(), 3), aVar);
                                                                                        wl.i1 i1Var16 = this.A0;
                                                                                        if (i1Var16 != null) {
                                                                                            or.a.a(or.c.h(a0.a.g(i1Var16.X3.i(integer, timeUnit), "observeOn(...)"), null, null, new i(), 3), aVar);
                                                                                            wl.i1 i1Var17 = this.A0;
                                                                                            if (i1Var17 != null) {
                                                                                                or.a.a(or.c.h(a0.a.h(i1Var17.s(), "observeOn(...)"), null, null, new j(), 3), this.M0);
                                                                                                wl.i1 i1Var18 = this.A0;
                                                                                                if (i1Var18 != null) {
                                                                                                    i1Var18.F(i1Var18.y());
                                                                                                    wl.i1 i1Var19 = this.A0;
                                                                                                    if (i1Var19 != null) {
                                                                                                        Boolean bool = i1Var19.f29723q.f15070b;
                                                                                                        if (bool != null) {
                                                                                                            i1Var19.f29724r.c(bool);
                                                                                                            return;
                                                                                                        }
                                                                                                        return;
                                                                                                    }
                                                                                                    Intrinsics.k("productViewModel");
                                                                                                    throw null;
                                                                                                }
                                                                                                Intrinsics.k("productViewModel");
                                                                                                throw null;
                                                                                            }
                                                                                            Intrinsics.k("productViewModel");
                                                                                            throw null;
                                                                                        }
                                                                                        Intrinsics.k("productViewModel");
                                                                                        throw null;
                                                                                    }
                                                                                    Intrinsics.k("productViewModel");
                                                                                    throw null;
                                                                                }
                                                                                Intrinsics.k("binding");
                                                                                throw null;
                                                                            }
                                                                            Intrinsics.k("binding");
                                                                            throw null;
                                                                        }
                                                                        Intrinsics.k("productViewModel");
                                                                        throw null;
                                                                    }
                                                                    Intrinsics.k("binding");
                                                                    throw null;
                                                                }
                                                                Intrinsics.k("liveStationBannerViewModel");
                                                                throw null;
                                                            }
                                                            Intrinsics.k("liveStationBannerViewModel");
                                                            throw null;
                                                        }
                                                        Intrinsics.k("liveStationBannerViewModel");
                                                        throw null;
                                                    }
                                                    Intrinsics.k("liveStationBannerViewModel");
                                                    throw null;
                                                }
                                                Intrinsics.k("productViewModel");
                                                throw null;
                                            }
                                            Intrinsics.k("productViewModel");
                                            throw null;
                                        }
                                        Intrinsics.k("productViewModel");
                                        throw null;
                                    }
                                    Intrinsics.k("productViewModel");
                                    throw null;
                                }
                                Intrinsics.k("productId");
                                throw null;
                            }
                            Intrinsics.k("productViewModel");
                            throw null;
                        }
                        Intrinsics.k("productViewModel");
                        throw null;
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                Intrinsics.k("bottomNavigationViewModel");
                throw null;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
        Intrinsics.k("productViewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Y() {
        O0(false);
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        hr.l a10;
        hr.l a11;
        hr.l a12;
        hr.l a13;
        hr.l a14;
        hr.l a15;
        hr.l a16;
        hr.l a17;
        hr.l a18;
        hr.l a19;
        hr.l a20;
        hr.l a21;
        hr.l a22;
        hr.l a23;
        hr.l a24;
        hr.l a25;
        hr.l a26;
        hr.l a27;
        hr.l a28;
        hr.l a29;
        hr.l a30;
        hr.l a31;
        hr.l a32;
        hr.l a33;
        hr.l a34;
        hr.l a35;
        hr.l a36;
        hr.l a37;
        hr.l a38;
        hr.l a39;
        hr.l a40;
        hr.l a41;
        hr.l a42;
        hr.l a43;
        hr.l a44;
        hr.l a45;
        hr.l a46;
        Intrinsics.checkNotNullParameter(view, "view");
        mn mnVar = this.H0;
        if (mnVar != null) {
            mnVar.j0(A());
            RadiusLayout radiusLayout = H0().f1033c.f6831d;
            Intrinsics.checkNotNullExpressionValue(radiusLayout, "binding.balloonCard");
            ((ImageView) radiusLayout.findViewById(R.id.close_button)).setOnClickListener(new f4.o(this, 10));
            cr.k a47 = B0().a();
            xq.a aVar = this.L0;
            or.a.a(a47, aVar);
            an.i1 i1Var = this.f14235v0;
            if (i1Var != null) {
                hr.h0 r10 = i1Var.c().r(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                or.a.a(or.c.h(r10, null, null, new e0(), 3), aVar);
                wl.i1 i1Var2 = this.A0;
                if (i1Var2 != null) {
                    a10 = an.p.a(i1Var2.w0(), B0(), an.s.f1595a);
                    Resources x10 = x();
                    Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
                    or.a.a(or.c.h(l9.a.b(a10, x10), null, null, new p0(), 3), aVar);
                    wl.i1 i1Var3 = this.A0;
                    if (i1Var3 != null) {
                        hr.l a48 = an.p.a(i1Var3.R0(), B0(), a1.f14242a);
                        Resources x11 = x();
                        Intrinsics.checkNotNullExpressionValue(x11, "getResources(...)");
                        or.a.a(or.c.h(l9.a.b(a48, x11), null, null, new l1(), 3), aVar);
                        wl.i1 i1Var4 = this.A0;
                        if (i1Var4 != null) {
                            a11 = an.p.a(i1Var4.C0(), B0(), an.s.f1595a);
                            Resources x12 = x();
                            Intrinsics.checkNotNullExpressionValue(x12, "getResources(...)");
                            or.a.a(or.c.h(l9.a.b(a11, x12), null, null, new w1(), 3), aVar);
                            wl.i1 i1Var5 = this.A0;
                            if (i1Var5 != null) {
                                a12 = an.p.a(i1Var5.r0(), B0(), an.s.f1595a);
                                Resources x13 = x();
                                Intrinsics.checkNotNullExpressionValue(x13, "getResources(...)");
                                or.a.a(or.c.h(l9.a.b(a12, x13), null, null, new h2(), 3), aVar);
                                wl.i1 i1Var6 = this.A0;
                                if (i1Var6 != null) {
                                    a13 = an.p.a(i1Var6.K0(), B0(), an.s.f1595a);
                                    Resources x14 = x();
                                    Intrinsics.checkNotNullExpressionValue(x14, "getResources(...)");
                                    or.a.a(or.c.h(l9.a.b(a13, x14), null, null, new s2(), 3), aVar);
                                    wl.i1 i1Var7 = this.A0;
                                    if (i1Var7 != null) {
                                        a14 = an.p.a(i1Var7.s0(), B0(), an.s.f1595a);
                                        Resources x15 = x();
                                        Intrinsics.checkNotNullExpressionValue(x15, "getResources(...)");
                                        or.a.a(or.c.h(l9.a.b(a14, x15), null, null, new y2(), 3), aVar);
                                        wl.i1 i1Var8 = this.A0;
                                        if (i1Var8 != null) {
                                            a15 = an.p.a(i1Var8.n0(), B0(), an.s.f1595a);
                                            or.a.a(or.c.h(ag.x.e(a15, "observeOn(...)"), null, null, new k(), 3), aVar);
                                            wl.i1 i1Var9 = this.A0;
                                            if (i1Var9 != null) {
                                                a16 = an.p.a(i1Var9.m0(), B0(), an.s.f1595a);
                                                or.a.a(or.c.h(ag.x.e(a16, "observeOn(...)"), null, null, new l(), 3), aVar);
                                                wl.i1 i1Var10 = this.A0;
                                                if (i1Var10 != null) {
                                                    a17 = an.p.a(i1Var10.z0(), B0(), an.s.f1595a);
                                                    or.a.a(or.c.h(ag.x.e(a17, "observeOn(...)"), null, null, new m(), 3), aVar);
                                                    wl.i1 i1Var11 = this.A0;
                                                    if (i1Var11 != null) {
                                                        a18 = an.p.a(i1Var11.a1(), B0(), an.s.f1595a);
                                                        or.a.a(or.c.h(ag.x.e(a18, "observeOn(...)"), null, null, new n(), 3), aVar);
                                                        wl.i1 i1Var12 = this.A0;
                                                        if (i1Var12 != null) {
                                                            a19 = an.p.a(i1Var12.j1(), B0(), an.s.f1595a);
                                                            or.a.a(or.c.h(ag.x.e(a19, "observeOn(...)"), null, null, new o(), 3), aVar);
                                                            wl.i1 i1Var13 = this.A0;
                                                            if (i1Var13 != null) {
                                                                a20 = an.p.a(i1Var13.b1(), B0(), an.s.f1595a);
                                                                or.a.a(or.c.h(ag.x.e(a20, "observeOn(...)"), null, null, new p(), 3), aVar);
                                                                wl.e eVar = this.B0;
                                                                if (eVar != null) {
                                                                    a21 = an.p.a(eVar.x(), B0(), an.s.f1595a);
                                                                    or.a.a(or.c.h(ag.x.e(a21, "observeOn(...)"), null, null, new q(), 3), aVar);
                                                                    wl.i1 i1Var14 = this.A0;
                                                                    if (i1Var14 != null) {
                                                                        a22 = an.p.a(i1Var14.D0(), B0(), an.s.f1595a);
                                                                        Resources x16 = x();
                                                                        Intrinsics.checkNotNullExpressionValue(x16, "getResources(...)");
                                                                        or.a.a(or.c.h(l9.a.b(a22, x16), null, null, new r(), 3), aVar);
                                                                        wl.i1 i1Var15 = this.A0;
                                                                        if (i1Var15 != null) {
                                                                            a23 = an.p.a(i1Var15.L0(), B0(), an.s.f1595a);
                                                                            Resources x17 = x();
                                                                            Intrinsics.checkNotNullExpressionValue(x17, "getResources(...)");
                                                                            or.a.a(or.c.h(l9.a.b(a23, x17), null, null, new s(), 3), aVar);
                                                                            wl.i1 i1Var16 = this.A0;
                                                                            if (i1Var16 != null) {
                                                                                a24 = an.p.a(i1Var16.A0(), B0(), an.s.f1595a);
                                                                                Resources x18 = x();
                                                                                Intrinsics.checkNotNullExpressionValue(x18, "getResources(...)");
                                                                                or.a.a(or.c.h(l9.a.b(a24, x18), null, null, new t(), 3), aVar);
                                                                                wl.i1 i1Var17 = this.A0;
                                                                                if (i1Var17 != null) {
                                                                                    a25 = an.p.a(i1Var17.x0(), B0(), an.s.f1595a);
                                                                                    Resources x19 = x();
                                                                                    Intrinsics.checkNotNullExpressionValue(x19, "getResources(...)");
                                                                                    or.a.a(or.c.h(l9.a.b(a25, x19), null, null, new u(), 3), aVar);
                                                                                    wl.i1 i1Var18 = this.A0;
                                                                                    if (i1Var18 != null) {
                                                                                        a26 = an.p.a(a0.f.e(i1Var18.f1(), "observeOn(...)"), B0(), an.s.f1595a);
                                                                                        or.a.a(or.c.h(a26, null, null, new v(), 3), aVar);
                                                                                        wl.i1 i1Var19 = this.A0;
                                                                                        if (i1Var19 != null) {
                                                                                            a27 = an.p.a(i1Var19.v0(), B0(), an.s.f1595a);
                                                                                            Resources x20 = x();
                                                                                            Intrinsics.checkNotNullExpressionValue(x20, "getResources(...)");
                                                                                            or.a.a(or.c.h(l9.a.b(a27, x20), null, null, new w(), 3), aVar);
                                                                                            wl.i1 i1Var20 = this.A0;
                                                                                            if (i1Var20 != null) {
                                                                                                a28 = an.p.a(i1Var20.F0(), B0(), an.s.f1595a);
                                                                                                Resources x21 = x();
                                                                                                Intrinsics.checkNotNullExpressionValue(x21, "getResources(...)");
                                                                                                or.a.a(or.c.h(l9.a.b(a28, x21), null, null, new x(), 3), aVar);
                                                                                                wl.i1 i1Var21 = this.A0;
                                                                                                if (i1Var21 != null) {
                                                                                                    hr.h0 r11 = i1Var21.s1().r(vq.b.a());
                                                                                                    Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                                                                                    or.a.a(or.c.h(r11, null, null, new y(), 3), aVar);
                                                                                                    wl.i1 i1Var22 = this.A0;
                                                                                                    if (i1Var22 != null) {
                                                                                                        hr.h0 r12 = i1Var22.V0().r(vq.b.a());
                                                                                                        Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                                                                                                        or.a.a(or.c.h(r12, null, null, new z(), 3), aVar);
                                                                                                        wl.i1 i1Var23 = this.A0;
                                                                                                        if (i1Var23 != null) {
                                                                                                            or.a.a(or.c.h(a0.f.e(i1Var23.k1(), "observeOn(...)"), null, null, new a0(), 3), aVar);
                                                                                                            wl.i1 i1Var24 = this.A0;
                                                                                                            if (i1Var24 != null) {
                                                                                                                or.c.h(a0.f.e(i1Var24.c1(), "observeOn(...)"), null, null, new b0(), 3);
                                                                                                                wl.i1 i1Var25 = this.A0;
                                                                                                                if (i1Var25 != null) {
                                                                                                                    or.a.a(or.c.h(a0.f.e(i1Var25.z(), "observeOn(...)"), null, null, new c0(), 3), aVar);
                                                                                                                    wl.i1 i1Var26 = this.A0;
                                                                                                                    if (i1Var26 != null) {
                                                                                                                        or.a.a(or.c.h(a0.f.e(i1Var26.A(), "observeOn(...)"), null, null, new d0(), 3), aVar);
                                                                                                                        wl.i1 i1Var27 = this.A0;
                                                                                                                        if (i1Var27 != null) {
                                                                                                                            cr.k u10 = i1Var27.S0().r(vq.b.a()).u(new f0());
                                                                                                                            Intrinsics.checkNotNullExpressionValue(u10, "subscribe(...)");
                                                                                                                            or.a.a(u10, aVar);
                                                                                                                            wl.i1 i1Var28 = this.A0;
                                                                                                                            if (i1Var28 != null) {
                                                                                                                                a29 = an.p.a(i1Var28.P(), B0(), an.s.f1595a);
                                                                                                                                Resources x22 = x();
                                                                                                                                Intrinsics.checkNotNullExpressionValue(x22, "getResources(...)");
                                                                                                                                or.a.a(or.c.h(l9.a.b(a29, x22), null, null, new g0(), 3), aVar);
                                                                                                                                wl.i1 i1Var29 = this.A0;
                                                                                                                                if (i1Var29 != null) {
                                                                                                                                    or.a.a(or.c.h(a0.f.e(i1Var29.l0(), "observeOn(...)"), null, null, new h0(), 3), aVar);
                                                                                                                                    wl.i1 i1Var30 = this.A0;
                                                                                                                                    if (i1Var30 != null) {
                                                                                                                                        or.a.a(or.c.h(a0.f.e(i1Var30.Z0(), "observeOn(...)"), null, null, new i0(), 3), aVar);
                                                                                                                                        wl.i1 i1Var31 = this.A0;
                                                                                                                                        if (i1Var31 != null) {
                                                                                                                                            or.a.a(or.c.h(a0.f.e(i1Var31.m1(), "observeOn(...)"), null, null, new j0(), 3), aVar);
                                                                                                                                            wl.i1 i1Var32 = this.A0;
                                                                                                                                            if (i1Var32 != null) {
                                                                                                                                                or.a.a(or.c.h(a0.f.e(i1Var32.h1(), "observeOn(...)"), null, null, new k0(), 3), aVar);
                                                                                                                                                wl.i1 i1Var33 = this.A0;
                                                                                                                                                if (i1Var33 != null) {
                                                                                                                                                    or.a.a(or.c.h(a0.f.e(i1Var33.e1(), "observeOn(...)"), null, null, new l0(), 3), aVar);
                                                                                                                                                    wl.i1 i1Var34 = this.A0;
                                                                                                                                                    if (i1Var34 != null) {
                                                                                                                                                        or.a.a(or.c.h(a0.f.e(i1Var34.h0(), "observeOn(...)"), null, null, new m0(), 3), aVar);
                                                                                                                                                        wl.i1 i1Var35 = this.A0;
                                                                                                                                                        if (i1Var35 != null) {
                                                                                                                                                            or.a.a(or.c.h(a0.f.e(i1Var35.d0(), "observeOn(...)"), null, null, new n0(), 3), aVar);
                                                                                                                                                            wl.i1 i1Var36 = this.A0;
                                                                                                                                                            if (i1Var36 != null) {
                                                                                                                                                                a30 = an.p.a(i1Var36.k0(), B0(), an.s.f1595a);
                                                                                                                                                                Resources x23 = x();
                                                                                                                                                                Intrinsics.checkNotNullExpressionValue(x23, "getResources(...)");
                                                                                                                                                                or.a.a(or.c.h(l9.a.b(a30, x23), null, null, new o0(), 3), aVar);
                                                                                                                                                                wl.i1 i1Var37 = this.A0;
                                                                                                                                                                if (i1Var37 != null) {
                                                                                                                                                                    hr.h0 r13 = i1Var37.d1().r(vq.b.a());
                                                                                                                                                                    Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
                                                                                                                                                                    or.a.a(or.c.h(r13, null, null, new q0(), 3), aVar);
                                                                                                                                                                    wl.i1 i1Var38 = this.A0;
                                                                                                                                                                    if (i1Var38 != null) {
                                                                                                                                                                        hr.h0 r14 = i1Var38.n1().r(vq.b.a());
                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(r14, "observeOn(...)");
                                                                                                                                                                        or.a.a(or.c.h(r14, null, null, new r0(), 3), aVar);
                                                                                                                                                                        wl.i1 i1Var39 = this.A0;
                                                                                                                                                                        if (i1Var39 != null) {
                                                                                                                                                                            hr.h0 r15 = i1Var39.l1().r(vq.b.a());
                                                                                                                                                                            Intrinsics.checkNotNullExpressionValue(r15, "observeOn(...)");
                                                                                                                                                                            or.a.a(or.c.h(r15, null, null, new s0(), 3), aVar);
                                                                                                                                                                            wl.i1 i1Var40 = this.A0;
                                                                                                                                                                            if (i1Var40 != null) {
                                                                                                                                                                                cr.k h10 = or.c.h(a0.f.e(i1Var40.A1(), "observeOn(...)"), null, null, new C0189t0(), 3);
                                                                                                                                                                                xq.a aVar2 = this.O0;
                                                                                                                                                                                or.a.a(h10, aVar2);
                                                                                                                                                                                wl.i1 i1Var41 = this.A0;
                                                                                                                                                                                if (i1Var41 != null) {
                                                                                                                                                                                    or.a.a(or.c.h(a0.f.e(i1Var41.y1(), "observeOn(...)"), null, null, new u0(), 3), aVar2);
                                                                                                                                                                                    wl.i1 i1Var42 = this.A0;
                                                                                                                                                                                    if (i1Var42 != null) {
                                                                                                                                                                                        cr.k u11 = i1Var42.Q().x(vq.b.a()).r(vq.b.a()).u(new v0());
                                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(u11, "subscribe(...)");
                                                                                                                                                                                        or.a.a(u11, aVar);
                                                                                                                                                                                        wl.i1 i1Var43 = this.A0;
                                                                                                                                                                                        if (i1Var43 != null) {
                                                                                                                                                                                            cr.k u12 = i1Var43.U0().x(vq.b.a()).r(vq.b.a()).u(new w0());
                                                                                                                                                                                            Intrinsics.checkNotNullExpressionValue(u12, "subscribe(...)");
                                                                                                                                                                                            or.a.a(u12, aVar);
                                                                                                                                                                                            wl.i1 i1Var44 = this.A0;
                                                                                                                                                                                            if (i1Var44 != null) {
                                                                                                                                                                                                a31 = an.p.a(i1Var44.B0(), B0(), an.s.f1595a);
                                                                                                                                                                                                Resources x24 = x();
                                                                                                                                                                                                Intrinsics.checkNotNullExpressionValue(x24, "getResources(...)");
                                                                                                                                                                                                or.a.a(or.c.h(l9.a.b(a31, x24), null, null, new x0(), 3), aVar);
                                                                                                                                                                                                wl.i1 i1Var45 = this.A0;
                                                                                                                                                                                                if (i1Var45 != null) {
                                                                                                                                                                                                    a32 = an.p.a(i1Var45.H0(), B0(), an.s.f1595a);
                                                                                                                                                                                                    Resources x25 = x();
                                                                                                                                                                                                    Intrinsics.checkNotNullExpressionValue(x25, "getResources(...)");
                                                                                                                                                                                                    or.a.a(or.c.h(l9.a.b(a32, x25), null, null, new y0(), 3), aVar);
                                                                                                                                                                                                    wl.i1 i1Var46 = this.A0;
                                                                                                                                                                                                    if (i1Var46 != null) {
                                                                                                                                                                                                        a33 = an.p.a(i1Var46.U(), B0(), an.s.f1595a);
                                                                                                                                                                                                        Resources x26 = x();
                                                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(x26, "getResources(...)");
                                                                                                                                                                                                        or.a.a(or.c.h(l9.a.b(a33, x26), null, null, new z0(), 3), aVar);
                                                                                                                                                                                                        wl.i1 i1Var47 = this.A0;
                                                                                                                                                                                                        if (i1Var47 != null) {
                                                                                                                                                                                                            a34 = an.p.a(i1Var47.T(), B0(), an.s.f1595a);
                                                                                                                                                                                                            Resources x27 = x();
                                                                                                                                                                                                            Intrinsics.checkNotNullExpressionValue(x27, "getResources(...)");
                                                                                                                                                                                                            or.a.a(or.c.h(l9.a.b(a34, x27), null, null, new b1(), 3), aVar);
                                                                                                                                                                                                            wl.i1 i1Var48 = this.A0;
                                                                                                                                                                                                            if (i1Var48 != null) {
                                                                                                                                                                                                                cr.k u13 = i1Var48.r1().r(vq.b.a()).u(new c1());
                                                                                                                                                                                                                Intrinsics.checkNotNullExpressionValue(u13, "subscribe(...)");
                                                                                                                                                                                                                or.a.a(u13, aVar);
                                                                                                                                                                                                                wl.i1 i1Var49 = this.A0;
                                                                                                                                                                                                                if (i1Var49 != null) {
                                                                                                                                                                                                                    cr.k u14 = i1Var49.i1().r(vq.b.a()).u(new d1());
                                                                                                                                                                                                                    Intrinsics.checkNotNullExpressionValue(u14, "subscribe(...)");
                                                                                                                                                                                                                    or.a.a(u14, aVar);
                                                                                                                                                                                                                    wl.i1 i1Var50 = this.A0;
                                                                                                                                                                                                                    if (i1Var50 != null) {
                                                                                                                                                                                                                        cr.k u15 = i1Var50.z1().r(vq.b.a()).u(new e1());
                                                                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(u15, "subscribe(...)");
                                                                                                                                                                                                                        or.a.a(u15, aVar);
                                                                                                                                                                                                                        wl.i1 i1Var51 = this.A0;
                                                                                                                                                                                                                        if (i1Var51 != null) {
                                                                                                                                                                                                                            cr.k u16 = i1Var51.x1().r(vq.b.a()).u(new f1());
                                                                                                                                                                                                                            Intrinsics.checkNotNullExpressionValue(u16, "subscribe(...)");
                                                                                                                                                                                                                            or.a.a(u16, aVar);
                                                                                                                                                                                                                            wl.i1 i1Var52 = this.A0;
                                                                                                                                                                                                                            if (i1Var52 != null) {
                                                                                                                                                                                                                                cr.k u17 = i1Var52.Z1().r(vq.b.a()).u(new g1());
                                                                                                                                                                                                                                Intrinsics.checkNotNullExpressionValue(u17, "subscribe(...)");
                                                                                                                                                                                                                                or.a.a(u17, aVar);
                                                                                                                                                                                                                                wl.i1 i1Var53 = this.A0;
                                                                                                                                                                                                                                if (i1Var53 != null) {
                                                                                                                                                                                                                                    a35 = an.p.a(i1Var53.q1(), B0(), an.s.f1595a);
                                                                                                                                                                                                                                    or.a.a(or.c.h(ag.x.e(a35, "observeOn(...)"), null, null, new h1(), 3), aVar);
                                                                                                                                                                                                                                    wl.i1 i1Var54 = this.A0;
                                                                                                                                                                                                                                    if (i1Var54 != null) {
                                                                                                                                                                                                                                        or.a.a(or.c.h(a0.f.e(i1Var54.p1(), "observeOn(...)"), null, null, new i1(), 3), aVar);
                                                                                                                                                                                                                                        wl.i1 i1Var55 = this.A0;
                                                                                                                                                                                                                                        if (i1Var55 != null) {
                                                                                                                                                                                                                                            a36 = an.p.a(i1Var55.V(), B0(), an.s.f1595a);
                                                                                                                                                                                                                                            or.a.a(or.c.h(ag.x.e(a36, "observeOn(...)"), null, null, new j1(), 3), aVar);
                                                                                                                                                                                                                                            wl.i1 i1Var56 = this.A0;
                                                                                                                                                                                                                                            if (i1Var56 != null) {
                                                                                                                                                                                                                                                a37 = an.p.a(i1Var56.g1(), B0(), an.s.f1595a);
                                                                                                                                                                                                                                                or.a.a(or.c.h(ag.x.e(a37, "observeOn(...)"), null, null, new k1(), 3), aVar);
                                                                                                                                                                                                                                                wl.i1 i1Var57 = this.A0;
                                                                                                                                                                                                                                                if (i1Var57 != null) {
                                                                                                                                                                                                                                                    tr.b<an.o1> t02 = i1Var57.t0();
                                                                                                                                                                                                                                                    Resources x28 = x();
                                                                                                                                                                                                                                                    Intrinsics.checkNotNullExpressionValue(x28, "getResources(...)");
                                                                                                                                                                                                                                                    or.a.a(or.c.h(l9.a.b(t02, x28), null, null, new m1(), 3), aVar);
                                                                                                                                                                                                                                                    wl.i1 i1Var58 = this.A0;
                                                                                                                                                                                                                                                    if (i1Var58 != null) {
                                                                                                                                                                                                                                                        or.a.a(or.c.h(a0.f.e(i1Var58.S(), "observeOn(...)"), null, null, new n1(), 3), aVar);
                                                                                                                                                                                                                                                        wl.i1 i1Var59 = this.A0;
                                                                                                                                                                                                                                                        if (i1Var59 != null) {
                                                                                                                                                                                                                                                            or.a.a(or.c.h(a0.f.e(i1Var59.a0(), "observeOn(...)"), null, null, new o1(), 3), aVar);
                                                                                                                                                                                                                                                            wl.i1 i1Var60 = this.A0;
                                                                                                                                                                                                                                                            if (i1Var60 != null) {
                                                                                                                                                                                                                                                                hr.h0 r16 = i1Var60.t1().r(vq.b.a());
                                                                                                                                                                                                                                                                Intrinsics.checkNotNullExpressionValue(r16, "observeOn(...)");
                                                                                                                                                                                                                                                                or.a.a(or.c.h(r16, null, null, new p1(), 3), aVar);
                                                                                                                                                                                                                                                                wl.i1 i1Var61 = this.A0;
                                                                                                                                                                                                                                                                if (i1Var61 != null) {
                                                                                                                                                                                                                                                                    hr.h0 r17 = i1Var61.u1().r(vq.b.a());
                                                                                                                                                                                                                                                                    Intrinsics.checkNotNullExpressionValue(r17, "observeOn(...)");
                                                                                                                                                                                                                                                                    or.a.a(or.c.h(r17, null, null, new q1(), 3), aVar);
                                                                                                                                                                                                                                                                    wl.i1 i1Var62 = this.A0;
                                                                                                                                                                                                                                                                    if (i1Var62 != null) {
                                                                                                                                                                                                                                                                        hr.h0 r18 = i1Var62.v1().r(vq.b.a());
                                                                                                                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(r18, "observeOn(...)");
                                                                                                                                                                                                                                                                        or.a.a(or.c.h(r18, null, null, new r1(), 3), aVar);
                                                                                                                                                                                                                                                                        wl.i1 i1Var63 = this.A0;
                                                                                                                                                                                                                                                                        if (i1Var63 != null) {
                                                                                                                                                                                                                                                                            a38 = an.p.a(i1Var63.P0(), B0(), an.s.f1595a);
                                                                                                                                                                                                                                                                            or.a.a(or.c.h(ag.x.e(a38, "observeOn(...)"), null, null, new s1(), 3), aVar);
                                                                                                                                                                                                                                                                            wl.i1 i1Var64 = this.A0;
                                                                                                                                                                                                                                                                            if (i1Var64 != null) {
                                                                                                                                                                                                                                                                                a39 = an.p.a(i1Var64.Q0(), B0(), an.s.f1595a);
                                                                                                                                                                                                                                                                                or.a.a(or.c.h(ag.x.e(a39, "observeOn(...)"), null, null, new t1(), 3), aVar);
                                                                                                                                                                                                                                                                                wl.i1 i1Var65 = this.A0;
                                                                                                                                                                                                                                                                                if (i1Var65 != null) {
                                                                                                                                                                                                                                                                                    a40 = an.p.a(i1Var65.M0(), B0(), an.s.f1595a);
                                                                                                                                                                                                                                                                                    or.a.a(or.c.h(ag.x.e(a40, "observeOn(...)"), null, null, new u1(), 3), aVar);
                                                                                                                                                                                                                                                                                    wl.i1 i1Var66 = this.A0;
                                                                                                                                                                                                                                                                                    if (i1Var66 != null) {
                                                                                                                                                                                                                                                                                        a41 = an.p.a(i1Var66.N0(), B0(), an.s.f1595a);
                                                                                                                                                                                                                                                                                        or.a.a(or.c.h(ag.x.e(a41, "observeOn(...)"), null, null, new v1(), 3), aVar);
                                                                                                                                                                                                                                                                                        wl.i1 i1Var67 = this.A0;
                                                                                                                                                                                                                                                                                        if (i1Var67 != null) {
                                                                                                                                                                                                                                                                                            a42 = an.p.a(i1Var67.O0(), B0(), an.s.f1595a);
                                                                                                                                                                                                                                                                                            or.a.a(or.c.h(ag.x.e(a42, "observeOn(...)"), null, null, new x1(), 3), aVar);
                                                                                                                                                                                                                                                                                            wl.i1 i1Var68 = this.A0;
                                                                                                                                                                                                                                                                                            if (i1Var68 != null) {
                                                                                                                                                                                                                                                                                                or.a.a(or.c.h(a0.f.e(i1Var68.Y0(), "observeOn(...)"), null, null, new y1(), 3), aVar);
                                                                                                                                                                                                                                                                                                wl.i1 i1Var69 = this.A0;
                                                                                                                                                                                                                                                                                                if (i1Var69 != null) {
                                                                                                                                                                                                                                                                                                    or.a.a(or.c.h(a0.f.e(i1Var69.u0(), "observeOn(...)"), null, null, new z1(), 3), aVar);
                                                                                                                                                                                                                                                                                                    wl.i1 i1Var70 = this.A0;
                                                                                                                                                                                                                                                                                                    if (i1Var70 != null) {
                                                                                                                                                                                                                                                                                                        or.a.a(or.c.h(a0.f.e(i1Var70.p0(), "observeOn(...)"), null, null, new a2(), 3), aVar);
                                                                                                                                                                                                                                                                                                        wl.i1 i1Var71 = this.A0;
                                                                                                                                                                                                                                                                                                        if (i1Var71 != null) {
                                                                                                                                                                                                                                                                                                            or.a.a(or.c.h(a0.f.e(i1Var71.J0(), "observeOn(...)"), null, null, new b2(), 3), aVar);
                                                                                                                                                                                                                                                                                                            wl.i1 i1Var72 = this.A0;
                                                                                                                                                                                                                                                                                                            if (i1Var72 != null) {
                                                                                                                                                                                                                                                                                                                or.a.a(or.c.h(a0.f.e(i1Var72.G0(), "observeOn(...)"), null, null, new c2(), 3), aVar);
                                                                                                                                                                                                                                                                                                                wl.s sVar = this.E0;
                                                                                                                                                                                                                                                                                                                if (sVar != null) {
                                                                                                                                                                                                                                                                                                                    a43 = an.p.a(sVar.s(), B0(), an.s.f1595a);
                                                                                                                                                                                                                                                                                                                    hr.i0 s10 = a43.s();
                                                                                                                                                                                                                                                                                                                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                                                                                                                                                                                                                                                                                                    or.a.a(or.c.h(a0.a.g(s10.i(100L, timeUnit), "observeOn(...)"), null, null, new d2(), 3), aVar);
                                                                                                                                                                                                                                                                                                                    wl.h2 h2Var = this.D0;
                                                                                                                                                                                                                                                                                                                    if (h2Var != null) {
                                                                                                                                                                                                                                                                                                                        or.a.a(or.c.h(a0.f.e(h2Var.s(), "observeOn(...)"), null, null, new e2(), 3), aVar);
                                                                                                                                                                                                                                                                                                                        wl.i1 i1Var73 = this.A0;
                                                                                                                                                                                                                                                                                                                        if (i1Var73 != null) {
                                                                                                                                                                                                                                                                                                                            or.a.a(or.c.h(a0.f.e(i1Var73.y0(), "observeOn(...)"), null, null, new f2(), 3), aVar);
                                                                                                                                                                                                                                                                                                                            wl.i1 i1Var74 = this.A0;
                                                                                                                                                                                                                                                                                                                            if (i1Var74 != null) {
                                                                                                                                                                                                                                                                                                                                hr.h0 r19 = i1Var74.E0().y(700L, timeUnit).r(vq.b.a());
                                                                                                                                                                                                                                                                                                                                Intrinsics.checkNotNullExpressionValue(r19, "observeOn(...)");
                                                                                                                                                                                                                                                                                                                                or.a.a(or.c.h(r19, null, null, new g2(), 3), aVar);
                                                                                                                                                                                                                                                                                                                                wl.i1 i1Var75 = this.A0;
                                                                                                                                                                                                                                                                                                                                if (i1Var75 != null) {
                                                                                                                                                                                                                                                                                                                                    a44 = an.p.a(i1Var75.q0(), B0(), an.s.f1595a);
                                                                                                                                                                                                                                                                                                                                    Resources x29 = x();
                                                                                                                                                                                                                                                                                                                                    Intrinsics.checkNotNullExpressionValue(x29, "getResources(...)");
                                                                                                                                                                                                                                                                                                                                    or.a.a(or.c.h(l9.a.b(a44, x29), null, null, new i2(), 3), aVar);
                                                                                                                                                                                                                                                                                                                                    wl.i1 i1Var76 = this.A0;
                                                                                                                                                                                                                                                                                                                                    if (i1Var76 != null) {
                                                                                                                                                                                                                                                                                                                                        or.a.a(or.c.h(a0.f.e(i1Var76.W(), "observeOn(...)"), null, null, new j2(), 3), aVar);
                                                                                                                                                                                                                                                                                                                                        wl.i1 i1Var77 = this.A0;
                                                                                                                                                                                                                                                                                                                                        if (i1Var77 != null) {
                                                                                                                                                                                                                                                                                                                                            or.a.a(or.c.h(a0.f.e(i1Var77.Y(), "observeOn(...)"), null, null, new k2(), 3), aVar);
                                                                                                                                                                                                                                                                                                                                            wl.i1 i1Var78 = this.A0;
                                                                                                                                                                                                                                                                                                                                            if (i1Var78 != null) {
                                                                                                                                                                                                                                                                                                                                                or.a.a(or.c.h(a0.f.e(i1Var78.X(), "observeOn(...)"), null, null, new l2(), 3), aVar);
                                                                                                                                                                                                                                                                                                                                                wl.i1 i1Var79 = this.A0;
                                                                                                                                                                                                                                                                                                                                                if (i1Var79 != null) {
                                                                                                                                                                                                                                                                                                                                                    hr.h0 r20 = i1Var79.R().r(vq.b.a());
                                                                                                                                                                                                                                                                                                                                                    Intrinsics.checkNotNullExpressionValue(r20, "observeOn(...)");
                                                                                                                                                                                                                                                                                                                                                    or.a.a(or.c.h(r20, null, null, new m2(), 3), aVar);
                                                                                                                                                                                                                                                                                                                                                    wl.e eVar2 = this.B0;
                                                                                                                                                                                                                                                                                                                                                    if (eVar2 != null) {
                                                                                                                                                                                                                                                                                                                                                        or.a.a(or.c.h(a0.a.h(eVar2.s(), "observeOn(...)"), null, null, new n2(), 3), aVar);
                                                                                                                                                                                                                                                                                                                                                        wl.k kVar = this.C0;
                                                                                                                                                                                                                                                                                                                                                        if (kVar != null) {
                                                                                                                                                                                                                                                                                                                                                            or.a.a(or.c.h(a0.f.e(kVar.s(), "observeOn(...)"), null, null, new o2(), 3), aVar);
                                                                                                                                                                                                                                                                                                                                                            wl.i1 i1Var80 = this.A0;
                                                                                                                                                                                                                                                                                                                                                            if (i1Var80 != null) {
                                                                                                                                                                                                                                                                                                                                                                or.a.a(or.c.h(a0.f.e(i1Var80.o1(), "observeOn(...)"), null, null, new p2(), 3), aVar);
                                                                                                                                                                                                                                                                                                                                                                wl.i1 i1Var81 = this.A0;
                                                                                                                                                                                                                                                                                                                                                                if (i1Var81 != null) {
                                                                                                                                                                                                                                                                                                                                                                    a45 = an.p.a(i1Var81.I0(), B0(), an.s.f1595a);
                                                                                                                                                                                                                                                                                                                                                                    or.a.a(or.c.h(ag.x.e(a45, "observeOn(...)"), null, null, new q2(), 3), aVar);
                                                                                                                                                                                                                                                                                                                                                                    wl.i1 i1Var82 = this.A0;
                                                                                                                                                                                                                                                                                                                                                                    if (i1Var82 != null) {
                                                                                                                                                                                                                                                                                                                                                                        cr.k u18 = i1Var82.B().j().u(new r2());
                                                                                                                                                                                                                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(u18, "subscribe(...)");
                                                                                                                                                                                                                                                                                                                                                                        or.a.a(u18, aVar);
                                                                                                                                                                                                                                                                                                                                                                        wl.i1 i1Var83 = this.A0;
                                                                                                                                                                                                                                                                                                                                                                        if (i1Var83 != null) {
                                                                                                                                                                                                                                                                                                                                                                            or.a.a(or.c.h(a2.p.h(i1Var83.C(), "observeOn(...)"), null, null, new t2(), 3), aVar);
                                                                                                                                                                                                                                                                                                                                                                            mn mnVar2 = this.H0;
                                                                                                                                                                                                                                                                                                                                                                            if (mnVar2 != null) {
                                                                                                                                                                                                                                                                                                                                                                                mnVar2.G.C.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: fo.n0
                                                                                                                                                                                                                                                                                                                                                                                    @Override // android.view.View.OnLayoutChangeListener
                                                                                                                                                                                                                                                                                                                                                                                    public final void onLayoutChange(View view2, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                                                                                                                                                                                                                                                                                                                                                                                        int i18 = t0.f14230b1;
                                                                                                                                                                                                                                                                                                                                                                                        t0 this$0 = t0.this;
                                                                                                                                                                                                                                                                                                                                                                                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                                                                                                                                                                                                                                                                                                                                                                                        wl.i1 i1Var84 = this$0.A0;
                                                                                                                                                                                                                                                                                                                                                                                        if (i1Var84 != null) {
                                                                                                                                                                                                                                                                                                                                                                                            this$0.J0(i1Var84.y());
                                                                                                                                                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                                                                                                                                                            Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                                                                });
                                                                                                                                                                                                                                                                                                                                                                                wl.i1 i1Var84 = this.A0;
                                                                                                                                                                                                                                                                                                                                                                                if (i1Var84 != null) {
                                                                                                                                                                                                                                                                                                                                                                                    or.a.a(or.c.h(a0.f.e(i1Var84.o0(), "observeOn(...)"), null, null, new u2(), 3), aVar);
                                                                                                                                                                                                                                                                                                                                                                                    wl.i1 i1Var85 = this.A0;
                                                                                                                                                                                                                                                                                                                                                                                    if (i1Var85 != null) {
                                                                                                                                                                                                                                                                                                                                                                                        or.a.a(or.c.h(a0.f.e(i1Var85.j0(), "observeOn(...)"), v2.f14331a, null, new w2(), 2), aVar);
                                                                                                                                                                                                                                                                                                                                                                                        wl.i1 i1Var86 = this.A0;
                                                                                                                                                                                                                                                                                                                                                                                        if (i1Var86 != null) {
                                                                                                                                                                                                                                                                                                                                                                                            a46 = an.p.a(i1Var86.e0(), B0(), an.s.f1595a);
                                                                                                                                                                                                                                                                                                                                                                                            or.a.a(or.c.h(ag.x.e(a46, "observeOn(...)"), null, null, new x2(), 3), aVar);
                                                                                                                                                                                                                                                                                                                                                                                            return;
                                                                                                                                                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                                                                                                                                                            Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                                                                    Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                                                                Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                                            Intrinsics.k("binding");
                                                                                                                                                                                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                                        Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                                                                                                                        throw null;
                                                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                                                    Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                                                Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                            Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                        Intrinsics.k("cartAddedBottomSheetDialogViewModel");
                                                                                                                                                                                                                                                                                                                                                        throw null;
                                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                                    Intrinsics.k("bisViewModel");
                                                                                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                                Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                            Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                        Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                                                                                        throw null;
                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                    Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                            Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                        Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                                                                        throw null;
                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                    Intrinsics.k("simpleMessageDialogViewModel");
                                                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                Intrinsics.k("pickupStoreChangeBottomSheetDialogViewModel");
                                                                                                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                            Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                        Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                                                        throw null;
                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                    Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                            Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                        Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                                        throw null;
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                    Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                            Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                        Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                        throw null;
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                    Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                            Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                        Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                        throw null;
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                    Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                        throw null;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                Intrinsics.k("productViewModel");
                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            Intrinsics.k("productViewModel");
                                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        Intrinsics.k("productViewModel");
                                                                                                                                                                                                                        throw null;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    Intrinsics.k("productViewModel");
                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                Intrinsics.k("productViewModel");
                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            Intrinsics.k("productViewModel");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        Intrinsics.k("productViewModel");
                                                                                                                                                                                                        throw null;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    Intrinsics.k("productViewModel");
                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                }
                                                                                                                                                                                                Intrinsics.k("productViewModel");
                                                                                                                                                                                                throw null;
                                                                                                                                                                                            }
                                                                                                                                                                                            Intrinsics.k("productViewModel");
                                                                                                                                                                                            throw null;
                                                                                                                                                                                        }
                                                                                                                                                                                        Intrinsics.k("productViewModel");
                                                                                                                                                                                        throw null;
                                                                                                                                                                                    }
                                                                                                                                                                                    Intrinsics.k("productViewModel");
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                Intrinsics.k("productViewModel");
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            Intrinsics.k("productViewModel");
                                                                                                                                                                            throw null;
                                                                                                                                                                        }
                                                                                                                                                                        Intrinsics.k("productViewModel");
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    Intrinsics.k("productViewModel");
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                Intrinsics.k("productViewModel");
                                                                                                                                                                throw null;
                                                                                                                                                            }
                                                                                                                                                            Intrinsics.k("productViewModel");
                                                                                                                                                            throw null;
                                                                                                                                                        }
                                                                                                                                                        Intrinsics.k("productViewModel");
                                                                                                                                                        throw null;
                                                                                                                                                    }
                                                                                                                                                    Intrinsics.k("productViewModel");
                                                                                                                                                    throw null;
                                                                                                                                                }
                                                                                                                                                Intrinsics.k("productViewModel");
                                                                                                                                                throw null;
                                                                                                                                            }
                                                                                                                                            Intrinsics.k("productViewModel");
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        Intrinsics.k("productViewModel");
                                                                                                                                        throw null;
                                                                                                                                    }
                                                                                                                                    Intrinsics.k("productViewModel");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                Intrinsics.k("productViewModel");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            Intrinsics.k("productViewModel");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        Intrinsics.k("productViewModel");
                                                                                                                        throw null;
                                                                                                                    }
                                                                                                                    Intrinsics.k("productViewModel");
                                                                                                                    throw null;
                                                                                                                }
                                                                                                                Intrinsics.k("productViewModel");
                                                                                                                throw null;
                                                                                                            }
                                                                                                            Intrinsics.k("productViewModel");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        Intrinsics.k("productViewModel");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    Intrinsics.k("productViewModel");
                                                                                                    throw null;
                                                                                                }
                                                                                                Intrinsics.k("productViewModel");
                                                                                                throw null;
                                                                                            }
                                                                                            Intrinsics.k("productViewModel");
                                                                                            throw null;
                                                                                        }
                                                                                        Intrinsics.k("productViewModel");
                                                                                        throw null;
                                                                                    }
                                                                                    Intrinsics.k("productViewModel");
                                                                                    throw null;
                                                                                }
                                                                                Intrinsics.k("productViewModel");
                                                                                throw null;
                                                                            }
                                                                            Intrinsics.k("productViewModel");
                                                                            throw null;
                                                                        }
                                                                        Intrinsics.k("productViewModel");
                                                                        throw null;
                                                                    }
                                                                    Intrinsics.k("productViewModel");
                                                                    throw null;
                                                                }
                                                                Intrinsics.k("bisViewModel");
                                                                throw null;
                                                            }
                                                            Intrinsics.k("productViewModel");
                                                            throw null;
                                                        }
                                                        Intrinsics.k("productViewModel");
                                                        throw null;
                                                    }
                                                    Intrinsics.k("productViewModel");
                                                    throw null;
                                                }
                                                Intrinsics.k("productViewModel");
                                                throw null;
                                            }
                                            Intrinsics.k("productViewModel");
                                            throw null;
                                        }
                                        Intrinsics.k("productViewModel");
                                        throw null;
                                    }
                                    Intrinsics.k("productViewModel");
                                    throw null;
                                }
                                Intrinsics.k("productViewModel");
                                throw null;
                            }
                            Intrinsics.k("productViewModel");
                            throw null;
                        }
                        Intrinsics.k("productViewModel");
                        throw null;
                    }
                    Intrinsics.k("productViewModel");
                    throw null;
                }
                Intrinsics.k("productViewModel");
                throw null;
            }
            Intrinsics.k("networkStateObserver");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @Override // tn.b
    public final void j(int i10) {
        Integer num;
        if (i10 != 1001) {
            if (i10 != 1002) {
                num = null;
            } else {
                num = 15;
            }
        } else {
            num = 13;
        }
        if (num != null) {
            w0().m(this, Integer.valueOf(num.intValue()));
        }
    }

    @Override // wn.a, jj.je0
    @NotNull
    public final String m() {
        return F0();
    }

    @Override // tn.b
    public final void o(int i10) {
        Integer num;
        if (i10 != 1001) {
            if (i10 != 1002) {
                num = null;
            } else {
                num = 16;
            }
        } else {
            num = 14;
        }
        if (num != null) {
            w0().F(this, Integer.valueOf(num.intValue()));
        }
    }

    @Override // wn.a
    @NotNull
    public final String v0() {
        return "Products";
    }

    @Override // wn.a
    public final void y0() {
        hj.j.t(u0(), "header_menu", "click_cart", "pdp", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
    }
}
