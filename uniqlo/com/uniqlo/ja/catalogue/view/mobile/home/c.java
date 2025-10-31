package com.uniqlo.ja.catalogue.view.mobile.home;

import aj.h;
import aj.n;
import android.content.Context;
import android.view.LayoutInflater;
import androidx.databinding.DataBinderMapperImpl;
import androidx.lifecycle.r;
import com.uniqlo.sg.catalogue.R;
import h1.g;
import h1.v;
import ij.fv;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeToolTipFactory.kt */
/* loaded from: classes2.dex */
public final class c extends h.b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f10952a;

    /* renamed from: b, reason: collision with root package name */
    public fv f10953b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: HomeToolTipFactory.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;

        @NotNull
        private final String gaLabel;
        private final int maxWidth;
        private final int text;
        public static final a HOME = new a("HOME", 0, R.string.text_home, "home", 110);
        public static final a NAVIGATION = new a("NAVIGATION", 1, R.string.text_app_home_navigation_description, "navigation", 120);
        public static final a MEMBERSHIP = new a("MEMBERSHIP", 2, R.string.text_app_home_membership_description, "membership", 115);
        public static final a WISHLIST = new a("WISHLIST", 3, R.string.text_wishlist, "wishlist", 110);

        private static final /* synthetic */ a[] $values() {
            return new a[]{HOME, NAVIGATION, MEMBERSHIP, WISHLIST};
        }

        static {
            a[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
        }

        private a(String str, int i10, int i11, String str2, int i12) {
            this.text = i11;
            this.gaLabel = str2;
            this.maxWidth = i12;
        }

        @NotNull
        public static fs.a<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        @NotNull
        public final String getGaLabel() {
            return this.gaLabel;
        }

        public final int getMaxWidth() {
            return this.maxWidth;
        }

        public final int getText() {
            return this.text;
        }
    }

    public c(@NotNull a toolTipType) {
        Intrinsics.checkNotNullParameter(toolTipType, "toolTipType");
        this.f10952a = toolTipType;
    }

    @Override // aj.h.b
    @NotNull
    public final h a(@NotNull Context context, r rVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater from = LayoutInflater.from(context);
        int i10 = fv.E;
        DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
        fv fvVar = (fv) v.Y(from, R.layout.view_home_tooltip, null, false, null);
        Intrinsics.checkNotNullExpressionValue(fvVar, "inflate(...)");
        this.f10953b = fvVar;
        if (fvVar != null) {
            a aVar = this.f10952a;
            fvVar.D.setText(context.getString(aVar.getText()));
            h.a aVar2 = new h.a(context);
            fv binding = this.f10953b;
            if (binding != null) {
                Intrinsics.checkNotNullParameter(binding, "binding");
                aVar2.D = binding.f15082e;
                aVar2.b(12);
                aVar2.d(0.0f);
                aVar2.f(aVar.getMaxWidth());
                aVar2.f1055q = j0.a.getColor(context, R.color.tooltip_black_bg);
                aVar2.f1049k = 0.5f;
                aVar2.B = 0.9f;
                aVar2.c(n.OVERSHOOT);
                aVar2.I = rVar;
                aVar2.F = false;
                aVar2.S = false;
                aj.c value = aj.c.ALIGN_ANCHOR;
                Intrinsics.checkNotNullParameter(value, "value");
                aVar2.f1050l = value;
                aj.b value2 = aj.b.ALIGN_ANCHOR;
                Intrinsics.checkNotNullParameter(value2, "value");
                aVar2.f1051m = value2;
                aVar2.H = 6000L;
                return new h(aVar2.f1040a, aVar2);
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }
}
