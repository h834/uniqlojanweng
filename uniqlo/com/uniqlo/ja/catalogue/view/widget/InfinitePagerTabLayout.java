package com.uniqlo.ja.catalogue.view.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.viewpager.widget.ViewPager;
import com.uniqlo.sg.catalogue.R;
import h1.g;
import h1.v;
import ij.qr;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InfinitePagerTabLayout.kt */
@Metadata
/* loaded from: classes2.dex */
public final class InfinitePagerTabLayout extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final qr f11118a;

    /* renamed from: b, reason: collision with root package name */
    public a f11119b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfinitePagerTabLayout(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater from = LayoutInflater.from(context);
        int i10 = qr.E;
        DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
        qr qrVar = (qr) v.Y(from, R.layout.layout_page_tab, this, true, null);
        Intrinsics.checkNotNullExpressionValue(qrVar, "inflate(...)");
        this.f11118a = qrVar;
    }

    public final void setViewPager(@NotNull ViewPager viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        c5.a adapter = viewPager.getAdapter();
        if (adapter == null || adapter.c() < 2) {
            return;
        }
        qr qrVar = this.f11118a;
        qrVar.D.setText(String.valueOf(adapter.c() - 2));
        qrVar.C.setText(String.valueOf(viewPager.getCurrentItem()));
        if (this.f11119b != null) {
            return;
        }
        a aVar = new a(adapter);
        viewPager.b(aVar);
        this.f11119b = aVar;
    }

    /* compiled from: InfinitePagerTabLayout.kt */
    /* loaded from: classes2.dex */
    public static final class a implements ViewPager.i {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c5.a f11121b;

        public a(c5.a aVar) {
            this.f11121b = aVar;
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public final void a(int i10) {
            TextView textView = InfinitePagerTabLayout.this.f11118a.C;
            c5.a aVar = this.f11121b;
            if (aVar.c() - 2 < i10) {
                i10 = 1;
            } else if (i10 == 0) {
                i10 = aVar.c() - 2;
            }
            textView.setText(String.valueOf(i10));
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public final void k(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public final void i(float f10, int i10, int i11) {
        }
    }
}
