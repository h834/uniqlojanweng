package com.uniqlo.ja.catalogue.util.shiftindicator;

import ac.g;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseDotsIndicator.kt */
/* loaded from: classes2.dex */
public abstract class a extends FrameLayout {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f10827p = 0;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final ArrayList<ImageView> f10828a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f10829b;

    /* renamed from: c, reason: collision with root package name */
    public int f10830c;

    /* renamed from: d, reason: collision with root package name */
    public float f10831d;

    /* renamed from: e, reason: collision with root package name */
    public float f10832e;

    /* renamed from: f, reason: collision with root package name */
    public float f10833f;

    /* renamed from: i, reason: collision with root package name */
    public InterfaceC0136a f10834i;

    /* compiled from: BaseDotsIndicator.kt */
    /* renamed from: com.uniqlo.ja.catalogue.util.shiftindicator.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0136a {
        int a();

        void b(int i10);

        void c();

        void d(@NotNull en.d dVar);

        boolean e();

        int getCount();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: BaseDotsIndicator.kt */
    /* loaded from: classes2.dex */
    public static final class b {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b DEFAULT;
        private final float defaultSize;
        private final float defaultSpacing;
        private final int dotsClickableId;
        private final int dotsColorId;
        private final int dotsCornerRadiusId;
        private final int dotsSizeId;
        private final int dotsSpacingId;

        @NotNull
        private final int[] styleableId;

        private static final /* synthetic */ b[] $values() {
            return new b[]{DEFAULT};
        }

        static {
            int[] SpringDotsIndicator = g.Z;
            Intrinsics.checkNotNullExpressionValue(SpringDotsIndicator, "SpringDotsIndicator");
            DEFAULT = new b("DEFAULT", 0, 16.0f, 8.0f, SpringDotsIndicator, 2, 4, 5, 3, 1);
            b[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
        }

        private b(String str, int i10, float f10, float f11, int[] iArr, int i11, int i12, int i13, int i14, int i15) {
            this.defaultSize = f10;
            this.defaultSpacing = f11;
            this.styleableId = iArr;
            this.dotsColorId = i11;
            this.dotsSizeId = i12;
            this.dotsSpacingId = i13;
            this.dotsCornerRadiusId = i14;
            this.dotsClickableId = i15;
        }

        @NotNull
        public static fs.a<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        public final float getDefaultSize() {
            return this.defaultSize;
        }

        public final float getDefaultSpacing() {
            return this.defaultSpacing;
        }

        public final int getDotsClickableId() {
            return this.dotsClickableId;
        }

        public final int getDotsColorId() {
            return this.dotsColorId;
        }

        public final int getDotsCornerRadiusId() {
            return this.dotsCornerRadiusId;
        }

        public final int getDotsSizeId() {
            return this.dotsSizeId;
        }

        public final int getDotsSpacingId() {
            return this.dotsSpacingId;
        }

        @NotNull
        public final int[] getStyleableId() {
            return this.styleableId;
        }
    }

    /* compiled from: BaseDotsIndicator.kt */
    /* loaded from: classes2.dex */
    public static final class c extends DataSetObserver {
        public c() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            super.onChanged();
            a.this.d();
        }
    }

    /* compiled from: BaseDotsIndicator.kt */
    /* loaded from: classes2.dex */
    public static final class e extends RecyclerView.h {
        public e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void a() {
            a.this.d();
        }
    }

    /* compiled from: BaseDotsIndicator.kt */
    /* loaded from: classes2.dex */
    public static final class f implements InterfaceC0136a {

        /* renamed from: a, reason: collision with root package name */
        public C0138a f10841a;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ViewPager2 f10843c;

        /* compiled from: BaseDotsIndicator.kt */
        /* renamed from: com.uniqlo.ja.catalogue.util.shiftindicator.a$f$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0138a extends ViewPager2.e {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ en.d f10844a;

            public C0138a(en.d dVar) {
                this.f10844a = dVar;
            }

            @Override // androidx.viewpager2.widget.ViewPager2.e
            public final void b(float f10, int i10, int i11) {
                this.f10844a.b(i10, f10);
            }
        }

        public f(ViewPager2 viewPager2) {
            this.f10843c = viewPager2;
        }

        @Override // com.uniqlo.ja.catalogue.util.shiftindicator.a.InterfaceC0136a
        public final int a() {
            return this.f10843c.getCurrentItem();
        }

        @Override // com.uniqlo.ja.catalogue.util.shiftindicator.a.InterfaceC0136a
        public final void b(int i10) {
            this.f10843c.c(i10, true);
        }

        @Override // com.uniqlo.ja.catalogue.util.shiftindicator.a.InterfaceC0136a
        public final void c() {
            C0138a c0138a = this.f10841a;
            if (c0138a != null) {
                this.f10843c.e(c0138a);
            }
        }

        @Override // com.uniqlo.ja.catalogue.util.shiftindicator.a.InterfaceC0136a
        public final void d(@NotNull en.d onPageChangeListenerHelper) {
            Intrinsics.checkNotNullParameter(onPageChangeListenerHelper, "onPageChangeListenerHelper");
            C0138a c0138a = new C0138a(onPageChangeListenerHelper);
            this.f10841a = c0138a;
            this.f10843c.a(c0138a);
        }

        @Override // com.uniqlo.ja.catalogue.util.shiftindicator.a.InterfaceC0136a
        public final boolean e() {
            int i10;
            a.this.getClass();
            ViewPager2 viewPager2 = this.f10843c;
            Intrinsics.checkNotNullParameter(viewPager2, "<this>");
            RecyclerView.f adapter = viewPager2.getAdapter();
            if (adapter != null) {
                i10 = adapter.m();
            } else {
                i10 = 0;
            }
            if (i10 <= 0) {
                return false;
            }
            return true;
        }

        @Override // com.uniqlo.ja.catalogue.util.shiftindicator.a.InterfaceC0136a
        public final int getCount() {
            RecyclerView.f adapter = this.f10843c.getAdapter();
            if (adapter != null) {
                return adapter.m();
            }
            return 0;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void g(@NotNull View view, int i10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.getLayoutParams().height = i10;
        view.requestLayout();
    }

    public abstract void a(int i10);

    @NotNull
    public abstract en.d b();

    public abstract void c(int i10);

    public final void d() {
        if (this.f10834i == null) {
            return;
        }
        post(new n1.g(this, 24));
    }

    public final void e() {
        int size = this.f10828a.size();
        for (int i10 = 0; i10 < size; i10++) {
            c(i10);
        }
    }

    public abstract void f();

    public final boolean getDotsClickable() {
        return this.f10829b;
    }

    public final int getDotsColor() {
        return this.f10830c;
    }

    public final float getDotsCornerRadius() {
        return this.f10832e;
    }

    public final float getDotsSize() {
        return this.f10831d;
    }

    public final float getDotsSpacing() {
        return this.f10833f;
    }

    public final InterfaceC0136a getPager() {
        return this.f10834i;
    }

    @NotNull
    public abstract b getType();

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        d();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (getLayoutDirection() == 1) {
            setLayoutDirection(0);
            setRotation(180.0f);
            requestLayout();
        }
    }

    public final void setDotsClickable(boolean z10) {
        this.f10829b = z10;
    }

    public final void setDotsColor(int i10) {
        this.f10830c = i10;
        e();
    }

    public final void setDotsCornerRadius(float f10) {
        this.f10832e = f10;
    }

    public final void setDotsSize(float f10) {
        this.f10831d = f10;
    }

    public final void setDotsSpacing(float f10) {
        this.f10833f = f10;
    }

    public final void setPager(InterfaceC0136a interfaceC0136a) {
        this.f10834i = interfaceC0136a;
    }

    public final void setPointsColor(int i10) {
        setDotsColor(i10);
        e();
    }

    public final void setViewPager(@NotNull ViewPager viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        if (viewPager.getAdapter() != null) {
            c5.a adapter = viewPager.getAdapter();
            if (adapter != null) {
                adapter.f7140a.registerObserver(new c());
            }
            this.f10834i = new d(viewPager);
            d();
            return;
        }
        throw new IllegalStateException("You have to set an adapter to the view pager before initializing the dots indicator !");
    }

    public final void setViewPager2(@NotNull ViewPager2 viewPager2) {
        Intrinsics.checkNotNullParameter(viewPager2, "viewPager2");
        if (viewPager2.getAdapter() != null) {
            RecyclerView.f adapter = viewPager2.getAdapter();
            if (adapter != null) {
                adapter.A(new e());
            }
            this.f10834i = new f(viewPager2);
            d();
            return;
        }
        throw new IllegalStateException("You have to set an adapter to the view pager before initializing the dots indicator !");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10828a = new ArrayList<>();
        this.f10829b = true;
        this.f10830c = -16711681;
        float defaultSize = getContext().getResources().getDisplayMetrics().density * getType().getDefaultSize();
        this.f10831d = defaultSize;
        this.f10832e = defaultSize / 2.0f;
        this.f10833f = getContext().getResources().getDisplayMetrics().density * getType().getDefaultSpacing();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, getType().getStyleableId());
            Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
            setDotsColor(obtainStyledAttributes.getColor(getType().getDotsColorId(), -16711681));
            this.f10831d = obtainStyledAttributes.getDimension(getType().getDotsSizeId(), this.f10831d);
            this.f10832e = obtainStyledAttributes.getDimension(getType().getDotsCornerRadiusId(), this.f10832e);
            this.f10833f = obtainStyledAttributes.getDimension(getType().getDotsSpacingId(), this.f10833f);
            this.f10829b = obtainStyledAttributes.getBoolean(getType().getDotsClickableId(), true);
            obtainStyledAttributes.recycle();
        }
    }

    /* compiled from: BaseDotsIndicator.kt */
    /* loaded from: classes2.dex */
    public static final class d implements InterfaceC0136a {

        /* renamed from: a, reason: collision with root package name */
        public C0137a f10836a;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ViewPager f10838c;

        public d(ViewPager viewPager) {
            this.f10838c = viewPager;
        }

        @Override // com.uniqlo.ja.catalogue.util.shiftindicator.a.InterfaceC0136a
        public final int a() {
            return this.f10838c.getCurrentItem();
        }

        @Override // com.uniqlo.ja.catalogue.util.shiftindicator.a.InterfaceC0136a
        public final void b(int i10) {
            this.f10838c.v(i10, true);
        }

        @Override // com.uniqlo.ja.catalogue.util.shiftindicator.a.InterfaceC0136a
        public final void c() {
            ArrayList arrayList;
            C0137a c0137a = this.f10836a;
            if (c0137a != null && (arrayList = this.f10838c.f5877c0) != null) {
                arrayList.remove(c0137a);
            }
        }

        @Override // com.uniqlo.ja.catalogue.util.shiftindicator.a.InterfaceC0136a
        public final void d(@NotNull en.d onPageChangeListenerHelper) {
            Intrinsics.checkNotNullParameter(onPageChangeListenerHelper, "onPageChangeListenerHelper");
            C0137a c0137a = new C0137a(onPageChangeListenerHelper);
            this.f10836a = c0137a;
            this.f10838c.b(c0137a);
        }

        @Override // com.uniqlo.ja.catalogue.util.shiftindicator.a.InterfaceC0136a
        public final boolean e() {
            int i10;
            a.this.getClass();
            ViewPager viewPager = this.f10838c;
            Intrinsics.checkNotNullParameter(viewPager, "<this>");
            c5.a adapter = viewPager.getAdapter();
            if (adapter != null) {
                i10 = adapter.c();
            } else {
                i10 = 0;
            }
            if (i10 <= 0) {
                return false;
            }
            return true;
        }

        @Override // com.uniqlo.ja.catalogue.util.shiftindicator.a.InterfaceC0136a
        public final int getCount() {
            c5.a adapter = this.f10838c.getAdapter();
            if (adapter != null) {
                return adapter.c();
            }
            return 0;
        }

        /* compiled from: BaseDotsIndicator.kt */
        /* renamed from: com.uniqlo.ja.catalogue.util.shiftindicator.a$d$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0137a implements ViewPager.i {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ en.d f10839a;

            public C0137a(en.d dVar) {
                this.f10839a = dVar;
            }

            @Override // androidx.viewpager.widget.ViewPager.i
            public final void i(float f10, int i10, int i11) {
                this.f10839a.b(i10, f10);
            }

            @Override // androidx.viewpager.widget.ViewPager.i
            public final void a(int i10) {
            }

            @Override // androidx.viewpager.widget.ViewPager.i
            public final void k(int i10) {
            }
        }
    }
}
