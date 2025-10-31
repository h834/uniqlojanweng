package lj;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager.widget.ViewPager;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.uniqlo.sg.catalogue.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v0.w0;
import w7.v;

/* compiled from: BindingAdapters.kt */
/* loaded from: classes2.dex */
public final class b {

    /* compiled from: BindingAdapters.kt */
    /* loaded from: classes2.dex */
    public interface a {
        void e();
    }

    /* compiled from: BindingAdapters.kt */
    /* renamed from: lj.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0295b {
        void a(int i10);
    }

    /* compiled from: BindingAdapters.kt */
    /* loaded from: classes2.dex */
    public interface c {
    }

    /* compiled from: BindingAdapters.kt */
    /* loaded from: classes2.dex */
    public interface d {
    }

    public static final void a(View.OnClickListener onClickListener, @NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (onClickListener == null) {
            s0.a(view);
        } else {
            view.setOnClickListener(new aj.e(1, view, onClickListener));
        }
    }

    public static final void b(mj.c cVar, @NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (cVar == null) {
            Intrinsics.checkNotNullParameter(view, "<this>");
            view.performHapticFeedback(8);
        } else {
            view.setOnClickListener(new gd.h(2, view, cVar));
        }
    }

    public static final void c(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.addOnAttachStateChangeListener(new lj.e());
    }

    public static final void d(@NotNull ImageView imageView, @NotNull String data, int i10, int i11) {
        boolean z10;
        int i12;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return;
        }
        zh.b e10 = new hi.j().e(data, sh.a.EAN_13, i10, i11, null);
        int[] iArr = new int[i10 * i11];
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = i13 * i10;
            for (int i15 = 0; i15 < i10; i15++) {
                int i16 = i14 + i15;
                if (e10.c(i15, i13)) {
                    i12 = -16777216;
                } else {
                    i12 = 0;
                }
                iArr[i16] = i12;
            }
        }
        Bitmap createBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        createBitmap.setPixels(iArr, 0, i10, 0, 0, i10, i11);
        imageView.setImageBitmap(createBitmap);
    }

    public static final void e(@NotNull TextView textView, Long l10) {
        String format;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (l10 == null) {
            format = "";
        } else {
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(textView.getContext().getString(R.string.text_app_date_format), i.b(context));
            simpleDateFormat.setTimeZone(p0.a());
            format = simpleDateFormat.format(new Date(l10.longValue() * 1000));
        }
        textView.setText(format);
    }

    public static final void f(@NotNull ImageView imageView, Integer num) {
        Unit unit;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (num != null) {
            imageView.setImageResource(num.intValue());
            unit = Unit.f21786a;
        } else {
            unit = null;
        }
        if (unit == null) {
            imageView.setImageDrawable(null);
        }
    }

    public static final void g(@NotNull TextView textView, Date date, Boolean bool) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (date == null) {
            textView.setText("");
            return;
        }
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(textView.getContext().getString(R.string.text_app_date_time_format), i.b(context));
        simpleDateFormat.setTimeZone(p0.a());
        String format = simpleDateFormat.format(date);
        if (Intrinsics.a(bool, Boolean.TRUE)) {
            format = ((Object) format) + " " + textView.getContext().getString(R.string.text_app_timezone_us_et);
        }
        textView.setText(format);
    }

    public static final void h(@NotNull TextView view, float f10) {
        ConstraintLayout constraintLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        ViewParent parent = view.getParent();
        if (parent instanceof ConstraintLayout) {
            constraintLayout = (ConstraintLayout) parent;
        } else {
            constraintLayout = null;
        }
        if (constraintLayout != null) {
            androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
            cVar.c(constraintLayout);
            cVar.g(view.getId()).f2880d.f2928w = f10;
            cVar.a(constraintLayout);
        }
    }

    public static final void i(@NotNull TextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (str == null) {
            textView.setText((CharSequence) null);
        } else {
            textView.setText(Html.fromHtml(str, 63));
        }
    }

    public static final void j(@NotNull ImageView imageView, String str) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Intrinsics.d(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
        if (str == null) {
            w7.v.Companion.getClass();
            str = v.a.a(v.a.b());
        }
        bVar.G = str;
    }

    public static final void k(@NotNull ViewPager viewPager, String str) {
        Intrinsics.checkNotNullParameter(viewPager, "<this>");
        ViewGroup.LayoutParams layoutParams = viewPager.getLayoutParams();
        Intrinsics.d(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
        if (str == null) {
            w7.v.Companion.getClass();
            str = v.a.a(v.a.b());
        }
        bVar.G = str;
    }

    public static final void l(@NotNull ImageView imageView, String str, boolean z10, m0 m0Var, boolean z11, boolean z12, Drawable drawable) {
        Drawable drawable2;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (drawable == null) {
            drawable2 = j0.a.getDrawable(imageView.getContext(), R.drawable.ic_noimage);
        } else {
            drawable2 = drawable;
        }
        z.c(imageView, str, null, m0Var, m0.MAIN, Integer.valueOf(R.drawable.placeholder_grey_rectangle), drawable2, false, z10, true, z11, z12, c0.f22507a);
    }

    public static final void m(@NotNull View view, boolean z10) {
        int i10;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z10) {
            i10 = 4;
        } else if (!z10) {
            i10 = 0;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        view.setVisibility(i10);
    }

    public static final void n(@NotNull View view, float f10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = (int) f10;
        }
        view.setLayoutParams(layoutParams);
    }

    public static final void o(@NotNull View view, float f10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd((int) f10);
        }
        view.setLayoutParams(layoutParams);
    }

    public static final void p(@NotNull View view, float f10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i10 = (int) f10;
            marginLayoutParams.setMarginStart(i10);
            marginLayoutParams.setMarginEnd(i10);
        }
        view.setLayoutParams(layoutParams);
    }

    public static final void q(@NotNull View view, float f10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart((int) f10);
        }
        view.setLayoutParams(layoutParams);
    }

    public static final void r(@NotNull View view, float f10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) f10;
        }
        view.setLayoutParams(layoutParams);
    }

    public static final void s(@NotNull TextView textView, @NotNull String barcode) {
        Iterable e10;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        if (barcode.length() < 8) {
            e10 = kotlin.text.u.V(barcode);
        } else {
            String substring = barcode.substring(0, 4);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            String substring2 = barcode.substring(4, 8);
            Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
            String substring3 = barcode.substring(8);
            Intrinsics.checkNotNullExpressionValue(substring3, "substring(...)");
            e10 = zr.p.e(substring, substring2, substring3);
        }
        textView.setText(zr.z.z(e10, " ", null, null, null, 62));
    }

    public static final void t(@NotNull ViewPager viewPager, @NotNull InterfaceC0295b listener) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(viewPager, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ViewPager.i eVar = new e(listener);
        int i10 = i1.f.f16749a;
        Object tag = viewPager.getTag(R.id.onPageChangeListener);
        viewPager.setTag(R.id.onPageChangeListener, eVar);
        e eVar2 = (e) tag;
        if (eVar2 != null && (arrayList = viewPager.f5877c0) != null) {
            arrayList.remove(eVar2);
        }
        viewPager.b(eVar);
    }

    public static final void u(@NotNull SwipeRefreshLayout swipeRefreshLayout, @NotNull mj.h listener) {
        Intrinsics.checkNotNullParameter(swipeRefreshLayout, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        swipeRefreshLayout.setOnRefreshListener(listener);
    }

    public static final void v(@NotNull RecyclerView recyclerView, @NotNull mj.i listener) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        recyclerView.i(new f(listener));
    }

    public static final void w(@NotNull View view, boolean z10, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Animation animation = view.getAnimation();
        if (animation != null) {
            animation.cancel();
        }
        int i10 = 0;
        if (num == null) {
            if (!z10) {
                if (!z10) {
                    i10 = 8;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            view.setVisibility(i10);
            return;
        }
        if (z10) {
            view.setVisibility(0);
            ViewPropertyAnimator animate = view.animate();
            if (num2 != null) {
                animate.setStartDelay(num2.intValue());
            }
            animate.alpha(1.0f).setDuration(num.intValue()).start();
            return;
        }
        view.animate().alpha(0.0f).setDuration(num.intValue()).withEndAction(new w0(view, 1)).start();
    }

    public static final void x(@NotNull ViewGroup viewGroup, boolean z10) {
        int i10;
        j7.a aVar;
        ValueAnimator valueAnimator;
        boolean z11;
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        if (z10) {
            i10 = 0;
            if ((viewGroup instanceof ShimmerFrameLayout) && (valueAnimator = (aVar = ((ShimmerFrameLayout) viewGroup).f7929b).f17841e) != null) {
                if (valueAnimator != null && valueAnimator.isStarted()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11 && aVar.getCallback() != null) {
                    aVar.f17841e.start();
                }
            }
        } else {
            i10 = 8;
        }
        viewGroup.setVisibility(i10);
    }

    /* compiled from: BindingAdapters.kt */
    /* loaded from: classes2.dex */
    public static final class e implements ViewPager.i {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC0295b f22501a;

        public e(InterfaceC0295b interfaceC0295b) {
            this.f22501a = interfaceC0295b;
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public final void a(int i10) {
            this.f22501a.a(i10);
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public final void k(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public final void i(float f10, int i10, int i11) {
        }
    }
}
