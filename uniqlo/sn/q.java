package sn;

import an.h2;
import android.content.Context;
import android.graphics.Point;
import android.os.CountDownTimer;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.databinding.DataBinderMapperImpl;
import androidx.media3.ui.PlayerView;
import androidx.viewpager2.widget.ViewPager2;
import com.uniqlo.ja.catalogue.util.shiftindicator.HomeDotsIndicator;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.sg.catalogue.R;
import dn.g;
import ij.sq;
import ij.up;
import ij.uq;
import ij.wp;
import ij.wq;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lj.o0;
import lj.s0;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import rk.u0;
import sk.b1;
import sk.i2;
import sk.j2;
import sk.k0;
import sk.q0;
import sk.r0;
import sk.z;
import sk.z0;
import sn.m;

/* compiled from: VerticalScollView.kt */
/* loaded from: classes2.dex */
public final class q extends m.b<wp> implements o {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public static final HashMap<Integer, Integer> f31269p = new HashMap<>();

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final z0 f31270e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final Context f31271f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final u0 f31272g;

    @NotNull
    public final rk.d h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final xq.a f31273i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final OkHttpClient f31274j;

    /* renamed from: k, reason: collision with root package name */
    public final Function0<Unit> f31275k;

    /* renamed from: l, reason: collision with root package name */
    public final Function0<Unit> f31276l;

    /* renamed from: m, reason: collision with root package name */
    public s f31277m;

    /* renamed from: n, reason: collision with root package name */
    public b f31278n;

    /* renamed from: o, reason: collision with root package name */
    public wp f31279o;

    /* compiled from: VerticalScollView.kt */
    /* loaded from: classes2.dex */
    public static final class a extends hp.a<up> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final r0 f31280d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final Context f31281e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final OkHttpClient f31282f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final u0 f31283g;
        public dn.b h;

        /* renamed from: i, reason: collision with root package name */
        public boolean f31284i;

        /* renamed from: j, reason: collision with root package name */
        public boolean f31285j;

        /* renamed from: k, reason: collision with root package name */
        public boolean f31286k;

        /* compiled from: VerticalScollView.kt */
        /* renamed from: sn.q$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public /* synthetic */ class C0435a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f31287a;

            static {
                int[] iArr = new int[q0.values().length];
                try {
                    iArr[q0.SUBCATEGORY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[q0.WITH_PRICE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[q0.WITH_DUAL_PRICE_ORIGINAL.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[q0.DEFAULT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f31287a = iArr;
            }
        }

        public a(@NotNull r0 data, @NotNull Context context, @NotNull OkHttpClient videoOkHttpClient, @NotNull u0 homeViewModel) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
            Intrinsics.checkNotNullParameter(homeViewModel, "homeViewModel");
            this.f31280d = data;
            this.f31281e = context;
            this.f31282f = videoOkHttpClient;
            this.f31283g = homeViewModel;
            dn.g gVar = dn.g.f12149c;
            this.f31285j = g.a.a();
        }

        public static void A(up upVar, String str) {
            d7.e z10 = new d7.e().f(n6.l.f24181a).z(false);
            Intrinsics.checkNotNullExpressionValue(z10, "skipMemoryCache(...)");
            lj.w e10 = lj.h.e(upVar.f15082e.getContext());
            e10.v(z10);
            e10.p(str).i(R.drawable.ic_noimage).t(R.drawable.placeholder_grey_rectangle).J(upVar.D);
        }

        public final void B() {
            if (this.f31284i && this.f31286k) {
                dn.b bVar = this.h;
                if (bVar != null) {
                    bVar.d();
                    return;
                }
                return;
            }
            dn.b bVar2 = this.h;
            if (bVar2 != null) {
                bVar2.c();
            }
        }

        @Override // gp.i
        public final int e() {
            return R.layout.home_media_banner_pager_item;
        }

        @Override // gp.i
        public final void t(gp.h hVar) {
            hp.b viewHolder = (hp.b) hVar;
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            this.f31286k = true;
            B();
        }

        @Override // gp.i
        public final void u(gp.h hVar) {
            hp.b viewHolder = (hp.b) hVar;
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            this.f31286k = false;
            B();
        }

        @Override // gp.i
        public final void v(gp.h hVar) {
            hp.b viewHolder = (hp.b) hVar;
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            super.v(viewHolder);
            dn.b bVar = this.h;
            if (bVar != null) {
                bVar.b();
            }
            this.h = null;
        }

        @Override // hp.a
        public final void w(up upVar, int i10) {
            int i11;
            k0 k0Var;
            k0 k0Var2;
            k0 k0Var3;
            k0 k0Var4;
            String str;
            boolean z10;
            boolean z11;
            up viewBinding = upVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            u0 u0Var = this.f31283g;
            viewBinding.o0(u0Var);
            r0 r0Var = this.f31280d;
            viewBinding.n0(r0Var);
            i2 i2Var = r0Var.f31051a;
            if (i2Var != null) {
                b1 b1Var = i2Var.f30966a;
                boolean z12 = b1Var instanceof z;
                if (z12) {
                    str = ((z) b1Var).f31141a;
                } else if (!(b1Var instanceof j2)) {
                    str = "";
                } else {
                    str = ((j2) b1Var).f30990a;
                }
                A(viewBinding, str);
                ImageView imageView = viewBinding.D;
                PlayerView videoView = viewBinding.E;
                if (!z12 && (!((z10 = b1Var instanceof j2)) || !((j2) b1Var).h.f12155c)) {
                    if (z10) {
                        j2 j2Var = (j2) b1Var;
                        if (j2Var.f30990a.length() == 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11 && this.f31285j) {
                            Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
                            Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
                            h2.b(imageView, videoView);
                        } else {
                            z(viewBinding);
                        }
                        dn.b bVar = new dn.b(this.f31281e, this.f31282f);
                        this.h = bVar;
                        String str2 = j2Var.f30991b;
                        dn.h hVar = j2Var.h;
                        boolean z13 = j2Var.f30993d;
                        r rVar = new r(this, viewBinding, i2Var);
                        Intrinsics.c(videoView);
                        dn.b.a(bVar, videoView, str2, hVar, z13, false, rVar, null, true, 64);
                    }
                } else {
                    Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
                    s0.i(imageView);
                    Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
                    s0.g(videoView);
                }
            }
            FrameLayout frameLayout = viewBinding.C;
            frameLayout.removeAllViews();
            q0 q0Var = r0Var.f31064o;
            if (q0Var == null) {
                i11 = -1;
            } else {
                i11 = C0435a.f31287a[q0Var.ordinal()];
            }
            if (i11 != 1) {
                List<k0> list = r0Var.f31063n;
                sk.m mVar = r0Var.f31065p;
                if (i11 != 2 && i11 != 3) {
                    if (i11 == 4) {
                        LayoutInflater from = LayoutInflater.from(frameLayout.getContext());
                        int i12 = uq.Q;
                        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
                        uq uqVar = (uq) h1.v.Y(from, R.layout.layout_media_banner_er_default, frameLayout, true, null);
                        uqVar.u0(u0Var);
                        uqVar.q0(r0Var);
                        uqVar.p0(mVar);
                        uqVar.r0("");
                        uqVar.s0("");
                        uqVar.t0(Integer.valueOf(y()));
                        if (list != null && (k0Var4 = (k0) zr.z.w(0, list)) != null) {
                            uqVar.r0(k0Var4.f30999a);
                            uqVar.n0(k0Var4.f31000b);
                        }
                        if (list != null && (k0Var3 = (k0) zr.z.w(1, list)) != null) {
                            uqVar.s0(k0Var3.f30999a);
                            uqVar.o0(k0Var3.f31000b);
                            return;
                        }
                        return;
                    }
                    return;
                }
                LayoutInflater from2 = LayoutInflater.from(frameLayout.getContext());
                int i13 = sq.U;
                DataBinderMapperImpl dataBinderMapperImpl2 = h1.g.f15062a;
                sq sqVar = (sq) h1.v.Y(from2, R.layout.layout_media_banner, frameLayout, true, null);
                sqVar.v0(u0Var);
                sqVar.r0(r0Var);
                sqVar.p0(mVar);
                sqVar.s0("");
                sqVar.t0("");
                String str3 = r0Var.f31054d;
                sqVar.q0(Boolean.valueOf(o0.f(str3)));
                sqVar.u0(Integer.valueOf(y()));
                PriceView priceView = sqVar.I;
                priceView.f(str3, r0Var.f31057g);
                if (r0Var.f31067r == sk.n.RIGHT) {
                    priceView.b();
                }
                if (list != null && (k0Var2 = (k0) zr.z.w(0, list)) != null) {
                    sqVar.s0(k0Var2.f30999a);
                    sqVar.n0(k0Var2.f31000b);
                }
                if (list != null && (k0Var = (k0) zr.z.w(1, list)) != null) {
                    sqVar.t0(k0Var.f30999a);
                    sqVar.o0(k0Var.f31000b);
                    return;
                }
                return;
            }
            LayoutInflater from3 = LayoutInflater.from(frameLayout.getContext());
            int i14 = wq.H;
            DataBinderMapperImpl dataBinderMapperImpl3 = h1.g.f15062a;
            wq wqVar = (wq) h1.v.Y(from3, R.layout.layout_media_banner_er_subcategory, frameLayout, true, null);
            wqVar.n0(r0Var);
            wqVar.o0(Integer.valueOf(y()));
        }

        public final int y() {
            WindowManager windowManager;
            boolean z10;
            Context context = this.f31281e;
            int identifier = context.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
            if (identifier > 0) {
                Object systemService = context.getSystemService("window");
                Display display = null;
                if (systemService instanceof WindowManager) {
                    windowManager = (WindowManager) systemService;
                } else {
                    windowManager = null;
                }
                if (windowManager != null) {
                    display = windowManager.getDefaultDisplay();
                }
                Point point = new Point();
                Point point2 = new Point();
                if (display != null) {
                    display.getSize(point);
                }
                if (display != null) {
                    display.getRealSize(point2);
                }
                if (point2.y != point.y) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    return context.getResources().getDimensionPixelSize(identifier);
                }
            }
            return 0;
        }

        public final void z(up upVar) {
            b1 b1Var;
            ImageView imageView = upVar.D;
            Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
            s0.i(imageView);
            PlayerView videoView = upVar.E;
            Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
            s0.h(videoView);
            i2 i2Var = this.f31280d.f31051a;
            if (i2Var != null) {
                b1Var = i2Var.f30966a;
            } else {
                b1Var = null;
            }
            if (b1Var instanceof j2) {
                A(upVar, ((j2) b1Var).f30990a);
            }
        }
    }

    /* compiled from: VerticalScollView.kt */
    /* loaded from: classes2.dex */
    public static final class b extends CountDownTimer {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f31288a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ q f31289b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10, q qVar, long j10) {
            super(j10, 100L);
            this.f31288a = i10;
            this.f31289b = qVar;
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            q qVar = this.f31289b;
            wp wpVar = qVar.f31279o;
            if (wpVar != null) {
                ViewPager2 viewPager2 = wpVar.F;
                int currentItem = viewPager2.getCurrentItem();
                gp.e<?> eVar = qVar.f31270e.f31148d;
                Intrinsics.d(eVar, "null cannot be cast to non-null type com.xwray.groupie.GroupAdapter<*>");
                if (currentItem == eVar.m() - 1) {
                    viewPager2.c(0, false);
                    return;
                } else {
                    viewPager2.c(viewPager2.getCurrentItem() + 1, true);
                    return;
                }
            }
            Intrinsics.k("binding");
            throw null;
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j10) {
            long j11 = 100;
            int i10 = (int) (j11 - ((j10 * j11) / this.f31288a));
            wp wpVar = this.f31289b.f31279o;
            if (wpVar != null) {
                wpVar.D.setProgress(i10);
            } else {
                Intrinsics.k("binding");
                throw null;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(@NotNull z0 data, @NotNull Context context, @NotNull u0 viewModel, @NotNull rk.d bottomNavigationViewModel, @NotNull xq.a disposables, @NotNull OkHttpClient videoOkHttpClient, String str) {
        super(str);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(bottomNavigationViewModel, "bottomNavigationViewModel");
        Intrinsics.checkNotNullParameter(disposables, "disposables");
        Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
        this.f31270e = data;
        this.f31271f = context;
        this.f31272g = viewModel;
        this.h = bottomNavigationViewModel;
        this.f31273i = disposables;
        this.f31274j = videoOkHttpClient;
        this.f31275k = null;
        this.f31276l = null;
    }

    public final void A() {
        b bVar = this.f31278n;
        if (bVar != null) {
            bVar.cancel();
        }
        sk.e eVar = this.f31270e.f31147c;
        if (eVar != null) {
            int i10 = eVar.f30904b;
            b bVar2 = new b(i10, this, i10);
            this.f31278n = bVar2;
            bVar2.start();
        }
    }

    public final void B() {
        if (!z()) {
            return;
        }
        if (this.f31272g.f29834d0) {
            wp wpVar = this.f31279o;
            if (wpVar != null) {
                wpVar.E.setImageResource(R.drawable.ic_pause);
                Function0<Unit> function0 = this.f31276l;
                if (function0 == null) {
                    A();
                    return;
                } else {
                    function0.invoke();
                    return;
                }
            }
            Intrinsics.k("binding");
            throw null;
        }
        wp wpVar2 = this.f31279o;
        if (wpVar2 != null) {
            wpVar2.E.setImageResource(R.drawable.ic_play);
            wp wpVar3 = this.f31279o;
            if (wpVar3 != null) {
                wpVar3.D.setProgress(100);
                Function0<Unit> function02 = this.f31275k;
                if (function02 == null) {
                    b bVar = this.f31278n;
                    if (bVar != null) {
                        bVar.cancel();
                        return;
                    }
                    return;
                }
                function02.invoke();
                return;
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @Override // sn.o
    public final void a() {
        a aVar;
        gp.e<?> eVar = this.f31270e.f31148d;
        if (eVar != null) {
            int m4 = eVar.m();
            for (int i10 = 0; i10 < m4; i10++) {
                gp.i I = eVar.I(i10);
                if (I instanceof a) {
                    aVar = (a) I;
                } else {
                    aVar = null;
                }
                if (aVar != null) {
                    dn.b bVar = aVar.h;
                    if (bVar != null) {
                        bVar.b();
                    }
                    aVar.h = null;
                }
            }
        }
    }

    @Override // sn.o
    public final void b() {
        y(false);
    }

    @Override // sn.o
    public final void c(boolean z10) {
        a aVar;
        gp.e<?> eVar = this.f31270e.f31148d;
        if (eVar != null) {
            int m4 = eVar.m();
            for (int i10 = 0; i10 < m4; i10++) {
                gp.i I = eVar.I(i10);
                if (I instanceof a) {
                    aVar = (a) I;
                } else {
                    aVar = null;
                }
                if (aVar != null) {
                    aVar.f31285j = z10;
                    aVar.f31284i = z10;
                    aVar.B();
                }
            }
            eVar.p();
        }
    }

    @Override // gp.i
    public final int e() {
        return R.layout.home_media_banner_vertical_pager;
    }

    @Override // sn.o
    public final void f() {
        if (this.f31270e.f31150f) {
            y(true);
        }
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return s(other);
    }

    @Override // sn.m.b, gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (super.s(other) && (other instanceof q)) {
            if (Intrinsics.a(this.f31270e, ((q) other).f31270e)) {
                return true;
            }
        }
        return false;
    }

    @Override // gp.i
    public final void t(gp.h hVar) {
        hp.b viewHolder = (hp.b) hVar;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.f31270e.f31150f = true;
        y(true);
        s sVar = this.f31277m;
        if (sVar != null) {
            T t7 = viewHolder.f16134x;
            ((wp) t7).F.e(sVar);
            ((wp) t7).F.a(sVar);
        }
    }

    @Override // gp.i
    public final void u(gp.h hVar) {
        hp.b viewHolder = (hp.b) hVar;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.f31270e.f31150f = false;
        y(false);
        b bVar = this.f31278n;
        if (bVar != null) {
            bVar.cancel();
        }
        s sVar = this.f31277m;
        if (sVar != null) {
            ((wp) viewHolder.f16134x).F.e(sVar);
        }
    }

    @Override // gp.i
    public final void v(gp.h hVar) {
        hp.b viewHolder = (hp.b) hVar;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        super.v(viewHolder);
        a();
        b bVar = this.f31278n;
        if (bVar != null) {
            bVar.cancel();
        }
    }

    @Override // hp.a
    public final void w(h1.v vVar, int i10) {
        boolean z10;
        wp viewBinding = (wp) vVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        u0 u0Var = this.f31272g;
        viewBinding.n0(u0Var);
        this.f31279o = viewBinding;
        gp.e<?> eVar = new gp.e<>();
        z0 z0Var = this.f31270e;
        z0Var.f31148d = eVar;
        p pVar = new p(0, this, viewBinding);
        ImageView swipeControl = viewBinding.E;
        swipeControl.setOnClickListener(pVar);
        gp.e<?> eVar2 = z0Var.f31148d;
        ViewPager2 viewPager = viewBinding.F;
        viewPager.setAdapter(eVar2);
        int i11 = 1;
        viewPager.setNestedScrollingEnabled(true);
        Intrinsics.checkNotNullExpressionValue(viewPager, "viewPager");
        HomeDotsIndicator dotsIndicator = viewBinding.C;
        dotsIndicator.setViewPager2(viewPager);
        s sVar = new s(this, viewBinding);
        this.f31277m = sVar;
        viewPager.a(sVar);
        ProgressBar progressBar = viewBinding.D;
        Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
        s0.g(progressBar);
        Intrinsics.checkNotNullExpressionValue(swipeControl, "swipeControl");
        s0.g(swipeControl);
        List<r0> list = z0Var.f31145a;
        List<r0> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10 && list.size() != 1) {
            Intrinsics.checkNotNullExpressionValue(dotsIndicator, "dotsIndicator");
            s0.i(dotsIndicator);
        } else {
            Intrinsics.checkNotNullExpressionValue(dotsIndicator, "dotsIndicator");
            s0.g(dotsIndicator);
        }
        int size = list.size();
        OkHttpClient okHttpClient = this.f31274j;
        Context context = this.f31271f;
        if (size == 1) {
            gp.e<?> eVar3 = z0Var.f31148d;
            if (eVar3 != null) {
                eVar3.D(new a(list.get(0), context, okHttpClient, u0Var));
            }
        } else if (size > 1) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(list.get(list.size() - 1));
            Iterator<r0> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            arrayList.add(list.get(0));
            int size2 = arrayList.size();
            for (int i12 = 0; i12 < size2; i12++) {
                r0 r0Var = (r0) arrayList.get(i12);
                gp.e<?> eVar4 = z0Var.f31148d;
                if (eVar4 != null) {
                    eVar4.D(new a(r0Var, context, okHttpClient, u0Var));
                }
            }
        }
        Integer num = f31269p.get(Integer.valueOf(z0Var.f31146b));
        if (num == null) {
            if (size <= 1) {
                i11 = 0;
            }
            num = Integer.valueOf(i11);
        }
        viewPager.c(num.intValue(), false);
        z0Var.f31150f = false;
        or.a.a(or.c.h(a0.f.e(this.h.f29743i, "observeOn(...)"), null, null, new t(this, size, viewBinding), 3), this.f31273i);
    }

    public final void y(boolean z10) {
        a aVar;
        gp.e<?> eVar = this.f31270e.f31148d;
        if (eVar != null) {
            int m4 = eVar.m();
            for (int i10 = 0; i10 < m4; i10++) {
                gp.i I = eVar.I(i10);
                if (I instanceof a) {
                    aVar = (a) I;
                } else {
                    aVar = null;
                }
                if (aVar != null) {
                    aVar.f31284i = z10;
                    aVar.B();
                }
            }
        }
    }

    public final boolean z() {
        boolean z10;
        boolean z11;
        z0 z0Var = this.f31270e;
        List<r0> list = z0Var.f31145a;
        if (list != null && !list.isEmpty()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10 || z0Var.f31145a.size() == 1) {
            return false;
        }
        sk.e eVar = z0Var.f31147c;
        if (eVar != null && !eVar.f30903a) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            return false;
        }
        return true;
    }
}
