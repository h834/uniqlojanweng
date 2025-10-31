package lj;

import a7.l;
import android.app.Activity;
import android.app.FragmentManager;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.load.engine.GlideException;
import com.uniqlo.sg.catalogue.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImageViewExt.kt */
/* loaded from: classes2.dex */
public final class z {

    /* compiled from: ImageViewExt.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22543a;

        static {
            int[] iArr = new int[m0.values().length];
            try {
                iArr[m0.MAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m0.THUMBNAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[m0.THUMBNAIL_SMALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[m0.PRODUCT_LIST_CHIP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[m0.PRODUCT_DETAIL_CHIP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[m0.CHANGE_SKU_CHIP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[m0.CERTONA_SMALL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[m0.CERTONA_BIG.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f22543a = iArr;
        }
    }

    /* compiled from: ImageViewExt.kt */
    /* loaded from: classes2.dex */
    public static final class b implements d7.d<Drawable> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ImageView f22544a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Function1<Boolean, Unit> f22545b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ms.y<String> f22546c;

        /* JADX WARN: Multi-variable type inference failed */
        public b(ImageView imageView, Function1<? super Boolean, Unit> function1, ms.y<String> yVar) {
            this.f22544a = imageView;
            this.f22545b = function1;
            this.f22546c = yVar;
        }

        @Override // d7.d
        public final void a(GlideException glideException) {
            this.f22544a.setTag(R.id.image_view_url_tag, null);
            this.f22545b.invoke(Boolean.FALSE);
        }

        @Override // d7.d
        public final void b(Object obj) {
            this.f22544a.setTag(R.id.image_view_url_tag, this.f22546c.f23716a);
            this.f22545b.invoke(Boolean.TRUE);
        }
    }

    public static final String a(DisplayMetrics displayMetrics, m0 m0Var) {
        int width;
        int i10 = displayMetrics.widthPixels;
        n0 n0Var = n0.BIG;
        if (i10 > n0Var.getWidth()) {
            width = n0Var.getWidth();
        } else {
            int i11 = displayMetrics.widthPixels;
            n0 n0Var2 = n0.MIDDLE;
            if (i11 > n0Var2.getWidth()) {
                width = n0Var2.getWidth();
            } else {
                width = n0.SMALL.getWidth();
            }
        }
        switch (a.f22543a[m0Var.ordinal()]) {
            case 1:
                return String.valueOf(width);
            case 2:
                return String.valueOf(width / 2);
            case 3:
                return String.valueOf(width / 3);
            case 4:
                return String.valueOf(k0.a(12));
            case 5:
                return String.valueOf(k0.a(36));
            case 6:
                return String.valueOf(k0.a(30));
            case 7:
                return String.valueOf(k0.a(10));
            case 8:
                return String.valueOf(k0.a(16));
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final String b(String str, m0 m0Var, Context context) {
        String width;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (context instanceof Activity) {
            ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        }
        if (str != null && kotlin.text.r.q(str, "SR_IMAGES", false) && kotlin.text.r.q(str, "api.fastretailing.com/ugc", false) && m0Var != null) {
            String a10 = a(displayMetrics, m0Var);
            return str + "_r-" + a10 + "-" + a10;
        }
        Uri parse = Uri.parse(str);
        Uri.Builder buildUpon = parse.buildUpon();
        if (m0Var != null) {
            String authority = parse.getAuthority();
            x xVar = x.SCENE7;
            if (Intrinsics.a(authority, xVar.getAuthority())) {
                width = xVar.getWidth();
            } else {
                width = x.AKAMAI.getWidth();
            }
            buildUpon.appendQueryParameter(width, a(displayMetrics, m0Var));
        }
        String authority2 = parse.getAuthority();
        x xVar2 = x.SCENE7;
        if (Intrinsics.a(authority2, xVar2.getAuthority())) {
            buildUpon.appendQueryParameter(xVar2.getFormat(), "webp");
        }
        String uri = buildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(uri, "toString(...)");
        return uri;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v16, types: [T, java.lang.Object, java.lang.String] */
    public static final void c(@NotNull ImageView imageView, String str, String str2, m0 m0Var, m0 m0Var2, Integer num, Drawable drawable, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, @NotNull Function1<? super Boolean, Unit> callback) {
        com.bumptech.glide.j e10;
        com.bumptech.glide.j jVar;
        boolean z15;
        View view;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ms.y yVar = new ms.y();
        if (o0.f(str)) {
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ?? b9 = b(str, m0Var, context);
            yVar.f23716a = b9;
            vt.a.f33658a.f("ImageView Url = " + ((Object) b9), new Object[0]);
            if (Intrinsics.a(imageView.getTag(R.id.image_view_url_tag), yVar.f23716a)) {
                return;
            }
        }
        final long currentTimeMillis = System.currentTimeMillis();
        a7.l c10 = com.bumptech.glide.c.c(imageView.getContext());
        c10.getClass();
        if (h7.k.f()) {
            e10 = c10.e(imageView.getContext().getApplicationContext());
        } else if (imageView.getContext() != null) {
            Activity a10 = a7.l.a(imageView.getContext());
            if (a10 == null) {
                e10 = c10.e(imageView.getContext().getApplicationContext());
            } else {
                boolean z16 = a10 instanceof androidx.fragment.app.v;
                l.b bVar = c10.f372e;
                if (z16) {
                    androidx.fragment.app.v vVar = (androidx.fragment.app.v) a10;
                    w.b<View, Fragment> bVar2 = c10.f373f;
                    bVar2.clear();
                    a7.l.c(vVar.getSupportFragmentManager().E(), bVar2);
                    View findViewById = vVar.findViewById(android.R.id.content);
                    Fragment fragment = null;
                    for (View view2 = imageView; !view2.equals(findViewById) && (fragment = bVar2.getOrDefault(view2, null)) == null && (view2.getParent() instanceof View); view2 = (View) view2.getParent()) {
                    }
                    Fragment fragment2 = fragment;
                    bVar2.clear();
                    if (fragment2 != null) {
                        if (fragment2.u() != null) {
                            if (h7.k.f()) {
                                e10 = c10.e(fragment2.u().getApplicationContext());
                            } else {
                                androidx.fragment.app.h0 t7 = fragment2.t();
                                Context u = fragment2.u();
                                if (fragment2.D() && !fragment2.E() && (view = fragment2.O) != null && view.getWindowToken() != null && fragment2.O.getVisibility() == 0) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                a7.o h = c10.h(t7, fragment2, z15);
                                jVar = h.f381j0;
                                if (jVar == null) {
                                    jVar = bVar.a(com.bumptech.glide.c.b(u), h.f378f0, h.g0, u);
                                    h.f381j0 = jVar;
                                }
                                e10 = jVar;
                            }
                        } else {
                            throw new NullPointerException("You cannot start a load on a fragment before it is attached or after it is destroyed");
                        }
                    } else {
                        e10 = c10.f(vVar);
                    }
                } else {
                    w.b<View, android.app.Fragment> bVar3 = c10.f374i;
                    bVar3.clear();
                    a7.l.b(a10.getFragmentManager(), bVar3);
                    View findViewById2 = a10.findViewById(android.R.id.content);
                    View view3 = imageView;
                    android.app.Fragment fragment3 = null;
                    for (android.app.Fragment fragment4 = null; !view3.equals(findViewById2) && (fragment3 = bVar3.getOrDefault(view3, fragment4)) == null && (view3.getParent() instanceof View); fragment4 = null) {
                        view3 = (View) view3.getParent();
                    }
                    bVar3.clear();
                    if (fragment3 == null) {
                        e10 = c10.d(a10);
                    } else if (fragment3.getActivity() != null) {
                        if (!h7.k.f()) {
                            FragmentManager childFragmentManager = fragment3.getChildFragmentManager();
                            Activity activity = fragment3.getActivity();
                            a7.k g4 = c10.g(childFragmentManager, fragment3, fragment3.isVisible());
                            jVar = g4.f363d;
                            if (jVar == null) {
                                jVar = bVar.a(com.bumptech.glide.c.b(activity), g4.f360a, g4.f361b, activity);
                                g4.f363d = jVar;
                            }
                            e10 = jVar;
                        } else {
                            e10 = c10.e(fragment3.getActivity().getApplicationContext());
                        }
                    } else {
                        throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
                    }
                }
            }
        } else {
            throw new NullPointerException("Unable to obtain a request manager for a view without a Context");
        }
        v<Drawable> p10 = ((w) e10).p((String) yVar.f23716a);
        if (drawable != null) {
            if (z10) {
                p10.i(R.drawable.placeholder_grey_rectangle);
            } else {
                p10.j(drawable);
            }
        }
        if (z10) {
            p10.n();
        }
        if (z11) {
            p10.v(com.bumptech.glide.h.HIGH);
        }
        if (z14) {
            int width = imageView.getWidth();
            p10.s(width, width);
        }
        if (z12) {
            f7.c<? super TranscodeType> cVar = new f7.c() { // from class: lj.y
                @Override // f7.c
                public final f7.b a(k6.a aVar, boolean z17) {
                    if (aVar != k6.a.DATA_DISK_CACHE && z17) {
                        return new an.v(Math.max(500 - (System.currentTimeMillis() - currentTimeMillis), 0L));
                    }
                    return f7.a.f13608a;
                }
            };
            w6.c cVar2 = new w6.c();
            cVar2.f7914a = cVar;
            p10.getClass();
            p10.M = cVar2;
        } else {
            p10.getClass();
            p10.x(y6.i.f36707b, Boolean.TRUE);
        }
        if (str2 != null) {
            vt.a.f33658a.a("ImageView Placeholder Url = ".concat(str2), new Object[0]);
            Intrinsics.c(p10);
            Context context2 = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            p10.N = b(str2, m0Var2, context2);
            p10.P = true;
            Intrinsics.checkNotNullExpressionValue(p10, "load(...)");
            p10.K(new a0(p10));
        } else if (num != null) {
            p10.t(num.intValue());
        }
        if (z13) {
            p10.getClass();
            p10.t(R.drawable.placeholder_grey_circle);
        }
        b bVar4 = new b(imageView, callback, yVar);
        p10.O = null;
        p10.G(bVar4);
        p10.J(imageView);
    }

    public static void d(ImageView imageView, String str, String str2, m0 m0Var, Integer num, Integer num2, boolean z10, boolean z11, boolean z12, Function1 function1, int i10) {
        String str3;
        m0 m0Var2;
        Integer num3;
        Integer num4;
        boolean z13;
        boolean z14;
        boolean z15;
        Function1 callback;
        m0 m0Var3 = null;
        if ((i10 & 2) != 0) {
            str3 = null;
        } else {
            str3 = str2;
        }
        if ((i10 & 4) != 0) {
            m0Var2 = null;
        } else {
            m0Var2 = m0Var;
        }
        if ((i10 & 8) != 0) {
            m0Var3 = m0.MAIN;
        }
        m0 m0Var4 = m0Var3;
        if ((i10 & 16) != 0) {
            num3 = Integer.valueOf(R.drawable.placeholder_grey_rectangle);
        } else {
            num3 = num;
        }
        int i11 = i10 & 32;
        int i12 = R.drawable.ic_noimage;
        if (i11 != 0) {
            num4 = Integer.valueOf(R.drawable.ic_noimage);
        } else {
            num4 = num2;
        }
        if ((i10 & 64) != 0) {
            z13 = false;
        } else {
            z13 = z10;
        }
        if ((i10 & 256) != 0) {
            z14 = true;
        } else {
            z14 = z11;
        }
        if ((i10 & 512) != 0) {
            z15 = false;
        } else {
            z15 = z12;
        }
        if ((i10 & 2048) != 0) {
            callback = b0.f22502a;
        } else {
            callback = function1;
        }
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Context context = imageView.getContext();
        if (num4 != null) {
            i12 = num4.intValue();
        }
        c(imageView, str, str3, m0Var2, m0Var4, num3, j0.a.getDrawable(context, i12), z13, false, z14, z15, false, callback);
    }
}
