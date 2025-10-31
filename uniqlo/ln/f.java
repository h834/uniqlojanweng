package ln;

import an.h2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.PlayerView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.fastretailing.data.navigation.entity.CmsContentType;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.uniqlo.sg.catalogue.R;
import dn.g;
import ek.c0;
import ek.j0;
import ek.k1;
import ek.n0;
import ek.n1;
import ek.o0;
import ek.t;
import ek.v0;
import ek.x;
import ij.a1;
import ij.c1;
import ij.c4;
import ij.d9;
import ij.e1;
import ij.f9;
import ij.l8;
import ij.n5;
import ij.t5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lj.s0;
import lj.z;
import ln.b;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import zr.q;

/* compiled from: ChildCategoryPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class f implements d9.g<ek.n> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final ak.d f22626a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Context f22627b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final OkHttpClient f22628c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final Function0<Unit> f22629d;

    /* renamed from: e, reason: collision with root package name */
    public final int f22630e;

    /* compiled from: ChildCategoryPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class a extends hp.a<d9> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final ek.k f22631d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final ak.d f22632e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final Function0<Unit> f22633f;

        public a(@NotNull ek.k classListCategoryData, @NotNull ak.d categoryViewModel, @NotNull Function0<Unit> callBackIfSubCategory) {
            Intrinsics.checkNotNullParameter(classListCategoryData, "classListCategoryData");
            Intrinsics.checkNotNullParameter(categoryViewModel, "categoryViewModel");
            Intrinsics.checkNotNullParameter(callBackIfSubCategory, "callBackIfSubCategory");
            this.f22631d = classListCategoryData;
            this.f22632e = categoryViewModel;
            this.f22633f = callBackIfSubCategory;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_product_category_item;
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof a;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0095  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0133 A[ORIG_RETURN, RETURN] */
        @Override // hp.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void w(d9 d9Var, int i10) {
            String str;
            Integer num;
            ek.i iVar;
            List<n1> list;
            ek.i iVar2;
            d9 viewBinding = d9Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(new ek.h(false, i10, false, this.f22631d, new t.a(null, null, "blank", "blank", ModuleDescriptor.MODULE_VERSION), 12));
            ak.d dVar = this.f22632e;
            viewBinding.o0(dVar);
            ek.k kVar = this.f22631d;
            boolean z10 = kVar.f13121c;
            List<ek.i> list2 = kVar.f13119a;
            View view = viewBinding.f15082e;
            RecyclerView recyclerView = viewBinding.F;
            ConstraintLayout constraintLayout = viewBinding.E;
            if (z10) {
                gp.e eVar = new gp.e();
                if (kVar.f13123e) {
                    kVar.f13123e = false;
                    kVar.f13124f = true;
                    constraintLayout.startAnimation(AnimationUtils.loadAnimation(view.getContext(), R.anim.slide_in_right));
                }
                recyclerView.setVisibility(8);
                constraintLayout.setVisibility(0);
                Integer num2 = kVar.f13122d;
                if (num2 != null) {
                    int intValue = num2.intValue();
                    if (list2 != null && (iVar2 = list2.get(intValue)) != null) {
                        str = iVar2.f13087c;
                        viewBinding.H.setText(str);
                        RecyclerView recyclerView2 = viewBinding.D;
                        recyclerView2.getContext();
                        recyclerView2.setLayoutManager(new GridLayoutManager(2));
                        recyclerView2.setAdapter(eVar);
                        recyclerView2.setNestedScrollingEnabled(false);
                        this.f22633f.invoke();
                        num = kVar.f13122d;
                        if (num == null) {
                            int intValue2 = num.intValue();
                            if (list2 != null && (iVar = list2.get(intValue2)) != null && (list = iVar.f13091i) != null) {
                                Iterator<T> it = list.iterator();
                                while (it.hasNext()) {
                                    eVar.D(new b(list2.get(intValue2), (n1) it.next(), dVar));
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                str = null;
                viewBinding.H.setText(str);
                RecyclerView recyclerView22 = viewBinding.D;
                recyclerView22.getContext();
                recyclerView22.setLayoutManager(new GridLayoutManager(2));
                recyclerView22.setAdapter(eVar);
                recyclerView22.setNestedScrollingEnabled(false);
                this.f22633f.invoke();
                num = kVar.f13122d;
                if (num == null) {
                }
            } else {
                gp.e eVar2 = new gp.e();
                if (kVar.f13124f) {
                    kVar.f13123e = true;
                    kVar.f13124f = false;
                    Animation loadAnimation = AnimationUtils.loadAnimation(view.getContext(), R.anim.slide_to_right);
                    Animation loadAnimation2 = AnimationUtils.loadAnimation(view.getContext(), R.anim.slide_in_left);
                    constraintLayout.startAnimation(loadAnimation);
                    recyclerView.startAnimation(loadAnimation2);
                }
                constraintLayout.setVisibility(8);
                recyclerView.setVisibility(0);
                recyclerView.getContext();
                recyclerView.setLayoutManager(new GridLayoutManager(2));
                recyclerView.setAdapter(eVar2);
                recyclerView.setNestedScrollingEnabled(false);
                if (list2 != null) {
                    List<ek.i> list3 = list2;
                    ArrayList arrayList = new ArrayList(q.i(list3));
                    Iterator<T> it2 = list3.iterator();
                    while (it2.hasNext()) {
                        eVar2.D(new c((ek.i) it2.next(), dVar, kVar));
                        arrayList.add(Unit.f21786a);
                    }
                }
            }
        }
    }

    /* compiled from: ChildCategoryPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class b extends hp.a<f9> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final n1 f22634d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final ak.d f22635e;

        public b(@NotNull ek.i categoryData, @NotNull n1 subCategoryData, @NotNull ak.d categoryViewModel) {
            Intrinsics.checkNotNullParameter(categoryData, "categoryData");
            Intrinsics.checkNotNullParameter(subCategoryData, "subCategoryData");
            Intrinsics.checkNotNullParameter(categoryViewModel, "categoryViewModel");
            this.f22634d = subCategoryData;
            this.f22635e = categoryViewModel;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_product_category_search;
        }

        @Override // gp.i
        public final boolean r(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (other instanceof b) {
                if (Intrinsics.a(this.f22634d, ((b) other).f22634d)) {
                    return true;
                }
            }
            return false;
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof b;
        }

        @Override // hp.a
        public final void w(f9 f9Var, int i10) {
            String str;
            f9 viewBinding = f9Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            n1 n1Var = this.f22634d;
            viewBinding.n0(new ek.c(new t.a(n1Var.f13147c, n1Var.f13153q, n1Var.f13145a, n1Var.f13146b, 94)));
            viewBinding.p0(this.f22635e);
            viewBinding.F.setText(n1Var.f13147c);
            viewBinding.o0(Boolean.TRUE);
            ImageView image = viewBinding.D;
            Intrinsics.checkNotNullExpressionValue(image, "image");
            v0 v0Var = n1Var.f13149e;
            if (v0Var != null) {
                str = v0Var.f13244c;
            } else {
                str = null;
            }
            z.d(image, str, null, null, null, Integer.valueOf(R.drawable.placeholder_grey_rectangle), false, false, false, null, 4062);
            viewBinding.H();
        }
    }

    /* compiled from: ChildCategoryPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class c extends hp.a<f9> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final ek.i f22636d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final ak.d f22637e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final ek.k f22638f;

        public c(@NotNull ek.i categoryData, @NotNull ak.d viewModel, @NotNull ek.k classListCategoryData) {
            Intrinsics.checkNotNullParameter(categoryData, "categoryData");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(classListCategoryData, "classListCategoryData");
            this.f22636d = categoryData;
            this.f22637e = viewModel;
            this.f22638f = classListCategoryData;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_product_category_search;
        }

        @Override // gp.i
        public final boolean r(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (other instanceof c) {
                if (Intrinsics.a(this.f22636d, ((c) other).f22636d)) {
                    return true;
                }
            }
            return false;
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof c;
        }

        @Override // hp.a
        public final void w(f9 f9Var, int i10) {
            String str;
            f9 viewBinding = f9Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            ek.i iVar = this.f22636d;
            if (Intrinsics.a(iVar.f13094r, CmsContentType.LINK.getKey())) {
                viewBinding.n0(new ek.c(new t.a(iVar.f13087c, iVar.f13095s, iVar.f13085a, iVar.f13086b, 94)));
            } else {
                viewBinding.n0(new ek.h(true, i10, true, this.f22638f, new t.a(null, null, iVar.f13085a, iVar.f13086b, ModuleDescriptor.MODULE_VERSION), 8));
            }
            viewBinding.p0(this.f22637e);
            viewBinding.F.setText(iVar.f13087c);
            viewBinding.o0(Boolean.TRUE);
            ImageView image = viewBinding.D;
            Intrinsics.checkNotNullExpressionValue(image, "image");
            v0 v0Var = iVar.f13090f;
            if (v0Var != null) {
                str = v0Var.f13244c;
            } else {
                str = null;
            }
            z.d(image, str, null, null, null, Integer.valueOf(R.drawable.placeholder_grey_rectangle), false, false, false, null, 4062);
            viewBinding.H();
        }
    }

    /* compiled from: ChildCategoryPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class d extends hp.a<a1> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final x f22639d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final ak.d f22640e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final t f22641f;

        public d(@NotNull x headingData, @NotNull ak.d categoryViewModel, @NotNull t dest) {
            Intrinsics.checkNotNullParameter(headingData, "headingData");
            Intrinsics.checkNotNullParameter(categoryViewModel, "categoryViewModel");
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.f22639d = headingData;
            this.f22640e = categoryViewModel;
            this.f22641f = dest;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_category_header_data;
        }

        @Override // gp.i
        public final boolean r(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return s(other);
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (super.s(other) && (other instanceof d)) {
                if (Intrinsics.a(this.f22639d, ((d) other).f22639d)) {
                    return true;
                }
            }
            return false;
        }

        @Override // hp.a
        public final void w(a1 a1Var, int i10) {
            boolean z10;
            boolean z11;
            a1 viewBinding = a1Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            x xVar = this.f22639d;
            viewBinding.p0(xVar);
            viewBinding.q0(this.f22640e);
            viewBinding.n0(this.f22641f);
            String str = xVar.f13265b;
            boolean z12 = false;
            if (str != null && str.length() != 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                String str2 = xVar.f13266c;
                if (str2 != null && str2.length() != 0) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (!z11) {
                    z12 = true;
                }
            }
            viewBinding.o0(Boolean.valueOf(z12));
        }
    }

    /* compiled from: ChildCategoryPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class e extends hp.a<n5> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final ek.z f22642d;

        public e(@NotNull ek.z horizontalRulerData) {
            Intrinsics.checkNotNullParameter(horizontalRulerData, "horizontalRulerData");
            this.f22642d = horizontalRulerData;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_horizontal_ruler_item;
        }

        @Override // gp.i
        public final boolean r(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return s(other);
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (super.s(other) && (other instanceof e)) {
                if (Intrinsics.a(this.f22642d, ((e) other).f22642d)) {
                    return true;
                }
            }
            return false;
        }

        @Override // hp.a
        public final void w(n5 n5Var, int i10) {
            n5 viewBinding = n5Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f22642d);
        }
    }

    /* compiled from: ChildCategoryPagingItemFactory.kt */
    /* renamed from: ln.f$f, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0300f extends hp.a<c1> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final n0 f22643d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final ak.d f22644e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final Context f22645f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final OkHttpClient f22646g;
        public dn.b h;

        /* renamed from: i, reason: collision with root package name */
        public PlayerView f22647i;

        /* renamed from: j, reason: collision with root package name */
        public final boolean f22648j;

        /* renamed from: k, reason: collision with root package name */
        public boolean f22649k;

        public C0300f(@NotNull n0 linkImagePlusTextData, @NotNull ak.d categoryViewModel, @NotNull Context context, @NotNull OkHttpClient videoOkHttpClient) {
            Intrinsics.checkNotNullParameter(linkImagePlusTextData, "linkImagePlusTextData");
            Intrinsics.checkNotNullParameter(categoryViewModel, "categoryViewModel");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
            this.f22643d = linkImagePlusTextData;
            this.f22644e = categoryViewModel;
            this.f22645f = context;
            this.f22646g = videoOkHttpClient;
            dn.g gVar = dn.g.f12149c;
            this.f22648j = g.a.a();
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_category_image_plus_text;
        }

        @Override // gp.i
        public final boolean r(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return s(other);
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (super.s(other) && (other instanceof C0300f)) {
                if (Intrinsics.a(this.f22643d, ((C0300f) other).f22643d)) {
                    return true;
                }
            }
            return false;
        }

        @Override // gp.i
        public final void t(gp.h hVar) {
            hp.b viewHolder = (hp.b) hVar;
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            this.f22649k = true;
        }

        @Override // gp.i
        public final void u(gp.h hVar) {
            hp.b viewHolder = (hp.b) hVar;
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            this.f22649k = false;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x006d  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x007b  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x007e  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x0070  */
        @Override // hp.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void w(c1 c1Var, int i10) {
            FlexboxLayoutManager.b bVar;
            boolean z10;
            v0 v0Var;
            String str;
            String str2;
            boolean z11;
            ImageView bannerImage;
            boolean z12;
            String str3;
            Boolean bool;
            dn.b bVar2;
            String str4;
            boolean z13;
            String str5;
            boolean z14;
            c1 viewBinding = c1Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            View view = viewBinding.f15082e;
            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof FlexboxLayoutManager.b) {
                bVar = (FlexboxLayoutManager.b) layoutParams;
            } else {
                bVar = null;
            }
            if (bVar != null) {
                bVar.f8367f = 0.0f;
                bVar.f8368i = 0;
            }
            n0 n0Var = this.f22643d;
            viewBinding.n0(new ek.c(new t.a(n0Var.f13138d.f13103a, n0Var.f13137c, n0Var.f13135a, n0Var.f13136b, 94)));
            j0 j0Var = n0Var.f13138d;
            viewBinding.r0(j0Var);
            viewBinding.s0(this.f22644e);
            viewBinding.p0(Boolean.TRUE);
            v0 v0Var2 = j0Var.f13106d;
            if (v0Var2 != null && (str5 = v0Var2.f13247f) != null) {
                if (str5.length() > 0) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (z14) {
                    z10 = true;
                    v0Var = j0Var.f13106d;
                    if (!z10) {
                        str = v0Var.f13248i;
                    } else if (v0Var != null) {
                        str = v0Var.f13244c;
                    } else {
                        str = null;
                    }
                    viewBinding.o0(str);
                    if (v0Var == null) {
                        str2 = v0Var.f13247f;
                    } else {
                        str2 = null;
                    }
                    if (str2 == null && str2.length() != 0) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    bannerImage = viewBinding.D;
                    if (z11 && !j0Var.f13108f.f12155c) {
                        if (v0Var != null && (str4 = v0Var.f13247f) != null) {
                            if (str4.length() > 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                z12 = true;
                                if (!z12 && this.f22648j) {
                                    Intrinsics.checkNotNullExpressionValue(bannerImage, "bannerImage");
                                    s0.g(bannerImage);
                                    Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
                                    Context context = this.f22645f;
                                    this.f22647i = new PlayerView(context, null);
                                    ConstraintLayout.b bVar3 = new ConstraintLayout.b(context.getResources().getDimensionPixelSize(R.dimen.home_styling_image_width), context.getResources().getDimensionPixelSize(R.dimen.home_styling_image_width));
                                    PlayerView playerView = this.f22647i;
                                    if (playerView != null) {
                                        playerView.setLayoutParams(bVar3);
                                    }
                                    PlayerView playerView2 = this.f22647i;
                                    if (playerView2 != null) {
                                        playerView2.setUseController(false);
                                    }
                                    PlayerView playerView3 = this.f22647i;
                                    if (playerView3 != null) {
                                        playerView3.setShowBuffering(1);
                                    }
                                    PlayerView playerView4 = this.f22647i;
                                    if (playerView4 != null) {
                                        playerView4.setShutterBackgroundColor(j0.a.getColor(context, R.color.tertiary_gray_050));
                                    }
                                    viewBinding.F.addView(this.f22647i);
                                    PlayerView playerView5 = this.f22647i;
                                    if (playerView5 != null) {
                                        playerView5.setId(View.generateViewId());
                                    }
                                    bVar3.f2840t = 0;
                                    bVar3.f2820i = 0;
                                    PlayerView playerView6 = this.f22647i;
                                    if (playerView6 != null) {
                                        playerView6.setLayoutParams(bVar3);
                                    }
                                    PlayerView playerView7 = this.f22647i;
                                    if (playerView7 != null) {
                                        Intrinsics.checkNotNullExpressionValue(bannerImage, "bannerImage");
                                        h2.b(bannerImage, playerView7);
                                    }
                                    dn.b bVar4 = new dn.b(context, this.f22646g);
                                    this.h = bVar4;
                                    bVar4.d();
                                    if (v0Var != null && (str3 = v0Var.f13247f) != null && (bool = v0Var.f13251r) != null) {
                                        boolean booleanValue = bool.booleanValue();
                                        PlayerView playerView8 = this.f22647i;
                                        if (playerView8 != null && (bVar2 = this.h) != null) {
                                            dn.b.a(bVar2, playerView8, str3, j0Var.f13108f, booleanValue, true, new ln.g(this, viewBinding), null, false, 192);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                y(viewBinding);
                                return;
                            }
                        }
                        z12 = false;
                        if (!z12) {
                        }
                        y(viewBinding);
                        return;
                    }
                    Intrinsics.checkNotNullExpressionValue(bannerImage, "bannerImage");
                    s0.i(bannerImage);
                }
            }
            z10 = false;
            v0Var = j0Var.f13106d;
            if (!z10) {
            }
            viewBinding.o0(str);
            if (v0Var == null) {
            }
            if (str2 == null) {
            }
            z11 = true;
            bannerImage = viewBinding.D;
            if (z11) {
            }
            Intrinsics.checkNotNullExpressionValue(bannerImage, "bannerImage");
            s0.i(bannerImage);
        }

        public final void y(c1 c1Var) {
            String str;
            ImageView bannerImage = c1Var.D;
            Intrinsics.checkNotNullExpressionValue(bannerImage, "bannerImage");
            s0.i(bannerImage);
            PlayerView playerView = this.f22647i;
            if (playerView != null) {
                s0.h(playerView);
            }
            v0 v0Var = this.f22643d.f13138d.f13106d;
            if (v0Var != null) {
                str = v0Var.f13248i;
            } else {
                str = null;
            }
            c1Var.o0(str);
        }
    }

    /* compiled from: ChildCategoryPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class h extends hp.a<e1> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final o0 f22654d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final ak.d f22655e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final t f22656f;

        public h(@NotNull o0 linkTextData, @NotNull ak.d categoryViewModel, @NotNull t dest) {
            Intrinsics.checkNotNullParameter(linkTextData, "linkTextData");
            Intrinsics.checkNotNullParameter(categoryViewModel, "categoryViewModel");
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.f22654d = linkTextData;
            this.f22655e = categoryViewModel;
            this.f22656f = dest;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_category_link_list;
        }

        @Override // gp.i
        public final boolean r(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return s(other);
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (super.s(other) && (other instanceof h)) {
                if (Intrinsics.a(this.f22654d, ((h) other).f22654d)) {
                    return true;
                }
            }
            return false;
        }

        @Override // hp.a
        public final void w(e1 e1Var, int i10) {
            e1 viewBinding = e1Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.o0(this.f22654d);
            viewBinding.p0(this.f22655e);
            viewBinding.n0(this.f22656f);
        }
    }

    /* compiled from: ChildCategoryPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class i extends hp.a<l8> {
        @Override // gp.i
        public final int e() {
            return R.layout.cell_no_item_data;
        }

        @Override // gp.i
        public final boolean r(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return s(other);
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (super.s(other) && (other instanceof i)) {
                return true;
            }
            return false;
        }

        @Override // hp.a
        public final void w(l8 l8Var, int i10) {
            l8 viewBinding = l8Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        }
    }

    /* compiled from: ChildCategoryPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class j extends hp.a<c4> {

        /* renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int f22657f = 0;

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final k1 f22658d;

        /* renamed from: e, reason: collision with root package name */
        public final zl.c f22659e;

        public j(@NotNull k1 spacerData, zl.c cVar) {
            Intrinsics.checkNotNullParameter(spacerData, "spacerData");
            this.f22658d = spacerData;
            this.f22659e = cVar;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_home_gap;
        }

        @Override // gp.i
        public final boolean r(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return s(other);
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (super.s(other) && (other instanceof j)) {
                if (Intrinsics.a(this.f22658d, ((j) other).f22658d)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
        @Override // hp.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void w(c4 c4Var, int i10) {
            boolean z10;
            h1.n nVar;
            c4 viewBinding = c4Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.C.getLayoutParams().height = viewBinding.f15082e.getResources().getDimensionPixelOffset(this.f22658d.f13127a.getDimen());
            zl.c cVar = this.f22659e;
            if (cVar != null && (nVar = cVar.W0) != null) {
                Intrinsics.checkNotNullParameter(nVar, "<this>");
                if (!nVar.f15069b) {
                    z10 = true;
                    if (!z10) {
                        viewBinding.C.post(new s1.a(22, viewBinding, this));
                        return;
                    }
                    return;
                }
            }
            z10 = false;
            if (!z10) {
            }
        }
    }

    public f(int i10, @NotNull ak.d categoryViewModel, @NotNull Context context, @NotNull OkHttpClient videoOkHttpClient, @NotNull b.a callBackIfSubCategory) {
        Intrinsics.checkNotNullParameter(categoryViewModel, "categoryViewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
        Intrinsics.checkNotNullParameter(callBackIfSubCategory, "callBackIfSubCategory");
        this.f22626a = categoryViewModel;
        this.f22627b = context;
        this.f22628c = videoOkHttpClient;
        this.f22629d = callBackIfSubCategory;
        this.f22630e = i10;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> a() {
        return new ep.c();
    }

    @Override // d9.g
    public final gp.i<?> b() {
        return null;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> c(@NotNull d9.k status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new d9.b(R.layout.cell_product_category_search_failure, 1);
    }

    @Override // d9.g
    public final int d() {
        return this.f22630e;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> e() {
        return new d9.b(R.layout.cell_loading_now, 1);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> f() {
        return new d9.a(R.layout.cell_product_placeholder, this.f22630e);
    }

    @Override // d9.g
    public final gp.i g(ek.n nVar) {
        gp.i dVar;
        ek.n content = nVar;
        Intrinsics.checkNotNullParameter(content, "content");
        ek.o oVar = content.f13133a;
        boolean z10 = oVar instanceof ek.k;
        ak.d dVar2 = this.f22626a;
        if (z10) {
            return new a((ek.k) oVar, dVar2, this.f22629d);
        }
        if (oVar instanceof ek.z) {
            return new e((ek.z) oVar);
        }
        boolean z11 = oVar instanceof o0;
        List<? extends t> list = content.f13134b;
        if (z11) {
            dVar = new h((o0) oVar, dVar2, list.get(0));
        } else if (oVar instanceof x) {
            dVar = new d((x) oVar, dVar2, list.get(0));
        } else {
            if (oVar instanceof c0) {
                return new g((c0) oVar, dVar2, this.f22627b, this.f22628c);
            }
            if (oVar instanceof k1) {
                return new j((k1) oVar, null);
            }
            return new i();
        }
        return dVar;
    }

    /* compiled from: ChildCategoryPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class g extends hp.a<t5> implements sn.o {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final c0 f22650d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final ak.d f22651e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final Context f22652f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final OkHttpClient f22653g;

        @NotNull
        public final gp.e<gp.h> h;

        public g(@NotNull c0 imagePlusTextCollectionData, @NotNull ak.d viewModel, @NotNull Context context, @NotNull OkHttpClient videoOkHttpClient) {
            Intrinsics.checkNotNullParameter(imagePlusTextCollectionData, "imagePlusTextCollectionData");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
            this.f22650d = imagePlusTextCollectionData;
            this.f22651e = viewModel;
            this.f22652f = context;
            this.f22653g = videoOkHttpClient;
            this.h = new gp.e<>();
        }

        @Override // sn.o
        public final void a() {
            C0300f c0300f;
            gp.e<gp.h> eVar = this.h;
            int m4 = eVar.m();
            for (int i10 = 0; i10 < m4; i10++) {
                gp.i I = eVar.I(i10);
                if (I instanceof C0300f) {
                    c0300f = (C0300f) I;
                } else {
                    c0300f = null;
                }
                if (c0300f != null) {
                    dn.b bVar = c0300f.h;
                    if (bVar != null) {
                        bVar.b();
                    }
                    c0300f.h = null;
                    PlayerView playerView = c0300f.f22647i;
                    if (playerView != null) {
                        playerView.getPlayer();
                    }
                }
            }
        }

        @Override // sn.o
        public final void b() {
            y(false);
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_image_plus_text_collection;
        }

        @Override // sn.o
        public final void f() {
            y(true);
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof a;
        }

        @Override // hp.a
        public final void w(t5 t5Var, int i10) {
            t5 viewBinding = t5Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            RecyclerView recyclerView = viewBinding.C;
            Context context = this.f22652f;
            FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(context);
            flexboxLayoutManager.f1(0);
            flexboxLayoutManager.g1(0);
            if (flexboxLayoutManager.f8358z != 0) {
                flexboxLayoutManager.f8358z = 0;
                flexboxLayoutManager.z0();
            }
            recyclerView.setLayoutManager(flexboxLayoutManager);
            gp.e<gp.h> eVar = this.h;
            recyclerView.setAdapter(eVar);
            recyclerView.setHasFixedSize(false);
            recyclerView.setNestedScrollingEnabled(false);
            recyclerView.setOnFlingListener(null);
            recyclerView.f5503y.add(new ln.h(this));
            eVar.F();
            List<ek.o> list = this.f22650d.f13030a;
            if (list != null) {
                for (ek.o oVar : list) {
                    if (oVar instanceof n0) {
                        eVar.D(new C0300f((n0) oVar, this.f22651e, context, this.f22653g));
                    }
                }
            }
            viewBinding.C.setVisibility(0);
        }

        public final void y(boolean z10) {
            C0300f c0300f;
            gp.e<gp.h> eVar = this.h;
            int m4 = eVar.m();
            for (int i10 = 0; i10 < m4; i10++) {
                gp.i I = eVar.I(i10);
                if (I instanceof C0300f) {
                    c0300f = (C0300f) I;
                } else {
                    c0300f = null;
                }
                if (c0300f != null) {
                    if (z10 && c0300f.f22649k) {
                        dn.b bVar = c0300f.h;
                        if (bVar != null) {
                            bVar.d();
                        }
                    } else {
                        dn.b bVar2 = c0300f.h;
                        if (bVar2 != null) {
                            bVar2.c();
                        }
                    }
                }
            }
        }

        @Override // sn.o
        public final void c(boolean z10) {
        }
    }
}
